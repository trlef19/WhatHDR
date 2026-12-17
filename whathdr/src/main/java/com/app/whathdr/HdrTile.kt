package com.app.whathdr

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import androidx.compose.runtime.collectAsState

class HdrTile: TileService() {

    // Called when your app can update your tile.
    override fun onStartListening() {
        super.onStartListening()
        updateTileState()
    }

    // Called when the user taps on your tile in an active or inactive state.
    override fun onClick() {
        super.onClick()
        val tile = qsTile?: return
        //if click is not supported, its ignored
        if(!isDisplayHDR(this)) return

        val intent = Intent(this, HDRService::class.java)
        if (HDRService.isRunning.value) {
            intent.action = HDRService.Actions.STOP.toString()
            tile.state = Tile.STATE_INACTIVE
            stopService(intent)
        }
        else {
            intent.action = HDRService.Actions.START.toString()
            tile.state = Tile.STATE_ACTIVE
            this.startForegroundService(intent)
        }
        tile.updateTile()
    }

    private fun updateTileState() {
        val myTile = qsTile?: return

        if(!isDisplayHDR(this)) {
            myTile.state = Tile.STATE_UNAVAILABLE
            myTile.updateTile()
            return
        }
        myTile.state = if (HDRService.isRunning.value) {
            Tile.STATE_ACTIVE
        } else {
            Tile.STATE_INACTIVE
        }
        myTile.updateTile()
    }
}