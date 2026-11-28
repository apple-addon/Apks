package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
public final class C4173s0 extends Rc.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f51428d = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f51429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f51430c;

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.densityDpi
            r1 = 420(0x1a4, float:5.89E-43)
            if (r0 < r1) goto L17
            r0 = 1107296256(0x42000000, float:32.0)
            goto L19
        L17:
            r0 = 1094713344(0x41400000, float:12.0)
        L19:
            com.apple.android.music.utils.C4173s0.f51428d = r0
            return
    }

    public C4173s0(boolean r3) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "com.apple.android.music.utils.s0"
            java.lang.String r1 = "."
            java.lang.StringBuilder r0 = A.e.e(r0, r1)
            if (r3 == 0) goto L10
            java.lang.String r3 = "Dark"
            goto L12
        L10:
            java.lang.String r3 = "Light"
        L12:
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.f51429b = r3
            java.nio.charset.Charset r0 = Ic.f.f7587a
            byte[] r3 = r3.getBytes(r0)
            r2.f51430c = r3
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = r0.f51430c
            r1.update(r0)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r1, android.graphics.Bitmap r2, int r3, int r4) {
            r0 = this;
            float r0 = (float) r3
            float r1 = com.apple.android.music.utils.C4173s0.f51428d
            float r3 = r0 / r1
            float r4 = (float) r4
            float r1 = r4 / r1
            android.graphics.Bitmap r1 = com.apple.android.music.utils.C4160l0.d(r2, r3, r1)
            r2 = -1
            r3 = 1063675494(0x3f666666, float:0.9)
            com.apple.android.music.utils.C4160l0.a(r1, r2, r3)
            r2 = 1077936128(0x40400000, float:3.0)
            com.apple.android.music.utils.C4160l0.b(r1, r2)
            com.google.android.renderscript.Toolkit r2 = com.google.android.renderscript.Toolkit.f55374a
            java.lang.String r3 = "inputBitmap"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = 25
            android.graphics.Bitmap r2 = com.google.android.renderscript.Toolkit.a(r2, r1, r3)
            android.graphics.Bitmap r0 = com.apple.android.music.utils.C4160l0.d(r2, r0, r4)
            r1.recycle()
            r2.recycle()
            return r0
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.apple.android.music.utils.C4173s0
            return r0
    }

    @Override // Ic.f
    public final int hashCode() {
            r1 = this;
            java.lang.String r1 = r1.f51429b
            int r1 = r1.hashCode()
            r0 = 17
            int r1 = p103ed.l.g(r1, r0)
            return r1
    }
}
