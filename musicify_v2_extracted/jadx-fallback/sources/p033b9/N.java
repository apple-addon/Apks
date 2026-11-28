package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35440c;

    public /* synthetic */ N(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35438a = r2
            r0.f35439b = r1
            r0.f35440c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            java.lang.Object r0 = r10.f35440c
            java.lang.Object r1 = r10.f35439b
            int r10 = r10.f35438a
            switch(r10) {
                case 0: goto L7d;
                case 1: goto L73;
                case 2: goto L5a;
                default: goto L9;
            }
        L9:
            T0.o r1 = (T0.InterfaceC2347o) r1
            r10 = 0
            r1.x(r10)
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r1 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r1.A1()
            Qj.x0 r10 = r10.getEditState()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r10 == r0) goto L57
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r1.A1()
            android.os.Bundle r0 = r1.getArguments()
            O4.w r2 = E1.M.g(r1)
            r10.startAddMusicMode(r0, r2)
            r1.D1()
            android.content.Context r3 = r1.requireContext()
            com.apple.android.music.metrics.b r10 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r6 = "addMusic"
            r9 = 0
            r7 = 0
            r8 = 0
            r4 = r2
            com.apple.android.music.metrics.b.t(r3, r4, r5, r6, r7, r8, r9)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            java.lang.String r5 = r1.getMetricPageId()
            r6 = 0
            r7 = 0
            r4 = 0
            r8 = 492(0x1ec, float:6.9E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r1, r2, r3, r4, r5, r6, r7, r8)
        L57:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L5a:
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r1.x1()
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r10.playlistDescriptionUpdated(r0)
            r1.onBackPressed()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L73:
            S.u1 r1 = (S.u1) r1
            com.apple.android.music.model.Link r0 = (com.apple.android.music.model.Link) r0
            r1.invoke(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L7d:
            int r10 = com.apple.android.music.icloud2.fragment.FamilyInviteFragment.f43370f
            com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a r0 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment.a) r0
            java.lang.String r10 = r0.f43373a
            r0 = 1
            com.apple.android.music.icloud2.fragment.FamilyInviteFragment r1 = (com.apple.android.music.icloud2.fragment.FamilyInviteFragment) r1
            r1.x1(r10, r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
