package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p074d6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.common.coil.e f41379a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f41380b = 0;

    static {
            com.apple.android.music.common.coil.e r0 = new com.apple.android.music.common.coil.e
            r0.<init>()
            com.apple.android.music.common.coil.e.f41379a = r0
            r0 = 50
            com.apple.android.music.common.coil.e.f41380b = r0
            return
    }

    @Override // p074d6.i
    public final java.lang.Object a(p074d6.k r9, kotlin.coroutines.Continuation r10) {
            r8 = this;
            i6.g r8 = r9.f56659d
            java.lang.Object r0 = r8.f59591b
            j6.g r1 = r9.f56660e
            j6.a r2 = r1.f60225a
            boolean r3 = r2 instanceof p198j6.a.C0719a
            r4 = -1
            if (r3 == 0) goto L12
            j6.a$a r2 = (p198j6.a.C0719a) r2
            int r2 = r2.f60219a
            goto L13
        L12:
            r2 = r4
        L13:
            j6.a r1 = r1.f60226b
            boolean r3 = r1 instanceof p198j6.a.C0719a
            if (r3 == 0) goto L1d
            j6.a$a r1 = (p198j6.a.C0719a) r1
            int r4 = r1.f60219a
        L1d:
            i6.l r1 = r8.f59612y
            java.util.Map<java.lang.String, i6.l$b> r1 = r1.f59651a
            java.lang.String r3 = "coil_aspect_ratio"
            java.lang.Object r1 = r1.get(r3)
            i6.l$b r1 = (i6.l.b) r1
            r3 = 0
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r1.f59653a
            goto L30
        L2f:
            r1 = r3
        L30:
            java.lang.Float r1 = (java.lang.Float) r1
            i6.l r5 = r8.f59612y
            java.util.Map<java.lang.String, i6.l$b> r5 = r5.f59651a
            java.lang.String r6 = "coil_file_format"
            java.lang.Object r5 = r5.get(r6)
            i6.l$b r5 = (i6.l.b) r5
            if (r5 == 0) goto L43
            java.lang.Object r5 = r5.f59653a
            goto L44
        L43:
            r5 = r3
        L44:
            java.lang.String r5 = (java.lang.String) r5
            i6.l r6 = r8.f59612y
            java.util.Map<java.lang.String, i6.l$b> r6 = r6.f59651a
            java.lang.String r7 = "coil_crop_code"
            java.lang.Object r6 = r6.get(r7)
            i6.l$b r6 = (i6.l.b) r6
            if (r6 == 0) goto L56
            java.lang.Object r3 = r6.f59653a
        L56:
            java.lang.String r3 = (java.lang.String) r3
            if (r2 <= 0) goto Ld4
            if (r4 <= 0) goto Ld4
            boolean r6 = r0 instanceof java.lang.String
            if (r6 == 0) goto Ld4
            java.lang.String r0 = (java.lang.String) r0
            if (r1 == 0) goto L69
            float r1 = r1.floatValue()
            goto L6c
        L69:
            float r1 = (float) r2
            float r4 = (float) r4
            float r1 = r1 / r4
        L6c:
            int r4 = com.apple.android.music.common.coil.e.f41380b
            int r6 = r2 % r4
            if (r6 == 0) goto L7d
            float r2 = (float) r2
            float r6 = (float) r4
            float r2 = r2 / r6
            double r6 = (double) r2
            double r6 = java.lang.Math.ceil(r6)
            float r2 = (float) r6
            int r2 = (int) r2
            int r2 = r2 * r4
        L7d:
            float r4 = (float) r2
            float r4 = r4 / r1
            int r1 = (int) r4
            if (r5 != 0) goto L88
            com.apple.android.music.common.coil.a r4 = com.apple.android.music.common.coil.a.JPG
            java.lang.String r5 = r4.a()
        L88:
            java.lang.String r4 = "{f}"
            java.lang.String r0 = Gj.w.B(r0, r4, r5)
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "{w}"
            java.lang.String r0 = Gj.w.B(r0, r5, r4)
            java.lang.String r4 = java.lang.String.valueOf(r1)
            java.lang.String r5 = "{h}"
            java.lang.String r0 = Gj.w.B(r0, r5, r4)
            java.lang.String r4 = "{p3}"
            java.lang.String r5 = ""
            java.lang.String r0 = Gj.w.B(r0, r4, r5)
            if (r3 != 0) goto Lad
            r3 = r5
        Lad:
            java.lang.String r4 = "{c}"
            java.lang.String r0 = Gj.w.B(r0, r4, r3)
            java.lang.String r3 = "/"
            java.lang.String r4 = "x"
            java.lang.String r5 = "bb"
            java.lang.String r1 = B3.b.a(r3, r2, r4, r1, r5)
            java.lang.String r2 = "/0x0bb"
            java.lang.String r0 = Gj.w.B(r0, r2, r1)
            i6.g$a r8 = p178i6.g.a(r8)
            r8.f59616c = r0
            i6.g r8 = r8.a()
            gi.c r10 = (p150gi.c) r10
            java.lang.Object r8 = r9.b(r8, r10)
            return r8
        Ld4:
            gi.c r10 = (p150gi.c) r10
            java.lang.Object r8 = r9.b(r8, r10)
            return r8
    }
}
