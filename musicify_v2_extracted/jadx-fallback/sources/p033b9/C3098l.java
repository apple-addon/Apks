package p033b9;

/* JADX INFO: renamed from: b9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3098l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35542d;

    public /* synthetic */ C3098l(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f35539a = r4
            r0.f35540b = r1
            r0.f35541c = r2
            r0.f35542d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r0 = 1
            java.lang.Object r1 = r10.f35542d
            java.lang.Object r2 = r10.f35541c
            java.lang.Object r3 = r10.f35540b
            int r10 = r10.f35539a
            switch(r10) {
                case 0: goto L24;
                case 1: goto L18;
                default: goto Lc;
            }
        Lc:
            kotlin.jvm.internal.E r3 = (kotlin.jvm.internal.E) r3
            kotlin.jvm.internal.E r2 = (kotlin.jvm.internal.E) r2
            m0.q r1 = (p251m0.q) r1
            p251m0.q.g(r3, r2, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L18:
            oi.p r3 = (p308oi.p) r3
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r1 = (java.lang.String) r1
            r3.invoke(r2, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L24:
            int r10 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r10 = r2.getValue()
            java.lang.String r10 = (java.lang.String) r10
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment r3 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment) r3
            r3.getClass()
            int r2 = r10.length()
            if (r2 != 0) goto L58
            r10 = 2132018362(0x7f1404ba, float:1.9675029E38)
            java.lang.String r10 = r3.getString(r10)
            r1 = 2132018361(0x7f1404b9, float:1.9675026E38)
            java.lang.String r1 = r3.getString(r1)
            Ba.k0 r2 = new Ba.k0
            r2.<init>(r0)
            r3.w1(r10, r1, r2)
            goto L8e
        L58:
            int r2 = r1.length()
            if (r2 != 0) goto L75
            r10 = 2132018370(0x7f1404c2, float:1.9675045E38)
            java.lang.String r10 = r3.getString(r10)
            r1 = 2132018369(0x7f1404c1, float:1.9675043E38)
            java.lang.String r1 = r3.getString(r1)
            Ba.k0 r2 = new Ba.k0
            r2.<init>(r0)
            r3.w1(r10, r1, r2)
            goto L8e
        L75:
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r0 = r3.y1()
            if (r0 == 0) goto L7f
            r0.firstName = r10
            r0.lastName = r1
        L7f:
            O4.w r4 = E1.M.g(r3)
            r6 = 0
            r9 = 14
            r5 = 2131362755(0x7f0a03c3, float:1.83453E38)
            r7 = 0
            r8 = 0
            M9.p.p(r4, r5, r6, r7, r8, r9)
        L8e:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
