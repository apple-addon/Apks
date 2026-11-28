package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4158k0 extends Rc.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f51329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f51330d;

    public C4158k0(boolean r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L8
            java.lang.String r0 = "Dark"
            goto La
        L8:
            java.lang.String r0 = "Light"
        La:
            java.lang.String r1 = "com.apple.android.music.utils.ImageBlurTransformation."
            java.lang.String r0 = r1.concat(r0)
            r2.f51329c = r0
            r2.f51328b = r3
            java.nio.charset.Charset r3 = Ic.f.f7587a
            byte[] r3 = r0.getBytes(r3)
            r2.f51330d = r3
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = r0.f51330d
            r1.update(r0)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r2, android.graphics.Bitmap r3, int r4, int r5) {
            r1 = this;
            float r2 = (float) r4
            r4 = 1096810496(0x41600000, float:14.0)
            float r0 = r2 / r4
            float r5 = (float) r5
            float r4 = r5 / r4
            android.graphics.Bitmap r3 = com.apple.android.music.utils.C4160l0.d(r3, r0, r4)
            boolean r1 = r1.f51328b
            if (r1 == 0) goto L13
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L14
        L13:
            r4 = -1
        L14:
            if (r1 == 0) goto L19
            r1 = 1056964608(0x3f000000, float:0.5)
            goto L1b
        L19:
            r1 = 1048576000(0x3e800000, float:0.25)
        L1b:
            com.apple.android.music.utils.C4160l0.a(r3, r4, r1)
            r1 = 1077936128(0x40400000, float:3.0)
            com.apple.android.music.utils.C4160l0.b(r3, r1)
            com.google.android.renderscript.Toolkit r1 = com.google.android.renderscript.Toolkit.f55374a
            java.lang.String r4 = "inputBitmap"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 20
            android.graphics.Bitmap r1 = com.google.android.renderscript.Toolkit.a(r1, r3, r4)
            android.graphics.Bitmap r2 = com.apple.android.music.utils.C4160l0.d(r1, r2, r5)
            r3.recycle()
            r1.recycle()
            return r2
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.apple.android.music.utils.C4158k0
            return r0
    }

    @Override // Ic.f
    public final int hashCode() {
            r1 = this;
            java.lang.String r1 = r1.f51329c
            int r1 = r1.hashCode()
            r0 = 17
            int r1 = p103ed.l.g(r1, r0)
            return r1
    }
}
