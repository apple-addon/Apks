package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements J4.C1391e1.c, Pd.b.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8115b;

    public /* synthetic */ H(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8114a = r1
            r0.f8115b = r2
            r0.<init>()
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r6 = this;
            java.lang.Object r0 = r6.f8114a
            Nd.l r0 = (Nd.l) r0
            r0.getClass()
            java.lang.Object r6 = r6.f8115b
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L13:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            long r2 = (long) r2
            Kd.c$a r4 = Kd.c.a.INVALID_PAYLOD
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            Od.c r5 = r0.f13416i
            r5.h(r2, r4, r1)
            goto L13
        L38:
            r6 = 0
            return r6
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r8, int r9) {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f8114a
            J4.e1 r1 = (J4.C1391e1) r1
            r1.getClass()
            z3.i r2 = new z3.i
            Uf.E$b r3 = Uf.E.f22670b
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            r4 = 0
        L12:
            java.lang.Object r5 = r7.f8115b
            java.util.List r5 = (java.util.List) r5
            int r6 = r5.size()
            if (r4 >= r6) goto L2f
            java.lang.Object r5 = r5.get(r4)
            z3.w r5 = (p509z3.C7059w) r5
            int r6 = r1.x0()
            android.os.Bundle r5 = r5.d(r6, r0)
            r3.c(r5)
            int r4 = r4 + r0
            goto L12
        L2f:
            Uf.l0 r7 = r3.g()
            r2.<init>(r7)
            J4.z1 r7 = r1.f8499c
            r8.I1(r7, r9, r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.F0 r2 = (com.apple.android.music.F0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            r2 = 0
            if (r3 == 0) goto La
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto Lb
        La:
            r3 = r2
        Lb:
            boolean r4 = r3 instanceof p338q8.AbstractC6147ua
            if (r4 == 0) goto L12
            q8.ua r3 = (p338q8.AbstractC6147ua) r3
            goto L13
        L12:
            r3 = r2
        L13:
            if (r3 == 0) goto L43
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r1.f8114a
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = kotlin.jvm.internal.l.c(r0, r4)
            r0 = 2131363690(0x7f0a076a, float:1.8347196E38)
            android.view.View r3 = r3.f30564d
            if (r4 == 0) goto L40
            java.lang.Object r1 = r1.f8115b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r1 = r1.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "seeAll"
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3.setTag(r0, r1)
            return
        L40:
            r3.setTag(r0, r2)
        L43:
            return
    }
}
