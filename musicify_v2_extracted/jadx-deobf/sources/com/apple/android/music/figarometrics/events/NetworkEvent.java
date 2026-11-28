package com.apple.android.music.figarometrics.events;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.HashMap;
import java.util.Map;
import p282N8.InterfaceC3945q;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NetworkEvent extends Event {
    public NetworkEvent(Event.EventType eventType) {
        super(eventType);
    }

    public String getApplicationState() {
        return DownloadService.KEY_FOREGROUND;
    }

    public String getDeviceState() {
        PowerManager powerManager = (PowerManager) ((Context) C4446c.m6770h().m26776a().f2300a).getSystemService("power");
        if (powerManager.isInteractive()) {
            return "awake";
        }
        return powerManager.isDeviceIdleMode() ? "idle" : "asleep";
    }

    public Map<String, Object> getNetworkCapabilities() {
        NetworkCapabilities networkCapabilities;
        HashMap map = new HashMap();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) C4446c.m6770h().m26776a().f2300a).getSystemService("connectivity");
        if (connectivityManager.getActiveNetworkInfo() != null) {
            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                networkCapabilities.hasCapability(17);
            }
        } else {
            networkCapabilities = null;
        }
        if (networkCapabilities != null) {
            map.put("network-congested", Boolean.valueOf(networkCapabilities.hasCapability(20)));
            map.put("network-internet-connection", Boolean.valueOf(networkCapabilities.hasCapability(12)));
            map.put("network-captive-portal", Boolean.valueOf(networkCapabilities.hasCapability(17)));
            map.put("downstream-bw-kbps", Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps()));
            map.put("upstream-bw-kbps", Integer.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps()));
        }
        return map;
    }

    public int getNumberOfCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    public NetworkEvent(Event.EventType eventType, InterfaceC3945q interfaceC3945q) {
        super(eventType, interfaceC3945q);
    }
}
