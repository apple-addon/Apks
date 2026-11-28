package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExoPlayerLibraryInfo {
    public static final boolean ASSERTIONS_ENABLED = true;
    public static final boolean GL_ASSERTIONS_ENABLED = false;
    public static final java.lang.String TAG = "ExoPlayer";
    public static final boolean TRACE_ENABLED = true;
    public static final java.lang.String VERSION = "2.11.2";
    public static final int VERSION_INT = 2011002;
    public static final java.lang.String VERSION_SLASHY = "ExoPlayerLib/2.11.2";
    private static final java.util.HashSet<java.lang.String> registeredModules = null;
    private static java.lang.String registeredModulesString;

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModules = r0
            java.lang.String r0 = "goog.exo.core"
            com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModulesString = r0
            return
    }

    private ExoPlayerLibraryInfo() {
            r0 = this;
            r0.<init>()
            return
    }

    public static synchronized void registerModule(java.lang.String r3) {
            java.lang.Class<com.google.android.exoplayer2.ExoPlayerLibraryInfo> r0 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.class
            monitor-enter(r0)
            java.util.HashSet<java.lang.String> r1 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModules     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.add(r3)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L24
            r1.<init>()     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModulesString     // Catch: java.lang.Throwable -> L24
            r1.append(r2)     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = ", "
            r1.append(r2)     // Catch: java.lang.Throwable -> L24
            r1.append(r3)     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModulesString = r3     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r3 = move-exception
            goto L28
        L26:
            monitor-exit(r0)
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r3
    }

    public static synchronized java.lang.String registeredModules() {
            java.lang.Class<com.google.android.exoplayer2.ExoPlayerLibraryInfo> r0 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.class
            monitor-enter(r0)
            java.lang.String r1 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModulesString     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }
}
