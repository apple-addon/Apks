package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.Pair<java.lang.Float, V0.C2558y>[] f21251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f21252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f21253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f21254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f21255g;

    public Z(kotlin.Pair<java.lang.Float, V0.C2558y>[] r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            r0.f21251c = r1
            r0.f21252d = r2
            r0.f21253e = r3
            r0.f21254f = r4
            r0.f21255g = r5
            r0.<init>()
            return
    }

    @Override // V0.d0
    public final android.graphics.Shader b(long r11) {
            r10 = this;
            java.util.ArrayList r11 = new java.util.ArrayList
            kotlin.Pair<java.lang.Float, V0.y>[] r12 = r10.f21251c
            int r0 = r12.length
            r11.<init>(r0)
            int r0 = r12.length
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L23
            r3 = r12[r2]
            java.lang.Object r3 = r3.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r11.add(r3)
            int r2 = r2 + 1
            goto Lb
        L23:
            float[] r8 = p042bi.v.K0(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r12.length
            r11.<init>(r0)
            int r0 = r12.length
        L2e:
            if (r1 >= r0) goto L48
            r2 = r12[r1]
            java.lang.Object r2 = r2.getSecond()
            V0.y r2 = (V0.C2558y) r2
            long r2 = r2.f23313a
            int r2 = F3.m.L(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r11.add(r2)
            int r1 = r1 + 1
            goto L2e
        L48:
            int[] r7 = p042bi.v.L0(r11)
            android.graphics.RadialGradient r3 = new android.graphics.RadialGradient
            r6 = 1065353216(0x3f800000, float:1.0)
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            float r4 = r10.f21252d
            float r5 = r10.f21253e
            r3.<init>(r4, r5, r6, r7, r8, r9)
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
            float r12 = r10.f21252d
            float r0 = r10.f21253e
            float r1 = r10.f21254f
            float r10 = r10.f21255g
            r11.setScale(r1, r10, r12, r0)
            r3.setLocalMatrix(r11)
            return r3
    }
}
