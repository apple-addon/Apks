package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NetworkEvent extends com.apple.android.music.figarometrics.events.Event {
    public NetworkEvent(com.apple.android.music.figarometrics.events.Event.EventType r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public NetworkEvent(com.apple.android.music.figarometrics.events.Event.EventType r1, N8.q r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public java.lang.String getApplicationState() {
            r0 = this;
            java.lang.String r0 = "foreground"
            return r0
    }

    public java.lang.String getDeviceState() {
            r1 = this;
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r0 = "power"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.os.PowerManager r1 = (android.os.PowerManager) r1
            boolean r0 = r1.isInteractive()
            if (r0 == 0) goto L1d
            java.lang.String r1 = "awake"
            return r1
        L1d:
            boolean r1 = r1.isDeviceIdleMode()
            if (r1 == 0) goto L26
            java.lang.String r1 = "idle"
            return r1
        L26:
            java.lang.String r1 = "asleep"
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.Object> getNetworkCapabilities() {
            r4 = this;
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r1 = r0.getActiveNetworkInfo()
            r2 = 17
            if (r1 == 0) goto L2f
            android.net.Network r1 = r0.getActiveNetwork()
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r1)
            if (r0 == 0) goto L30
            r0.hasCapability(r2)
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L77
            r1 = 20
            boolean r1 = r0.hasCapability(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "network-congested"
            r4.put(r3, r1)
            r1 = 12
            boolean r1 = r0.hasCapability(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "network-internet-connection"
            r4.put(r3, r1)
            boolean r1 = r0.hasCapability(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "network-captive-portal"
            r4.put(r2, r1)
            int r1 = r0.getLinkDownstreamBandwidthKbps()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "downstream-bw-kbps"
            r4.put(r2, r1)
            int r0 = r0.getLinkUpstreamBandwidthKbps()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "upstream-bw-kbps"
            r4.put(r1, r0)
        L77:
            return r4
    }

    public int getNumberOfCores() {
            r0 = this;
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            return r0
    }
}
