package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LibraryLoader {
    private static final java.lang.String TAG = "LibraryLoader";
    private boolean isAvailable;
    private boolean loadAttempted;
    private java.lang.String[] nativeLibraries;

    public LibraryLoader(java.lang.String... r1) {
            r0 = this;
            r0.<init>()
            r0.nativeLibraries = r1
            return
    }

    public synchronized boolean isAvailable() {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.loadAttempted     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lb
            boolean r0 = r5.isAvailable     // Catch: java.lang.Throwable -> L9
            monitor-exit(r5)
            return r0
        L9:
            r0 = move-exception
            goto L3f
        Lb:
            r0 = 1
            r5.loadAttempted = r0     // Catch: java.lang.Throwable -> L9
            java.lang.String[] r1 = r5.nativeLibraries     // Catch: java.lang.Throwable -> L9 java.lang.UnsatisfiedLinkError -> L1f
            int r2 = r1.length     // Catch: java.lang.Throwable -> L9 java.lang.UnsatisfiedLinkError -> L1f
            r3 = 0
        L12:
            if (r3 >= r2) goto L1c
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L9 java.lang.UnsatisfiedLinkError -> L1f
            java.lang.System.loadLibrary(r4)     // Catch: java.lang.Throwable -> L9 java.lang.UnsatisfiedLinkError -> L1f
            int r3 = r3 + 1
            goto L12
        L1c:
            r5.isAvailable = r0     // Catch: java.lang.Throwable -> L9 java.lang.UnsatisfiedLinkError -> L1f
            goto L3b
        L1f:
            java.lang.String r0 = "LibraryLoader"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9
            r1.<init>()     // Catch: java.lang.Throwable -> L9
            java.lang.String r2 = "Failed to load "
            r1.append(r2)     // Catch: java.lang.Throwable -> L9
            java.lang.String[] r2 = r5.nativeLibraries     // Catch: java.lang.Throwable -> L9
            java.lang.String r2 = java.util.Arrays.toString(r2)     // Catch: java.lang.Throwable -> L9
            r1.append(r2)     // Catch: java.lang.Throwable -> L9
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9
            com.google.android.exoplayer2.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L9
        L3b:
            boolean r0 = r5.isAvailable     // Catch: java.lang.Throwable -> L9
            monitor-exit(r5)
            return r0
        L3f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public synchronized void setLibraries(java.lang.String... r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.loadAttempted     // Catch: java.lang.Throwable -> Le
            r0 = r0 ^ 1
            java.lang.String r1 = "Cannot set libraries after loading"
            com.google.android.exoplayer2.util.Assertions.checkState(r0, r1)     // Catch: java.lang.Throwable -> Le
            r2.nativeLibraries = r3     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return
        Le:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
    }
}
