package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class V implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2279b;

    public /* synthetic */ V(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2278a = r2
            r0.f2279b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.Object r0 = r9.f2279b
            int r9 = r9.f2278a
            switch(r9) {
                case 0: goto L9b;
                case 1: goto L86;
                case 2: goto L7e;
                case 3: goto L5f;
                case 4: goto L53;
                case 5: goto L4c;
                case 6: goto L41;
                case 7: goto L36;
                case 8: goto L24;
                case 9: goto L16;
                case 10: goto Le;
                default: goto L7;
            }
        L7:
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            kotlin.Unit r9 = com.apple.android.music.replayinapp.ReplayRoomFragment.C1(r0)
            return r9
        Le:
            w0.N4 r0 = (p446w0.N4) r0
            r0.dismiss()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L16:
            w0.y1 r9 = new w0.y1
            r1 = 0
            r9.<init>(r1)
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L24:
            int r9 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            la.L1 r9 = new la.L1
            com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
            androidx.fragment.app.t r1 = r0.requireActivity()
            android.os.Bundle r0 = r0.getArguments()
            r9.<init>(r1, r0)
            return r9
        L36:
            java.lang.String r9 = "android.permission.ACCESS_COARSE_LOCATION"
            f.j r0 = (p110f.j) r0
            r1 = 0
            r0.a(r9, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L41:
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            boolean r9 = com.apple.mediaservices.amskit.network.HTTPResponse.a(r0)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        L4c:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r0
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.h(r0)
            return r9
        L53:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r0 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r0
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r9 = r0.g1()
            r9.loadEditProfile()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L5f:
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r1 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r1.A1()
            r9.undo()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNDO
            java.lang.String r5 = r1.getMetricPageId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r6 = 0
            r7 = 0
            r4 = 0
            r8 = 492(0x1ec, float:6.9E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L7e:
            b0.m1 r0 = (p024b0.InterfaceC3024m1) r0
            r0.a()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L86:
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r9 = r0.keySet()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "update(): PATCH rejected for "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            return r9
        L9b:
            V.Z r0 = (V.Z) r0
            V.E r9 = r0.i()
            O.D0 r0 = r9.a()
            int[] r1 = Ck.Y.a.f2291a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto Lc2
            r1 = 2
            if (r0 != r1) goto Lbc
            long r0 = r9.c()
            r9 = 32
            long r0 = r0 >> r9
        Lba:
            int r9 = (int) r0
            goto Lcd
        Lbc:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        Lc2:
            long r0 = r9.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            goto Lba
        Lcd:
            float r9 = (float) r9
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            float r9 = r9 * r0
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
    }
}
