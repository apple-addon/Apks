package com.google.android.exoplayer2.scheduler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Requirements implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.scheduler.Requirements> CREATOR = null;
    public static final int DEVICE_CHARGING = 8;
    public static final int DEVICE_IDLE = 4;
    public static final int NETWORK = 1;
    public static final int NETWORK_UNMETERED = 2;
    private final int requirements;


    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface RequirementFlags {
    }

    static {
            com.google.android.exoplayer2.scheduler.Requirements$1 r0 = new com.google.android.exoplayer2.scheduler.Requirements$1
            r0.<init>()
            com.google.android.exoplayer2.scheduler.Requirements.CREATOR = r0
            return
    }

    public Requirements(int r2) {
            r1 = this;
            r1.<init>()
            r0 = r2 & 2
            if (r0 == 0) goto L9
            r2 = r2 | 1
        L9:
            r1.requirements = r2
            return
    }

    private int getNotMetNetworkRequirements(android.content.Context r3) {
            r2 = this;
            boolean r0 = r2.isNetworkRequired()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.String r0 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r0)
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            if (r0 == 0) goto L38
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L38
            boolean r0 = isInternetConnectivityValidated(r3)
            if (r0 != 0) goto L29
            goto L38
        L29:
            boolean r2 = r2.isUnmeteredNetworkRequired()
            if (r2 == 0) goto L37
            boolean r2 = r3.isActiveNetworkMetered()
            if (r2 == 0) goto L37
            r2 = 2
            return r2
        L37:
            return r1
        L38:
            int r2 = r2.requirements
            r2 = r2 & 3
            return r2
    }

    private boolean isDeviceCharging(android.content.Context r3) {
            r2 = this;
            android.content.IntentFilter r2 = new android.content.IntentFilter
            java.lang.String r0 = "android.intent.action.BATTERY_CHANGED"
            r2.<init>(r0)
            r0 = 0
            android.content.Intent r2 = r3.registerReceiver(r0, r2)
            r3 = 0
            if (r2 != 0) goto L10
            return r3
        L10:
            java.lang.String r0 = "status"
            r1 = -1
            int r2 = r2.getIntExtra(r0, r1)
            r0 = 2
            if (r2 == r0) goto L1f
            r0 = 5
            if (r2 != r0) goto L1e
            goto L1f
        L1e:
            return r3
        L1f:
            r2 = 1
            return r2
    }

    private boolean isDeviceIdle(android.content.Context r4) {
            r3 = this;
            java.lang.String r3 = "power"
            java.lang.Object r3 = r4.getSystemService(r3)
            android.os.PowerManager r3 = (android.os.PowerManager) r3
            int r4 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 23
            if (r4 < r0) goto L13
            boolean r3 = r3.isDeviceIdleMode()
            return r3
        L13:
            r0 = 20
            r1 = 0
            r2 = 1
            if (r4 < r0) goto L21
            boolean r3 = r3.isInteractive()
            if (r3 != 0) goto L20
            return r2
        L20:
            return r1
        L21:
            boolean r3 = r3.isScreenOn()
            if (r3 != 0) goto L28
            return r2
        L28:
            return r1
    }

    private static boolean isInternetConnectivityValidated(android.net.ConnectivityManager r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 24
            r2 = 1
            if (r0 >= r1) goto L8
            return r2
        L8:
            android.net.Network r0 = r3.getActiveNetwork()
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            android.net.NetworkCapabilities r3 = r3.getNetworkCapabilities(r0)
            if (r3 == 0) goto L1f
            r0 = 16
            boolean r3 = r3.hasCapability(r0)
            if (r3 == 0) goto L1f
            return r2
        L1f:
            return r1
    }

    public boolean checkRequirements(android.content.Context r1) {
            r0 = this;
            int r0 = r0.getNotMetRequirements(r1)
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L19
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.scheduler.Requirements> r3 = com.google.android.exoplayer2.scheduler.Requirements.class
            if (r3 == r2) goto L10
            goto L19
        L10:
            int r4 = r4.requirements
            com.google.android.exoplayer2.scheduler.Requirements r5 = (com.google.android.exoplayer2.scheduler.Requirements) r5
            int r5 = r5.requirements
            if (r4 != r5) goto L19
            return r0
        L19:
            return r1
    }

    public int getNotMetRequirements(android.content.Context r3) {
            r2 = this;
            int r0 = r2.getNotMetNetworkRequirements(r3)
            boolean r1 = r2.isChargingRequired()
            if (r1 == 0) goto L12
            boolean r1 = r2.isDeviceCharging(r3)
            if (r1 != 0) goto L12
            r0 = r0 | 8
        L12:
            boolean r1 = r2.isIdleRequired()
            if (r1 == 0) goto L21
            boolean r2 = r2.isDeviceIdle(r3)
            if (r2 != 0) goto L21
            r2 = r0 | 4
            return r2
        L21:
            return r0
    }

    public int getRequirements() {
            r0 = this;
            int r0 = r0.requirements
            return r0
    }

    public int hashCode() {
            r0 = this;
            int r0 = r0.requirements
            return r0
    }

    public boolean isChargingRequired() {
            r0 = this;
            int r0 = r0.requirements
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean isIdleRequired() {
            r0 = this;
            int r0 = r0.requirements
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean isNetworkRequired() {
            r1 = this;
            int r1 = r1.requirements
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    public boolean isUnmeteredNetworkRequired() {
            r0 = this;
            int r0 = r0.requirements
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r0 = r0.requirements
            r1.writeInt(r0)
            return
    }
}
