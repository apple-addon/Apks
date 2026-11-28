package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static int a(int r3, boolean r4) {
            com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
            r0.getClass()
            float r3 = com.apple.android.music.utils.F.b(r3)
            ui.a r0 = new ui.a
            r1 = 1025758986(0x3d23d70a, float:0.04)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r0.<init>(r1, r2)
            m7.i$a r1 = m7.i.a.f65156a
            r2 = 0
            float r3 = com.apple.android.music.library3.librarypin.p.l(r3, r0, r1, r2)
            if (r4 != 0) goto L26
            r0 = 1020054733(0x3ccccccd, float:0.025)
            float r3 = r3 - r0
            r0 = 0
            float r3 = java.lang.Math.max(r0, r3)
        L26:
            if (r4 == 0) goto L2a
            r4 = -1
            goto L2c
        L2a:
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L2c:
            int r3 = com.apple.android.music.utils.F.e(r3, r4)
            return r3
    }
}
