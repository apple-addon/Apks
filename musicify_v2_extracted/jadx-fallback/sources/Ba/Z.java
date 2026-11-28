package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1067b;

    public /* synthetic */ Z(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1066a = r2
            r0.f1067b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ Z(com.apple.android.music.collection2.fragment.AlbumPageFragment r2) {
            r1 = this;
            r0 = 1
            r1.f1066a = r0
            r1.<init>()
            r1.f1067b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            java.lang.Object r1 = r2.f1067b
            int r2 = r2.f1066a
            switch(r2) {
                case 0: goto Lae;
                case 1: goto L1b;
                default: goto L8;
            }
        L8:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            oi.a r1 = (p308oi.a) r1
            p453w7.C6570g.a(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            D7.n r3 = (D7.n) r3
            D7.d r4 = (D7.d) r4
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r2 = "identity"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "action"
            kotlin.jvm.internal.l.g(r4, r2)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            r1.getClass()
            java.util.Objects.toString(r4)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            java.lang.String r3 = r3.f2711a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getItemById(r3)
            if (r2 != 0) goto L40
            goto La5
        L40:
            E7.g r3 = E7.g.f3220a
            r3.getClass()
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L59
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
            if (r3 != r0) goto L59
            E7.z r3 = new E7.z
            r3.<init>(r4)
            goto L5b
        L59:
            E7.A r3 = E7.A.f3199a
        L5b:
            boolean r4 = r3 instanceof E7.z
            if (r4 == 0) goto L94
            E7.z r3 = (E7.z) r3
            D7.d r3 = r3.f3259a
            D7.d$d r4 = D7.d.C0028d.f2684a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L88
            o7.E r3 = r1.z1()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r4 = r1.y1()
            int r4 = r4.getLaunchMode()
            r1 = 0
            if (r4 != r0) goto L7b
            goto L7c
        L7b:
            r0 = r1
        L7c:
            r3.getClass()
            r4 = 0
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r4, r1)
            r3.v0(r2, r0)
            goto La5
        L88:
            o7.E r3 = r1.z1()
            android.os.Bundle r4 = r1.getArguments()
            r3.K0(r2, r4)
            goto La5
        L94:
            E7.A r2 = E7.A.f3199a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto La8
            androidx.fragment.app.t r2 = r1.getActivity()
            if (r2 == 0) goto La5
            com.apple.android.music.common.r.u0(r2)
        La5:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        La8:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        Lae:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 7
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            Ba.j0 r1 = (Ba.j0) r1
            r1.b(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
