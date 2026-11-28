package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f392c;

    public /* synthetic */ h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f390a = r2
            r0.f391b = r1
            r0.f392c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r11.f392c
            java.lang.Object r5 = r11.f391b
            int r11 = r11.f390a
            switch(r11) {
                case 0: goto L10f;
                case 1: goto Ld5;
                case 2: goto Laf;
                case 3: goto La3;
                case 4: goto L4d;
                case 5: goto L23;
                case 6: goto L18;
                default: goto Ld;
            }
        Ld:
            com.apple.android.music.storeapi.model.BagConfig r12 = (com.apple.android.music.storeapi.model.BagConfig) r12
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl r5 = (com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl) r5
            oi.q r4 = (p308oi.q) r4
            kotlin.Unit r11 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.a(r5, r4, r12)
            return r11
        L18:
            o5.a r12 = (p295o5.a) r12
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r5 = (com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl) r5
            java.util.List r4 = (java.util.List) r4
            kotlin.Unit r11 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.e(r5, r4, r12)
            return r11
        L23:
            q7.l r12 = (p337q7.l) r12
            java.lang.String r11 = "multiSelectMode"
            kotlin.jvm.internal.l.g(r12, r11)
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r12)
            q7.l r11 = p337q7.l.SELECT_ALL
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r5 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r5
            if (r12 != r11) goto L3f
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r5.A1()
            r11.selectAllForDeletion(r3)
            goto L4a
        L3f:
            q7.l r11 = p337q7.l.DESELECT_ALL
            if (r12 != r11) goto L4a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r5.A1()
            r11.selectAllForDeletion(r2)
        L4a:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4d:
            m1.y0$a r12 = (m1.y0.a) r12
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L73
            int r11 = r5.size()
            r6 = r2
        L58:
            if (r6 >= r11) goto L73
            java.lang.Object r7 = r5.get(r6)
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r8 = r7.component1()
            m1.y0 r8 = (p252m1.y0) r8
            java.lang.Object r7 = r7.component2()
            O1.j r7 = (O1.j) r7
            long r9 = r7.f14400a
            m1.y0.a.j(r12, r8, r9)
            int r6 = r6 + r3
            goto L58
        L73:
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto La0
            int r11 = r4.size()
        L7b:
            if (r2 >= r11) goto La0
            java.lang.Object r5 = r4.get(r2)
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r6 = r5.component1()
            m1.y0 r6 = (p252m1.y0) r6
            java.lang.Object r5 = r5.component2()
            oi.a r5 = (p308oi.a) r5
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r5.invoke()
            O1.j r5 = (O1.j) r5
            long r7 = r5.f14400a
            goto L9b
        L9a:
            r7 = r0
        L9b:
            m1.y0.a.j(r12, r6, r7)
            int r2 = r2 + r3
            goto L7b
        La0:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        La3:
            java.util.Map r12 = (java.util.Map) r12
            W.v0 r11 = new W.v0
            L0.l r4 = (L0.l) r4
            L0.n r5 = (L0.n) r5
            r11.<init>(r5, r12, r4)
            return r11
        Laf:
            m1.A r12 = (p252m1.A) r12
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r12, r11)
            long r0 = r12.I(r0)
            U0.c r11 = new U0.c
            r11.<init>(r0)
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r5.setValue(r11)
            long r11 = r12.a()
            O1.l r0 = new O1.l
            r0.<init>(r11)
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Ld5:
            android.content.Context r12 = (android.content.Context) r12
            java.lang.String r11 = "context"
            kotlin.jvm.internal.l.g(r12, r11)
            android.view.LayoutInflater r11 = android.view.LayoutInflater.from(r12)
            q8.W2 r12 = androidx.databinding.g.f30585b
            r0 = 2131559582(0x7f0d049e, float:1.8744512E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r11 = androidx.databinding.g.d(r11, r0, r1, r2, r12)
            q8.Na r11 = (p338q8.Na) r11
            eightbitlab.com.blurview.BlurView r11 = r11.f70659X
            android.app.Activity r5 = (android.app.Activity) r5
            android.view.Window r12 = r5.getWindow()
            android.view.View r12 = r12.getDecorView()
            java.lang.String r0 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            eightbitlab.com.blurview.BlurTarget r4 = (eightbitlab.com.blurview.BlurTarget) r4
            nh.a r0 = r11.b(r4)
            nh.a r0 = r0.c()
            android.graphics.drawable.Drawable r12 = r12.getBackground()
            r0.d(r12)
            return r11
        L10f:
            U.E r12 = (U.E) r12
            java.lang.String r11 = "$this$StackedListScreen"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.room2.b$c r4 = (com.apple.android.music.room2.b.c) r4
            java.lang.String r11 = r4.f48695b
            com.apple.android.music.room2.PathRoomFragment r5 = (com.apple.android.music.room2.PathRoomFragment) r5
            java.lang.String r0 = r4.f48696c
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r4.f48697d
            r5.headers(r12, r11, r0, r1)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
