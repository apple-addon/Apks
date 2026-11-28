package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2363b;

    public /* synthetic */ j0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2362a = r2
            r0.f2363b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f2362a
            switch(r0) {
                case 0: goto Lb1;
                case 1: goto L78;
                case 2: goto L6d;
                case 3: goto L25;
                case 4: goto L11;
                default: goto L5;
            }
        L5:
            q0.N r7 = (p331q0.N) r7
            q0.M r0 = new q0.M
            java.lang.Object r6 = r6.f2363b
            oi.l r6 = (p308oi.l) r6
            r0.<init>(r7, r6)
            return r0
        L11:
            i1.x r7 = (p173i1.x) r7
            r0 = 0
            long r0 = Oc.c.m(r7, r0)
            java.lang.Object r6 = r6.f2363b
            b0.m1 r6 = (p024b0.InterfaceC3024m1) r6
            r6.e(r0)
            r7.a()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L25:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.Object r6 = r6.f2363b
            l0.b1 r6 = (p233l0.b1) r6
            boolean r0 = r6.f63157W
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L3b
            if (r0 == 0) goto L60
            r6.y2(r1)
            goto L60
        L3b:
            r6.u2()
            l0.m1 r7 = r6.f63153Q
            k0.e r0 = r7.f63325a
            b0.b1 r1 = r7.f63326b
            n0.c r3 = p270n0.c.MergeIfPossible
            k0.a r4 = r0.f61749b
            l0.n r4 = r4.a()
            r4.b()
            k0.a r4 = r0.f61749b
            r5 = 0
            r4.e(r5)
            r7.l(r4)
            p213k0.e.a(r0, r1, r2, r3)
            l0.m1 r7 = r6.f63153Q
            r7.a()
        L60:
            I.Q r7 = new I.Q
            r0 = 11
            r7.<init>(r6, r0)
            p291o1.C5574l0.a(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6d:
            java.lang.Object r6 = r6.f2363b
            com.apple.mediaservices.amskit.network.HTTPResponse r6 = (com.apple.mediaservices.amskit.network.HTTPResponse) r6
            java.lang.String r7 = (java.lang.String) r7
            java.io.ByteArrayInputStream r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.c(r6, r7)
            return r6
        L78:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_destination_id"
            r2 = 2131362410(0x7f0a026a, float:1.83446E38)
            r0.putInt(r1, r2)
            java.lang.String r1 = "mediaentity_item_collaborator"
            r0.putSerializable(r1, r7)
            java.lang.Object r6 = r6.f2363b
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r6 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r6
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r6.d1()
            com.apple.android.music.model.Playlist r7 = r7.getPlaylistCollectionItemView()
            java.lang.String r1 = "collection_item_view"
            r0.putSerializable(r1, r7)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment r7 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment
            r7.<init>()
            r7.setArguments(r0)
            androidx.fragment.app.G r6 = r6.getChildFragmentManager()
            java.lang.String r0 = "collaboratorDetail"
            r7.show(r6, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb1:
            V0.M r7 = (V0.M) r7
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f2363b
            Ck.r0 r6 = (Ck.r0) r6
            long r0 = r6.e()
            r6 = 32
            long r0 = r0 >> r6
            int r6 = (int) r0
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r7.L1(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
