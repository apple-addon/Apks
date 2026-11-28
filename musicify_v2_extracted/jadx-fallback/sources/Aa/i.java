package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f395c;

    public /* synthetic */ i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f393a = r2
            r0.f394b = r1
            r0.f395c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r10.f395c
            java.lang.Object r3 = r10.f394b
            int r10 = r10.f393a
            switch(r10) {
                case 0: goto L1e0;
                case 1: goto L16b;
                case 2: goto L101;
                case 3: goto Le4;
                case 4: goto L1c;
                default: goto Lb;
            }
        Lb:
            X0.e r11 = (X0.e) r11
            java.lang.String r10 = "$this$drawScaledContent"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.library3.O r3 = (com.apple.android.music.library3.O) r3
            Y0.e r2 = (Y0.e) r2
            r3.invoke(r11, r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1c:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            int r11 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r3 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r3
            r3.getClass()
            r11 = 3
            r4 = 2
            r5 = 1
            r6 = 4
            if (r10 == r5) goto L3d
            r7 = 2131231999(0x7f0804ff, float:1.8080095E38)
            if (r10 == r4) goto L40
            if (r10 == r11) goto L40
            if (r10 == r6) goto L39
            goto L40
        L39:
            r7 = 2131231998(0x7f0804fe, float:1.8080093E38)
            goto L40
        L3d:
            r7 = 2131231997(0x7f0804fd, float:1.808009E38)
        L40:
            if (r10 == r5) goto L54
            r8 = 2132019177(0x7f1407e9, float:1.9676682E38)
            if (r10 == r4) goto L57
            if (r10 == r11) goto L50
            if (r10 == r6) goto L4c
            goto L57
        L4c:
            r8 = 2132019242(0x7f14082a, float:1.9676813E38)
            goto L57
        L50:
            r8 = 2132019176(0x7f1407e8, float:1.967668E38)
            goto L57
        L54:
            r8 = 2132018270(0x7f14045e, float:1.9674842E38)
        L57:
            if (r10 == r5) goto L6b
            r5 = 2132019247(0x7f14082f, float:1.9676824E38)
            if (r10 == r4) goto L6e
            if (r10 == r11) goto L67
            if (r10 == r6) goto L63
            goto L6e
        L63:
            r5 = 2132019241(0x7f140829, float:1.9676811E38)
            goto L6e
        L67:
            r5 = 2132019245(0x7f14082d, float:1.967682E38)
            goto L6e
        L6b:
            r5 = 2132019240(0x7f140828, float:1.967681E38)
        L6e:
            java.lang.String r11 = r3.getString(r5)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.l.f(r11, r4)
            if (r10 != r6) goto L7d
            r5 = 2132019512(0x7f140938, float:1.967736E38)
            goto L80
        L7d:
            r5 = 2132018637(0x7f1405cd, float:1.9675586E38)
        L80:
            java.lang.String r5 = r3.getString(r5)
            kotlin.jvm.internal.l.f(r5, r4)
            com.apple.android.music.collection2.fragment.h r4 = new com.apple.android.music.collection2.fragment.h
            android.content.Context r2 = (android.content.Context) r2
            r4.<init>(r3, r10, r2)
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r2)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r9 = 2131558911(0x7f0d01ff, float:1.8743151E38)
            androidx.databinding.ViewDataBinding r10 = androidx.databinding.g.d(r10, r9, r1, r0, r6)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            q8.X2 r10 = (p338q8.X2) r10
            r10.o0(r7)
            r10.r0(r8)
            r10.q0(r11)
            r10.p0(r1)
            android.view.ContextThemeWrapper r11 = new android.view.ContextThemeWrapper
            r0 = 2132082731(0x7f15002b, float:1.9805584E38)
            r11.<init>(r2, r0)
            android.app.AlertDialog r0 = r3.f39678g
            if (r0 == 0) goto Lbd
            r0.dismiss()
        Lbd:
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r11)
            android.view.View r10 = r10.f30564d
            android.app.AlertDialog$Builder r10 = r0.setView(r10)
            r11 = 2132017390(0x7f1400ee, float:1.9673057E38)
            android.app.AlertDialog$Builder r10 = r10.setPositiveButton(r11, r1)
            com.apple.android.music.collection2.fragment.m r11 = new com.apple.android.music.collection2.fragment.m
            r11.<init>(r4)
            android.app.AlertDialog$Builder r10 = r10.setNegativeButton(r5, r11)
            android.app.AlertDialog r10 = r10.create()
            r10.show()
            r3.f39678g = r10
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Le4:
            java.util.List r11 = (java.util.List) r11
            int r10 = com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment.f38698c
            java.util.Objects.toString(r11)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r10 = r2.r1()
            com.apple.android.music.model.Playlist r10 = r10.getPlaylistCollectionItemView()
            java.lang.String r10 = r10.getTitle()
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r3
            r3.setData(r10, r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L101:
            X0.g r11 = (X0.g) r11
            java.lang.String r10 = "$this$colorBlob"
            kotlin.jvm.internal.l.g(r11, r10)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r10 = r3.getSecond()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r0 = -1097229926(0xffffffffbe99999a, float:-0.3)
            float r10 = r10 * r0
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            Ta.f r2 = (Ta.C2381f) r2
            Ta.b r1 = r2.f21290c
            kotlin.Pair r1 = r1.b()
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = -r1
            float r0 = r0 * r1
            float r0 = r0 + r10
            r10 = 0
            r11.a(r10, r0)
            Ta.b r10 = r2.f21289b
            kotlin.Pair r0 = r10.b()
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1065772646(0x3f866666, float:1.05)
            float r0 = r0 * r1
            kotlin.Pair r10 = r10.b()
            java.lang.Object r10 = r10.getSecond()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r1 = 1050253722(0x3e99999a, float:0.3)
            float r10 = r10 * r1
            long r1 = r11.t()
            r11.b(r0, r10, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L16b:
            U0.c r11 = (U0.c) r11
            Sb.S0 r3 = (Sb.S0) r3
            r3.getClass()
            java.lang.String r2 = (java.lang.String) r2
            U.L r10 = r3.f19774a
            U.w r11 = r10.j()
            java.util.List r11 = r11.h()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L184:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L19c
            java.lang.Object r4 = r11.next()
            r5 = r4
            U.l r5 = (U.InterfaceC2412l) r5
            java.lang.Object r5 = r5.getKey()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r2)
            if (r5 == 0) goto L184
            goto L19d
        L19c:
            r4 = r1
        L19d:
            U.l r4 = (U.InterfaceC2412l) r4
            if (r4 == 0) goto L1a9
            int r11 = r4.getIndex()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
        L1a9:
            z0.C0 r11 = r3.f19779f
            r11.setValue(r1)
            U.w r11 = r10.j()
            java.util.List r11 = r11.h()
            java.lang.Integer r1 = r3.a()
            if (r1 == 0) goto L1c5
            int r0 = r1.intValue()
            int r10 = r10.h()
            int r0 = r0 - r10
        L1c5:
            java.lang.Object r10 = r11.get(r0)
            U.l r10 = (U.InterfaceC2412l) r10
            int r10 = r10.a()
            z0.A0 r11 = r3.f19782i
            r11.f(r10)
            oi.l<java.lang.Integer, kotlin.Unit> r10 = r3.f19777d
            java.lang.Integer r11 = r3.a()
            r10.invoke(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1e0:
            U.E r11 = (U.E) r11
            java.lang.String r10 = "$this$StackedListScreen"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.room2.b$c r2 = (com.apple.android.music.room2.b.c) r2
            java.lang.String r10 = r2.f48694a
            r0 = r3
            com.apple.android.music.room2.PathRoomFragment r0 = (com.apple.android.music.room2.PathRoomFragment) r0
            if (r10 != 0) goto L1fe
            android.os.Bundle r10 = r0.getArguments()
            if (r10 == 0) goto L1fc
            java.lang.String r1 = "intent_key_action_bar_title"
            java.lang.String r1 = r10.getString(r1)
        L1fc:
            r2 = r1
            goto L1ff
        L1fe:
            r2 = r10
        L1ff:
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r11
            com.apple.android.music.room2.PathRoomFragment.headers$default(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
