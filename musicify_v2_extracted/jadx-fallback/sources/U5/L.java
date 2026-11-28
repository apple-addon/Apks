package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22103c;

    public /* synthetic */ L(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22101a = r2
            r0.f22102b = r1
            r0.f22103c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f22101a
            switch(r0) {
                case 0: goto L87;
                case 1: goto L78;
                case 2: goto L5e;
                case 3: goto L33;
                default: goto L5;
            }
        L5:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f22102b
            kotlin.jvm.internal.B r0 = (kotlin.jvm.internal.B) r0
            boolean r0 = r0.f62965a
            java.lang.Object r2 = r2.f22103c
            android.content.Context r2 = (android.content.Context) r2
            if (r0 == 0) goto L23
            r0 = 2132019472(0x7f140910, float:1.967728E38)
            java.lang.String r2 = r2.getString(r0)
            kotlin.jvm.internal.l.d(r2)
            goto L2d
        L23:
            r0 = 2132020095(0x7f140b7f, float:1.9678543E38)
            java.lang.String r2 = r2.getString(r0)
            kotlin.jvm.internal.l.d(r2)
        L2d:
            p447w1.H.p(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L33:
            java.lang.Object r0 = r2.f22102b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r2.f22103c
            java.lang.String r2 = (java.lang.String) r2
            o5.a r3 = (p295o5.a) r3
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "DELETE FROM cached_recommendation WHERE parentId = ? AND type = ?"
            o5.c r3 = r3.J0(r1)
            r1 = 1
            r3.J(r1, r0)     // Catch: java.lang.Throwable -> L59
            r0 = 2
            r3.J(r0, r2)     // Catch: java.lang.Throwable -> L59
            r3.H0()     // Catch: java.lang.Throwable -> L59
            r3.close()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L59:
            r2 = move-exception
            r3.close()
            throw r2
        L5e:
            U.E r3 = (U.E) r3
            java.lang.String r0 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f22102b
            oi.l r0 = (p308oi.l) r0
            if (r0 == 0) goto L6e
            r0.invoke(r3)
        L6e:
            java.lang.Object r2 = r2.f22103c
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L78:
            java.lang.Object r0 = r2.f22103c
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r0
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            java.lang.Object r2 = r2.f22102b
            androidx.lifecycle.MediatorLiveData r2 = (androidx.lifecycle.MediatorLiveData) r2
            kotlin.Unit r2 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.a(r2, r0, r3)
            return r2
        L87:
            o5.a r3 = (p295o5.a) r3
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f22102b
            U5.S r0 = (U5.S) r0
            U5.S$b r0 = r0.f22117c
            java.lang.Object r2 = r2.f22103c
            U5.z r2 = (U5.z) r2
            r0.handle(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
