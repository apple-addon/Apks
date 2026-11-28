package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends android.text.style.ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint.FontMetricsInt f16457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R2.n f16458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f16459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16460d;

    public i(R2.n r2) {
            r1 = this;
            r1.<init>()
            android.graphics.Paint$FontMetricsInt r0 = new android.graphics.Paint$FontMetricsInt
            r0.<init>()
            r1.f16457a = r0
            r0 = -1
            r1.f16459c = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.f16460d = r0
            java.lang.String r0 = "rasterizer cannot be null"
            p133g1.c.f(r2, r0)
            r1.f16458b = r2
            return
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(android.graphics.Paint r5, @android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r6, int r7, int r8, android.graphics.Paint.FontMetricsInt r9) {
            r4 = this;
            android.graphics.Paint$FontMetricsInt r6 = r4.f16457a
            r5.getFontMetricsInt(r6)
            int r5 = r6.descent
            int r7 = r6.ascent
            int r5 = r5 - r7
            int r5 = java.lang.Math.abs(r5)
            float r5 = (float) r5
            r7 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r7
            R2.n r7 = r4.f16458b
            S2.a r8 = r7.b()
            r0 = 14
            int r1 = r8.a(r0)
            r2 = 0
            if (r1 == 0) goto L2b
            java.nio.ByteBuffer r3 = r8.f19099b
            int r8 = r8.f19098a
            int r1 = r1 + r8
            short r8 = r3.getShort(r1)
            goto L2c
        L2b:
            r8 = r2
        L2c:
            float r8 = (float) r8
            float r5 = r5 / r8
            r4.f16460d = r5
            S2.a r5 = r7.b()
            int r8 = r5.a(r0)
            if (r8 == 0) goto L42
            java.nio.ByteBuffer r0 = r5.f19099b
            int r5 = r5.f19098a
            int r8 = r8 + r5
            r0.getShort(r8)
        L42:
            S2.a r5 = r7.b()
            r7 = 12
            int r7 = r5.a(r7)
            if (r7 == 0) goto L57
            java.nio.ByteBuffer r8 = r5.f19099b
            int r5 = r5.f19098a
            int r7 = r7 + r5
            short r2 = r8.getShort(r7)
        L57:
            float r5 = (float) r2
            float r7 = r4.f16460d
            float r5 = r5 * r7
            int r5 = (int) r5
            short r5 = (short) r5
            r4.f16459c = r5
            if (r9 == 0) goto L71
            int r4 = r6.ascent
            r9.ascent = r4
            int r4 = r6.descent
            r9.descent = r4
            int r4 = r6.top
            r9.top = r4
            int r4 = r6.bottom
            r9.bottom = r4
        L71:
            return r5
    }
}
