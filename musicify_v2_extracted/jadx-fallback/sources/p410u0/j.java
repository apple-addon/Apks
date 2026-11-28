package p410u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j extends kotlin.jvm.internal.C5257a implements p308oi.p<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> {
    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Float r5, kotlin.coroutines.Continuation<? super java.lang.Float> r6) {
            r4 = this;
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            java.lang.Object r4 = r4.f62973a
            u0.m r4 = (p410u0.m) r4
            boolean r6 = r4.b()
            r0 = 0
            if (r6 == 0) goto L14
            goto L4e
        L14:
            float r6 = r4.a()
            z0.z0 r1 = r4.f76384g
            float r1 = r1.a()
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto L2d
            z0.t0 r6 = r4.f76379b
            java.lang.Object r6 = r6.getValue()
            oi.a r6 = (p308oi.a) r6
            r6.invoke()
        L2d:
            u0.l r6 = new u0.l
            r1 = 0
            r6.<init>(r4, r0, r1)
            r2 = 3
            Nj.G r3 = r4.f76378a
            Nj.C1699g.c(r3, r1, r1, r6, r2)
            z0.z0 r4 = r4.f76383f
            float r6 = r4.a()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L45
        L43:
            r5 = r0
            goto L4a
        L45:
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 >= 0) goto L4a
            goto L43
        L4a:
            r4.o(r0)
            r0 = r5
        L4e:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r0)
            return r4
    }
}
