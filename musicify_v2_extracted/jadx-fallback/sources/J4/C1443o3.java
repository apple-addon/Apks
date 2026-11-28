package J4;

/* JADX INFO: renamed from: J4.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1443o3 implements J4.i4.f, M0.e, com.google.android.material.tabs.c.b, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8899b;

    public /* synthetic */ C1443o3(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8898a = r2
            r0.f8899b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f8898a
            switch(r0) {
                case 3: goto L15;
                default: goto L5;
            }
        L5:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            java.lang.Object r2 = r2.f8899b
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ka.c r0 = r2.f49185g
            r1 = 3
            r0.t(r3, r1)
            r2.u1()
            return
        L15:
            java.lang.Object r2 = r2.f8899b
            com.apple.android.music.room.BaseRoomViewModel r2 = (com.apple.android.music.room.BaseRoomViewModel) r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            com.apple.android.music.room.BaseRoomViewModel.b(r2, r3)
            return
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r4, int r5) {
            r3 = this;
            java.lang.Object r3 = r3.f8899b
            com.apple.android.music.common.ReactionsFragment r3 = (com.apple.android.music.common.ReactionsFragment) r3
            java.lang.String r0 = "  "
            r1 = 0
            if (r5 != 0) goto L38
            r5 = 2132019294(0x7f14085e, float:1.9676919E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r3 = r3.d1()
            java.util.List r3 = r3.getAllReactions()
            if (r3 == 0) goto L22
            int r3 = r3.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
        L22:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r0)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r4.b(r3)
            return
        L38:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r2 = r3.d1()
            java.util.List r2 = r2.getReactionList()
            int r5 = r5 + (-1)
            java.lang.Object r5 = r2.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.common.actionsheet.ReactionsViewModel r3 = r3.d1()
            java.util.Map r3 = r3.getReactionToListMap()
            java.lang.Object r3 = r3.get(r5)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L60
            int r3 = r3.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
        L60:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r0)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r4.b(r3)
            return
    }

    @Override // M0.e
    public void dispose() {
            r2 = this;
            java.lang.Object r2 = r2.f8899b
            oi.p r2 = (p308oi.p) r2
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            java.lang.Object r1 = M0.n.f11913h     // Catch: java.lang.Throwable -> L17
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L17
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L17
            java.util.ArrayList r2 = p042bi.v.q0(r1, r2)     // Catch: java.lang.Throwable -> L17
            M0.n.f11913h = r2     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            return
        L17:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r3, J4.C1452q2.e r4, int r5) {
            r2 = this;
            J4.b2 r3 = (J4.C1377b2) r3
            J4.q2$e r5 = r3.z(r4)
            J4.A1$b$b r0 = r3.f8440H
            J4.A1$b r1 = r3.f8439G
            java.lang.Object r2 = r2.f8899b
            java.lang.String r2 = (java.lang.String) r2
            Zf.o r5 = r0.q(r1, r5, r2)
            J4.Z1 r0 = new J4.Z1
            r0.<init>(r3, r4, r2)
            J4.U1 r2 = new J4.U1
            r2.<init>(r3)
            r5.o(r0, r2)
            return r5
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.E0 r1 = (com.apple.android.music.E0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8899b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.j(r0, r1, r2, r3)
            return
    }
}
