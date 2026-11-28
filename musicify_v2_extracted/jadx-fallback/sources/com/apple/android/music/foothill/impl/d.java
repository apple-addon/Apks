package com.apple.android.music.foothill.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f43107b;

    public d(p139g7.d r2) {
            r1 = this;
            java.lang.String r0 = "connector"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f43106a = r2
            return
    }

    public static java.lang.String b(com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r6, int r7) {
            long r0 = (long) r7
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r6 = r6.at(r0)
            if (r7 != 0) goto La
            r7 = 36
            goto Lc
        La:
            r7 = 14
        Lc:
            boolean r0 = r6.AndroidHwIDFieldFilledFlag()
            if (r0 != 0) goto L19
            java.lang.String r6 = "0"
            java.lang.String r6 = Gj.w.A(r7, r6)
            return r6
        L19:
            org.bytedeco.javacpp.BytePointer r7 = r6.AndroidHwID()
            int r6 = r6.AndroidHwIDFieldLength()
            long r0 = (long) r6
            byte[] r6 = Pb.e.f(r7, r0)
            ai.w r0 = new ai.w
            r0.<init>(r6)
            Pb.c r4 = new Pb.c
            r6 = 0
            r4.<init>(r6)
            r2 = 0
            r3 = 0
            java.lang.String r1 = ""
            r5 = 30
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public final java.lang.String a() {
            r11 = this;
            monitor-enter(r11)
            java.lang.String r0 = r11.f43107b     // Catch: java.lang.Throwable -> Led
            if (r0 == 0) goto L7
            monitor-exit(r11)
            return r0
        L7:
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r0 = new com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo     // Catch: java.lang.Throwable -> Led
            r1 = 6
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Led
            r1 = 0
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r1)     // Catch: java.lang.Throwable -> Led
            r4 = 0
            r3.AndroidHwIDFieldFilledFlag(r4)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r1)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo$a r5 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.Companion     // Catch: java.lang.Throwable -> Led
            r5.getClass()     // Catch: java.lang.Throwable -> Led
            int r5 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.access$getKFairPlayAndroidHwProperties$cp()     // Catch: java.lang.Throwable -> Led
            r3.AndroidHwIDFieldEnum(r5)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r1)     // Catch: java.lang.Throwable -> Led
            r3.AndroidHwIDFieldLength(r4)     // Catch: java.lang.Throwable -> Led
            r5 = 1
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r5)     // Catch: java.lang.Throwable -> Led
            r3.AndroidHwIDFieldFilledFlag(r4)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r5)     // Catch: java.lang.Throwable -> Led
            int r7 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.access$getKFairPlayAndroidMacAddress$cp()     // Catch: java.lang.Throwable -> Led
            r3.AndroidHwIDFieldEnum(r7)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r3 = r0.at(r5)     // Catch: java.lang.Throwable -> Led
            r3.AndroidHwIDFieldLength(r4)     // Catch: java.lang.Throwable -> Led
            r0.at(r1)     // Catch: java.lang.Throwable -> Led
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion     // Catch: java.lang.Throwable -> Led
            r2 = 2
            int r1 = r1.FairPlayGetAndroidGUIDFields(r0, r2)     // Catch: java.lang.Throwable -> Led
            H1.a.n(r1)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = b(r0, r4)     // Catch: java.lang.Throwable -> Led
            r2 = 1
            java.lang.String r2 = b(r0, r2)     // Catch: java.lang.Throwable -> Led
            g7.d r3 = r11.f43106a     // Catch: java.lang.Throwable -> Led
            r3.getClass()     // Catch: java.lang.Throwable -> Led
            java.lang.String r3 = "00000000000001"
            g7.d r5 = r11.f43106a     // Catch: java.lang.Throwable -> Led
            byte[] r5 = r5.a()     // Catch: java.lang.Throwable -> Led
            java.lang.String r6 = "SHA-1"
            java.security.MessageDigest r6 = java.security.MessageDigest.getInstance(r6)     // Catch: java.lang.Throwable -> Led
            int r7 = r5.length     // Catch: java.lang.Throwable -> Led
            r6.update(r5, r4, r7)     // Catch: java.lang.Throwable -> Led
            byte[] r4 = r6.digest()     // Catch: java.lang.Throwable -> Led
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> Led
            ai.w r5 = new ai.w     // Catch: java.lang.Throwable -> Led
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Led
            Pb.c r9 = new Pb.c     // Catch: java.lang.Throwable -> Led
            r4 = 0
            r9.<init>(r4)     // Catch: java.lang.Throwable -> Led
            java.lang.String r6 = ""
            r10 = 30
            r7 = 0
            r8 = 0
            java.lang.String r4 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Led
            int r5 = r4.length()     // Catch: java.lang.Throwable -> Led
            r6 = 14
            if (r5 <= 0) goto La0
            java.lang.String r4 = Gj.B.r0(r6, r4)     // Catch: java.lang.Throwable -> Led
            goto La6
        La0:
            java.lang.String r4 = "0"
            java.lang.String r4 = Gj.w.A(r6, r4)     // Catch: java.lang.Throwable -> Led
        La6:
            java.lang.String r5 = "0"
            java.lang.String r5 = Gj.w.A(r6, r5)     // Catch: java.lang.Throwable -> Led
            java.lang.String r7 = "0"
            java.lang.String r6 = Gj.w.A(r6, r7)     // Catch: java.lang.Throwable -> Led
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Led
            r7.<init>()     // Catch: java.lang.Throwable -> Led
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "."
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            r7.append(r2)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "."
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            r7.append(r3)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "."
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            r7.append(r4)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "."
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            r7.append(r5)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "."
            r7.append(r1)     // Catch: java.lang.Throwable -> Led
            r7.append(r6)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> Led
            r0.deallocate()     // Catch: java.lang.Throwable -> Led
            r11.f43107b = r1     // Catch: java.lang.Throwable -> Led
            monitor-exit(r11)
            return r1
        Led:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Led
            throw r0
    }
}
