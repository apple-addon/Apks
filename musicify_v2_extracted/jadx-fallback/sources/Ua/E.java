package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22277e;

    public /* synthetic */ E(Ta.EnumC2380e r2, java.util.Map r3, android.content.Context r4, int r5) {
            r1 = this;
            r0 = 0
            r1.f22273a = r0
            r1.<init>()
            r1.f22275c = r2
            r1.f22276d = r3
            r1.f22277e = r4
            r1.f22274b = r5
            return
    }

    public /* synthetic */ E(p069d1.a r2, p308oi.p r3, int r4, java.util.List r5) {
            r1 = this;
            r0 = 1
            r1.f22273a = r0
            r1.<init>()
            r1.f22275c = r2
            r1.f22276d = r3
            r1.f22274b = r4
            r1.f22277e = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            java.lang.Object r0 = r6.f22277e
            java.lang.Object r1 = r6.f22276d
            int r2 = r6.f22274b
            java.lang.Object r3 = r6.f22275c
            int r6 = r6.f22273a
            switch(r6) {
                case 0: goto L21;
                default: goto Ld;
            }
        Ld:
            r6 = 0
            d1.a r3 = (p069d1.a) r3
            r3.a(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            oi.p r1 = (p308oi.p) r1
            java.util.List r0 = (java.util.List) r0
            r1.invoke(r6, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L21:
            int[] r6 = Ua.F.g.f22306a
            Ta.e r3 = (Ta.EnumC2380e) r3
            int r3 = r3.ordinal()
            r6 = r6[r3]
            r3 = 1
            if (r6 == r3) goto L42
            r3 = 2
            if (r6 == r3) goto L42
            r3 = 3
            if (r6 == r3) goto L3e
            r3 = 4
            if (r6 != r3) goto L38
            goto L3e
        L38:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L3e:
            r6 = 2131231889(0x7f080491, float:1.8079872E38)
            goto L45
        L42:
            r6 = 2131231888(0x7f080490, float:1.807987E38)
        L45:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r4 = r1.get(r3)
            if (r4 != 0) goto L7a
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
            r4.<init>()
            r5 = 21
            r4.inSampleSize = r5
            kotlin.Unit r5 = kotlin.Unit.f62964a
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeResource(r0, r6, r4)
            kotlin.jvm.internal.l.d(r6)
            z0.T r0 = Ua.X.f22387a
            com.google.android.renderscript.Toolkit r0 = com.google.android.renderscript.Toolkit.f55374a
            r4 = 25
            android.graphics.Bitmap r6 = com.google.android.renderscript.Toolkit.a(r0, r6, r4)
            android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.b(r6, r2, r2)
            r1.put(r3, r4)
        L7a:
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            return r4
    }
}
