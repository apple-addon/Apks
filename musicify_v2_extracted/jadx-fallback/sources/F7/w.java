package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4024b;

    public /* synthetic */ w(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f4023a = r2
            r0.f4024b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4023a = r2
            r0.f4024b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f4023a
            switch(r0) {
                case 0: goto L85;
                case 1: goto L31;
                case 2: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r10 = 7
            int r10 = com.apple.android.music.library3.librarypin.o.m(r10)
            java.lang.Object r8 = r8.f4024b
            H0.h r8 = (H0.h) r8
            p024b0.r.c(r8, r9, r10)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1b:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r10 = 1
            int r10 = com.apple.android.music.library3.librarypin.o.m(r10)
            java.lang.Object r8 = r8.f4024b
            O0.i r8 = (O0.i) r8
            Vb.q0.a(r8, r9, r10)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L31:
            L0.w r9 = (L0.w) r9
            java.lang.Object r8 = r8.f4024b
            oi.p r8 = (p308oi.p) r8
            java.lang.Object r8 = r8.invoke(r9, r10)
            java.util.List r8 = (java.util.List) r8
            r10 = r8
            java.util.Collection r10 = (java.util.Collection) r10
            int r0 = r10.size()
            r1 = 0
        L45:
            if (r1 >= r0) goto L77
            java.lang.Object r2 = r8.get(r1)
            if (r2 == 0) goto L74
            boolean r3 = r9.a(r2)
            if (r3 == 0) goto L54
            goto L74
        L54:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "item at index "
            r8.<init>(r9)
            r8.append(r1)
            java.lang.String r9 = " can't be saved: "
            r8.append(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L74:
            int r1 = r1 + 1
            goto L45
        L77:
            boolean r8 = r10.isEmpty()
            if (r8 != 0) goto L83
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r10)
            goto L84
        L83:
            r8 = 0
        L84:
            return r8
        L85:
            java.lang.String r9 = (java.lang.String) r9
            r0 = r10
            D7.u$a r0 = (D7.u.a) r0
            java.lang.String r10 = "id"
            kotlin.jvm.internal.l.g(r9, r10)
            java.lang.String r10 = "state"
            kotlin.jvm.internal.l.g(r0, r10)
            java.lang.Object r8 = r8.f4024b
            F7.x r8 = (F7.x) r8
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r10 = r8.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r10.getItemById(r9)
            if (r9 != 0) goto La1
            goto Lb5
        La1:
            E7.g r8 = r8.f4028c
            r8.getClass()
            D7.o r1 = E7.g.b(r9)
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 62
            D7.u$a r0 = D7.u.a.a(r0, r1, r2, r3, r4, r5, r6, r7)
        Lb5:
            return r0
    }
}
