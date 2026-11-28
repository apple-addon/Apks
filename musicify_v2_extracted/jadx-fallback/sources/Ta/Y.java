package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21250c;

    public /* synthetic */ Y(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f21248a = r2
            r0.f21249b = r1
            r0.f21250c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f21250c
            java.lang.Object r1 = r4.f21249b
            int r4 = r4.f21248a
            switch(r4) {
                case 0: goto La0;
                case 1: goto L97;
                case 2: goto L23;
                default: goto L9;
            }
        L9:
            com.apple.android.music.replayinapp.a$a r4 = com.apple.android.music.replayinapp.a.Companion
            com.apple.android.music.mediaapi.models.internals.Comparison r1 = (com.apple.android.music.mediaapi.models.internals.Comparison) r1
            java.lang.String r1 = r1.getType()
            r4.getClass()
            r4 = 1
            com.apple.android.music.replayinapp.a r4 = com.apple.android.music.replayinapp.a.C0564a.c(r1, r4)
            if (r4 == 0) goto L20
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r4)
        L20:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L23:
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r1.A1()
            J9.a r4 = r4.getPlaylistSession()
            if (r4 == 0) goto L36
            J9.a$a r2 = J9.a.EnumC0078a.END
            r4.t(r2)
        L36:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r4 = r0.getValue()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r2 = -1
            if (r4 == r2) goto L84
            java.lang.Object r4 = r0.getValue()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getSecond()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 == r2) goto L84
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r1.A1()
            java.lang.Object r1 = r0.getValue()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r3 = r0.getValue()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4.moveItem(r1, r3)
        L84:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.<init>(r1, r2)
            r0.setValue(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L97:
            oi.l r1 = (p308oi.l) r1
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$a r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.e.a) r0
            kotlin.Unit r4 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b(r1, r0)
            return r4
        La0:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r4 = r0.getValue()
            oi.a r4 = (p308oi.a) r4
            java.lang.Object r4 = r4.invoke()
            O1.f r4 = (O1.f) r4
            float r4 = r4.f14397a
            java.lang.String r0 = "density"
            O1.c r1 = (O1.c) r1
            kotlin.jvm.internal.l.g(r1, r0)
            float r4 = r1.A1(r4)
            r0 = 1084227584(0x40a00000, float:5.0)
            float r4 = r4 / r0
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 * r0
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
    }
}
