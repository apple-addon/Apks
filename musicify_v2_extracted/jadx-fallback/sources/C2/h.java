package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Ve.InterfaceC2603f, C3.C1004w.a, androidx.fragment.app.M, Dh.e, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1603a;

    public /* synthetic */ h(java.lang.Object r1) {
            r0 = this;
            r0.f1603a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1603a
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider) r0
            v6.c r1 = (p434v6.c) r1
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.k(r0, r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            int r0 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getStackTrace()
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = "ignore_search"
            boolean r0 = r1.equals(r0)
            java.lang.Object r2 = r2.f1603a
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r2 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r2
            if (r0 != 0) goto L2e
            com.apple.android.music.search.fragments.viewpager.b r0 = r2.t1()
            if (r0 == 0) goto L2e
            com.apple.android.music.search.fragments.viewpager.b r0 = r2.t1()
            kotlin.jvm.internal.l.d(r0)
            Da.a$a r1 = Da.a.EnumC0030a.STORE
            r0.G1(r3, r1)
        L2e:
            r2.x1()
            Kh.i r2 = Kh.i.f11080a
            return r2
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r7, android.os.Bundle r8) {
            r6 = this;
            int r0 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r7 = com.apple.android.music.utils.G.f51106c
            java.lang.String r8 = r8.getString(r7)
            if (r8 != 0) goto L10
            return
        L10:
            java.lang.Object r6 = r6.f1603a
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r6 = (com.apple.android.music.icloud2.fragment.FamilyInfoFragment) r6
            O4.w r0 = E1.M.g(r6)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r7, r8)
            java.lang.String r7 = com.apple.android.music.utils.G.f51107d
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r6 = r6.z1()
            Qj.x0 r6 = r6.getState()
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r6 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r6
            boolean r6 = r6.f43502d
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r1, r8}
            android.os.Bundle r2 = p352r2.c.a(r6)
            r3 = 0
            r4 = 0
            r1 = 2131362752(0x7f0a03c0, float:1.8345293E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f1603a
            J4.o1$c r0 = (J4.C1441o1.c) r0
            J4.m4 r0 = r0.f8863a
            boolean r0 = r0.f8818x
            r1.onIsPlayingChanged(r0)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r5) {
            r4 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            boolean r0 = r5 instanceof p227ke.b
            if (r0 == 0) goto L1c
            java.util.Set<java.lang.Integer> r0 = D2.a.f2539a
            r1 = r5
            ke.b r1 = (p227ke.b) r1
            com.google.android.gms.common.api.Status r1 = r1.f62858a
            int r1 = r1.f52827a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1c
            java.lang.String r0 = "GET_INTERRUPTED"
            goto L1e
        L1c:
            java.lang.String r0 = "GET_NO_CREDENTIALS"
        L1e:
            java.lang.Object r4 = r4.f1603a
            androidx.credentials.playservices.HiddenActivity r4 = (androidx.credentials.playservices.HiddenActivity) r4
            android.os.ResultReceiver r1 = r4.f30546a
            kotlin.jvm.internal.l.d(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "During begin sign in, failure response from one tap: "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r4.a(r1, r0, r5)
            return
    }
}
