package com.google.firebase.crashlytics.ndk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashpadMain {
    public CrashpadMain() {
            r0 = this;
            r0.<init>()
            return
    }

    public static native void crashpadMain(java.lang.String[] r0);

    public static void main(java.lang.String[] r2) {
            r0 = 1
            r0 = r2[r0]     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            r1.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            r1.append(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            java.lang.String r0 = "libcrashlytics-handler.so"
            r1.append(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            java.lang.String r0 = r1.toString()     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            java.lang.System.load(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L1b
            crashpadMain(r2)
            return
        L1b:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
    }
}
