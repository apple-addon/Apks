package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H1.d f5974a;

    public /* synthetic */ c(H1.d r1) {
            r0 = this;
            r0.<init>()
            r0.f5974a = r1
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            D1.f r2 = (D1.f) r2
            D1.p r3 = (D1.p) r3
            D1.n r4 = (D1.n) r4
            D1.o r5 = (D1.o) r5
            H1.d r1 = r1.f5974a
            D1.f$a r0 = r1.f5979e
            int r4 = r4.f2513a
            int r5 = r5.f2514a
            D1.A r2 = r0.a(r2, r3, r4, r5)
            boolean r3 = r2 instanceof D1.A.a
            java.lang.String r4 = "null cannot be cast to non-null type android.graphics.Typeface"
            if (r3 != 0) goto L2b
            H1.o r3 = new H1.o
            H1.o r5 = r1.f5984j
            r3.<init>(r2, r5)
            r1.f5984j = r3
            java.lang.Object r1 = r3.f6009c
            kotlin.jvm.internal.l.e(r1, r4)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            return r1
        L2b:
            D1.A$a r2 = (D1.A.a) r2
            java.lang.Object r1 = r2.f2492a
            kotlin.jvm.internal.l.e(r1, r4)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            return r1
    }
}
