package p100ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.recyclerview.widget.v<p121fa.a, p142ga.h> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.Context f57189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.C f57190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.player.e1 f57191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.viewmodel.PlayerActivityViewModel f57192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.view.LayoutInflater f57193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.apple.android.music.player.E0 f57194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57195k;
    public java.util.ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f57197n;

    public a(android.content.Context r2, androidx.lifecycle.C r3, com.apple.android.music.player.e1 r4, com.apple.android.music.viewmodel.PlayerActivityViewModel r5) {
            r1 = this;
            java.lang.String r0 = "viewController"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "playerActivityViewModel"
            kotlin.jvm.internal.l.g(r5, r0)
            ea.c r0 = p100ea.c.f57199a
            r1.<init>(r0)
            r1.f57189e = r2
            r1.f57190f = r3
            r1.f57191g = r4
            r1.f57192h = r5
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            r1.f57193i = r2
            com.apple.android.music.player.E0 r2 = new com.apple.android.music.player.E0
            r3 = 0
            r2.<init>(r3, r4)
            r1.f57194j = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.l = r2
            return
    }

    public final void A(int r6, int r7, boolean r8) {
            r5 = this;
            r0 = -1
            r1 = 1
            if (r8 != 0) goto La6
            if (r6 != r7) goto L8
            goto L139
        L8:
            if (r6 < 0) goto L139
            java.util.ArrayList r8 = r5.l
            int r8 = r8.size()
            if (r6 < r8) goto L14
            goto L139
        L14:
            if (r7 < 0) goto L139
            java.util.ArrayList r8 = r5.l
            int r8 = r8.size()
            if (r7 < r8) goto L20
            goto L139
        L20:
            if (r6 >= r7) goto L2e
            java.util.ArrayList r8 = r5.l
            int r1 = r7 + 1
            java.util.List r8 = r8.subList(r6, r1)
            java.util.Collections.rotate(r8, r0)
            goto L39
        L2e:
            java.util.ArrayList r8 = r5.l
            int r0 = r6 + 1
            java.util.List r8 = r8.subList(r7, r0)
            java.util.Collections.rotate(r8, r1)
        L39:
            androidx.recyclerview.widget.RecyclerView$g r8 = r5.f33237a
            r8.c(r6, r7)
            java.lang.String r8 = "accessibility"
            android.content.Context r0 = r5.f57189e
            java.lang.Object r8 = r0.getSystemService(r8)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.l.e(r8, r1)
            android.view.accessibility.AccessibilityManager r8 = (android.view.accessibility.AccessibilityManager) r8
            java.util.ArrayList r5 = r5.l
            java.lang.Object r5 = r5.get(r6)
            fa.a r5 = (p121fa.a) r5
            boolean r1 = r8.isEnabled()
            if (r1 == 0) goto L139
            boolean r1 = r5 instanceof p121fa.e
            if (r1 == 0) goto L139
            r8.interrupt()
            android.view.accessibility.AccessibilityEvent r1 = android.view.accessibility.AccessibilityEvent.obtain()
            r2 = 16384(0x4000, float:2.2959E-41)
            r1.setEventType(r2)
            fa.e r5 = (p121fa.e) r5
            z3.w r5 = r5.f58065b
            z3.y r5 = r5.f86992d
            java.lang.CharSequence r5 = r5.f87169a
            if (r6 >= r7) goto L7d
            r6 = 2132017543(0x7f140187, float:1.9673367E38)
            java.lang.String r6 = r0.getString(r6)
            goto L84
        L7d:
            r6 = 2132017767(0x7f140267, float:1.9673822E38)
            java.lang.String r6 = r0.getString(r6)
        L84:
            kotlin.jvm.internal.l.d(r6)
            java.util.List r7 = r1.getText()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r6 = " "
            r0.append(r6)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r7.add(r5)
            r8.sendAccessibilityEvent(r1)
            return
        La6:
            int r8 = r5.z(r6)
            int r6 = r6 - r8
            int r8 = r5.z(r7)
            int r7 = r7 - r8
            com.apple.android.music.player.e1 r5 = r5.f57191g
            J4.x r8 = r5.getMediaBrowser()
            androidx.recyclerview.widget.p r5 = r5.f46402W
            com.apple.android.music.player.b r5 = (com.apple.android.music.player.C3884b) r5
            com.apple.android.music.player.z0 r5 = r5.f46336C
            if (r8 == 0) goto L139
            boolean r5 = r5.f47174H
            if (r5 == 0) goto Lc4
            goto L139
        Lc4:
            z3.M r5 = r8.getCurrentTimeline()
            int r2 = r5.o()
            if (r2 > r1) goto Lcf
            goto L139
        Lcf:
            if (r6 != r0) goto Ld2
            goto L139
        Ld2:
            int r0 = r5.o()
            if (r6 <= r0) goto Ld9
            goto L139
        Ld9:
            int r0 = r8.Z()
            int r0 = r0 + r1
            z3.M$d r2 = new z3.M$d
            r2.<init>()
            int r6 = r6 + r0
            r3 = 0
            z3.M$d r6 = r5.m(r6, r2, r3)
            z3.w r6 = r6.f86534c
            int r0 = r0 + r7
            z3.M$d r2 = r5.m(r0, r2, r3)
            z3.w r2 = r2.f86534c
            if (r7 != 0) goto Lf7
            r1 = 2
            goto Lff
        Lf7:
            if (r7 <= 0) goto L136
            int r7 = r5.o()
            if (r0 >= r7) goto L136
        Lff:
            z3.y r5 = r6.f86992d
            android.os.Bundle r5 = r5.f87167J
            z3.y r6 = r2.f86992d
            android.os.Bundle r6 = r6.f87167J
            if (r5 == 0) goto L139
            if (r6 != 0) goto L10c
            goto L139
        L10c:
            android.os.Bundle r7 = new android.os.Bundle
            r0 = 3
            r7.<init>(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r2 = r5.getLong(r0)
            java.lang.String r5 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"
            r7.putLong(r5, r2)
            java.lang.String r5 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID_TARGET"
            long r2 = r6.getLong(r0)
            r7.putLong(r5, r2)
            java.lang.String r5 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE"
            r7.putInt(r5, r1)
            J4.r4 r5 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"
            r5.<init>(r6, r7)
            r8.q0(r5, r7)
            return
        L136:
            r5.o()
        L139:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r1) {
            r0 = this;
            java.lang.Object r0 = r0.w(r1)
            fa.a r0 = (p121fa.a) r0
            int r0 = r0.f58061a
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r19, int r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            ga.h r1 = (p142ga.h) r1
            r2 = r20
            java.lang.Object r2 = r0.w(r2)
            fa.a r2 = (p121fa.a) r2
            boolean r3 = r1 instanceof p142ga.e
            java.lang.String r4 = "controller"
            com.apple.android.music.player.e1 r5 = r0.f57191g
            if (r3 == 0) goto L21
            ga.e r1 = (p142ga.e) r1
            kotlin.jvm.internal.l.g(r5, r4)
            q8.D6 r0 = r1.f58679u
            r0.o0(r5)
            return
        L21:
            boolean r3 = r1 instanceof p142ga.g
            r6 = 2131364124(0x7f0a091c, float:1.8348076E38)
            java.lang.String r7 = "lifecycleOwner"
            androidx.lifecycle.C r8 = r0.f57190f
            if (r3 == 0) goto L54
            boolean r3 = r2 instanceof p121fa.d
            if (r3 == 0) goto L54
            ga.g r1 = (p142ga.g) r1
            fa.d r2 = (p121fa.d) r2
            java.lang.String r0 = "playerHistoryQueueItem"
            kotlin.jvm.internal.l.g(r2, r0)
            kotlin.jvm.internal.l.g(r5, r4)
            kotlin.jvm.internal.l.g(r8, r7)
            q8.dd r0 = r1.f58685v
            com.apple.android.music.model.CollectionItemView r2 = r2.f58064b
            r0.o0(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f72169Y
            r0.setTag(r6, r1)
            ga.f r3 = new ga.f
            r3.<init>(r5, r2, r1, r8)
            r0.setOnClickListener(r3)
            return
        L54:
            boolean r3 = r1 instanceof p142ga.l
            if (r3 == 0) goto L63
            ga.l r1 = (p142ga.l) r1
            kotlin.jvm.internal.l.g(r5, r4)
            q8.F6 r0 = r1.f58691u
            r0.o0(r5)
            return
        L63:
            boolean r3 = r1 instanceof p142ga.a
            if (r3 == 0) goto L74
            ga.a r1 = (p142ga.a) r1
            java.lang.String r0 = "viewController"
            kotlin.jvm.internal.l.g(r5, r0)
            q8.d1 r0 = r1.f58676u
            r0.o0(r5)
            return
        L74:
            boolean r3 = r1 instanceof p142ga.i
            java.lang.String r9 = "item"
            if (r3 == 0) goto L93
            boolean r3 = r2 instanceof p121fa.f
            if (r3 == 0) goto L93
            ga.i r1 = (p142ga.i) r1
            fa.f r2 = (p121fa.f) r2
            kotlin.jvm.internal.l.g(r2, r9)
            kotlin.jvm.internal.l.g(r8, r7)
            q8.Ca r0 = r1.f58686u
            r0.g0(r8)
            androidx.lifecycle.H<java.lang.String> r1 = r2.f58066b
            r0.o0(r1)
            return
        L93:
            boolean r3 = r1 instanceof p142ga.c
            if (r3 == 0) goto Lb0
            boolean r3 = r2 instanceof p121fa.b
            if (r3 == 0) goto Lb0
            ga.c r1 = (p142ga.c) r1
            fa.b r2 = (p121fa.b) r2
            kotlin.jvm.internal.l.g(r2, r9)
            kotlin.jvm.internal.l.g(r8, r7)
            q8.H6 r0 = r1.f58677u
            r0.g0(r8)
            androidx.lifecycle.H<java.lang.String> r1 = r2.f58062c
            r0.o0(r1)
            return
        Lb0:
            boolean r3 = r1 instanceof p142ga.p
            java.lang.String r11 = "android.media.IS_EXPLICIT"
            r12 = -1
            java.lang.String r13 = "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"
            r14 = 2131099694(0x7f06002e, float:1.7811748E38)
            java.lang.String r15 = "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"
            java.lang.String r6 = "playerQueueItem"
            r10 = 1
            if (r3 == 0) goto L17d
            boolean r3 = r2 instanceof p121fa.e
            if (r3 == 0) goto L17d
            ga.p r1 = (p142ga.p) r1
            fa.e r2 = (p121fa.e) r2
            boolean r0 = r0.f57195k
            kotlin.jvm.internal.l.g(r2, r6)
            kotlin.jvm.internal.l.g(r5, r4)
            kotlin.jvm.internal.l.g(r8, r7)
            z3.w r2 = r2.f58065b
            z3.y r3 = r2.f86992d
            android.net.Uri r4 = r3.f87181n
            if (r4 == 0) goto Le1
            java.lang.String r4 = r4.toString()
            goto Le2
        Le1:
            r4 = 0
        Le2:
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L106
            boolean r6 = r3.containsKey(r15)
            if (r6 != r10) goto L106
            long r6 = r3.getLong(r15)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            long r16 = r6.longValue()
            boolean r7 = p179i7.a.i(r16)
            if (r7 == 0) goto L106
            long r6 = r6.longValue()
            java.lang.String r4 = p179i7.a.f(r6)
        L106:
            android.content.Context r6 = r1.f58700u
            if (r3 == 0) goto L11b
            android.content.res.Resources r7 = r6.getResources()
            int r7 = r7.getColor(r14)
            int r7 = r3.getInt(r13, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L11c
        L11b:
            r7 = 0
        L11c:
            if (r7 != 0) goto L11f
            goto L131
        L11f:
            int r9 = r7.intValue()
            if (r9 != r12) goto L131
            android.content.res.Resources r6 = r6.getResources()
            int r6 = r6.getColor(r14)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
        L131:
            q8.Dd r6 = r1.f58701v
            r6.s0(r2)
            r6.setArtworkUrl(r4)
            kotlin.jvm.internal.l.d(r7)
            int r4 = r7.intValue()
            long r12 = (long) r4
            java.lang.String r4 = com.apple.android.music.utils.F.j(r12)
            r6.setArtworkBGColor(r4)
            r6.p0(r5)
            r6.setEditable(r0)
            if (r3 == 0) goto L158
            r0 = 0
            int r3 = r3.getInt(r11, r0)
            if (r3 != r10) goto L158
            goto L159
        L158:
            r10 = 0
        L159:
            r6.q0(r10)
            androidx.lifecycle.x r0 = E.a.g(r8)
            Xj.c r3 = Nj.Y.f13596a
            ga.o r4 = new ga.o
            r7 = 0
            r4.<init>(r2, r1, r7)
            r8 = 2
            Nj.C1699g.c(r0, r3, r7, r4, r8)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.f69806d0
            r3 = 2131364124(0x7f0a091c, float:1.8348076E38)
            r0.setTag(r3, r1)
            ga.n r1 = new ga.n
            r1.<init>(r5, r2)
            r0.setOnClickListener(r1)
            return
        L17d:
            boolean r3 = r1 instanceof p142ga.k
            if (r3 == 0) goto L22a
            boolean r3 = r2 instanceof p121fa.e
            if (r3 == 0) goto L22a
            ga.k r1 = (p142ga.k) r1
            fa.e r2 = (p121fa.e) r2
            boolean r0 = r0.f57195k
            kotlin.jvm.internal.l.g(r2, r6)
            kotlin.jvm.internal.l.g(r5, r4)
            z3.w r2 = r2.f58065b
            z3.y r3 = r2.f86992d
            android.net.Uri r4 = r3.f87181n
            if (r4 == 0) goto L19e
            java.lang.String r7 = r4.toString()
            goto L19f
        L19e:
            r7 = 0
        L19f:
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L1c3
            boolean r4 = r3.containsKey(r15)
            if (r4 != r10) goto L1c3
            long r8 = r3.getLong(r15)
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            long r8 = r4.longValue()
            boolean r6 = p179i7.a.i(r8)
            if (r6 == 0) goto L1c3
            long r6 = r4.longValue()
            java.lang.String r7 = p179i7.a.f(r6)
        L1c3:
            android.content.Context r4 = r1.f58689u
            if (r3 == 0) goto L1d8
            android.content.res.Resources r6 = r4.getResources()
            int r6 = r6.getColor(r14)
            int r6 = r3.getInt(r13, r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L1d9
        L1d8:
            r6 = 0
        L1d9:
            if (r6 != 0) goto L1dc
            goto L1ee
        L1dc:
            int r8 = r6.intValue()
            if (r8 != r12) goto L1ee
            android.content.res.Resources r4 = r4.getResources()
            int r4 = r4.getColor(r14)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
        L1ee:
            q8.Bd r4 = r1.f58690v
            r4.q0(r2)
            r4.setArtworkUrl(r7)
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            long r6 = (long) r6
            java.lang.String r6 = com.apple.android.music.utils.F.j(r6)
            r4.setArtworkBGColor(r6)
            r4.o0(r5)
            r4.setEditable(r0)
            r0 = 0
            if (r3 == 0) goto L215
            int r3 = r3.getInt(r11, r0)
            if (r3 != r10) goto L215
            goto L216
        L215:
            r10 = r0
        L216:
            r4.p0(r10)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.f69667b0
            r3 = 2131364124(0x7f0a091c, float:1.8348076E38)
            r0.setTag(r3, r1)
            ga.j r1 = new ga.j
            r1.<init>(r5, r2)
            r0.setOnClickListener(r1)
            return
        L22a:
            r0 = 0
            boolean r3 = r1 instanceof p142ga.d
            if (r3 == 0) goto L26a
            ga.d r1 = (p142ga.d) r1
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.player.Y0 r2 = r5.f46401V
            if (r2 == 0) goto L23e
            int r3 = r2.f46293H
            if (r3 == 0) goto L23e
            r3 = r10
            goto L23f
        L23e:
            r3 = r0
        L23f:
            if (r2 == 0) goto L247
            boolean r4 = r2.f46304a
            if (r4 == 0) goto L247
            r4 = r10
            goto L248
        L247:
            r4 = r0
        L248:
            if (r2 == 0) goto L250
            boolean r5 = r2.f46296Q
            if (r5 != 0) goto L250
            r5 = r10
            goto L251
        L250:
            r5 = r0
        L251:
            if (r2 == 0) goto L259
            int r2 = r2.f46294L
            if (r2 == r10) goto L259
            r2 = r10
            goto L25a
        L259:
            r2 = r0
        L25a:
            if (r4 != 0) goto L264
            if (r3 != 0) goto L264
            if (r2 != 0) goto L264
            if (r5 == 0) goto L263
            goto L264
        L263:
            r10 = r0
        L264:
            q8.B3 r0 = r1.f58678u
            r0.o0(r10)
            return
        L26a:
            boolean r0 = r1 instanceof p142ga.m
            if (r0 == 0) goto L286
            boolean r0 = r2 instanceof p121fa.g
            if (r0 == 0) goto L286
            ga.m r1 = (p142ga.m) r1
            fa.g r2 = (p121fa.g) r2
            kotlin.jvm.internal.l.g(r2, r9)
            kotlin.jvm.internal.l.g(r8, r7)
            q8.Sb r0 = r1.f58692u
            r0.g0(r8)
            androidx.lifecycle.H<java.lang.String> r1 = r2.f58067b
            r0.o0(r1)
        L286:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r6, int r7) {
            r5 = this;
            android.content.Context r0 = r5.f57189e
            com.apple.android.music.player.E0 r1 = r5.f57194j
            java.lang.String r2 = "inflate(...)"
            r3 = 0
            android.view.LayoutInflater r4 = r5.f57193i
            switch(r7) {
                case 0: goto Lce;
                case 1: goto Lbc;
                case 2: goto Lc;
                case 3: goto Laa;
                case 4: goto L7e;
                case 5: goto L6c;
                case 6: goto L5a;
                case 7: goto L7e;
                case 8: goto L48;
                case 9: goto L7e;
                case 10: goto Lc;
                case 11: goto L36;
                case 12: goto L24;
                case 13: goto L12;
                default: goto Lc;
            }
        Lc:
            java.lang.Exception r5 = new java.lang.Exception
            r5.<init>()
            throw r5
        L12:
            r5 = 2131559726(0x7f0d052e, float:1.8744804E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.Sb r5 = (p338q8.Sb) r5
            ga.m r6 = new ga.m
            r6.<init>(r5)
            return r6
        L24:
            r5 = 2131559572(0x7f0d0494, float:1.8744492E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.Ca r5 = (p338q8.Ca) r5
            ga.i r6 = new ga.i
            r6.<init>(r5)
            return r6
        L36:
            r5 = 2131558933(0x7f0d0215, float:1.8743196E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.B3 r5 = (p338q8.B3) r5
            ga.d r6 = new ga.d
            r6.<init>(r5)
            return r6
        L48:
            r5 = 2131559347(0x7f0d03b3, float:1.8744035E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.B6 r5 = (p338q8.B6) r5
            ga.b r6 = new ga.b
            r6.<init>(r5)
            return r6
        L5a:
            r5 = 2131559350(0x7f0d03b6, float:1.8744042E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.H6 r5 = (p338q8.H6) r5
            ga.c r6 = new ga.c
            r6.<init>(r5)
            return r6
        L6c:
            r5 = 2131558743(0x7f0d0157, float:1.874281E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.d1 r5 = (p338q8.AbstractC5851d1) r5
            ga.a r6 = new ga.a
            r6.<init>(r5)
            return r6
        L7e:
            com.apple.android.music.viewmodel.PlayerActivityViewModel r5 = r5.f57192h
            boolean r5 = r5.getSharePlayConnected()
            if (r5 == 0) goto L98
            r5 = 2131560263(0x7f0d0747, float:1.8745893E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.Dd r5 = (p338q8.Dd) r5
            ga.p r6 = new ga.p
            r6.<init>(r0, r5)
            return r6
        L98:
            r5 = 2131560262(0x7f0d0746, float:1.8745891E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.Bd r5 = (p338q8.Bd) r5
            ga.k r6 = new ga.k
            r6.<init>(r0, r5, r7)
            return r6
        Laa:
            r5 = 2131559349(0x7f0d03b5, float:1.874404E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.F6 r5 = (p338q8.F6) r5
            ga.l r6 = new ga.l
            r6.<init>(r5)
            return r6
        Lbc:
            r5 = 2131560252(0x7f0d073c, float:1.8745871E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r5, r6, r3, r1)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.dd r5 = (p338q8.AbstractC5863dd) r5
            ga.g r6 = new ga.g
            r6.<init>(r0, r5)
            return r6
        Lce:
            q8.W2 r5 = androidx.databinding.g.f30585b
            r7 = 2131559348(0x7f0d03b4, float:1.8744038E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r7, r6, r3, r5)
            kotlin.jvm.internal.l.f(r5, r2)
            q8.D6 r5 = (p338q8.D6) r5
            ga.e r6 = new ga.e
            r6.<init>(r5)
            return r6
    }

    @Override // androidx.recyclerview.widget.v
    public final void x(java.util.List<p121fa.a> r6) {
            r5 = this;
            if (r6 != 0) goto L4
            bi.x r6 = p042bi.x.f36258a
        L4:
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.ArrayList r6 = p042bi.v.O0(r6)
            r5.l = r6
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
            r1 = r0
        L12:
            boolean r2 = r6.hasNext()
            r3 = 0
            if (r2 == 0) goto L30
            java.lang.Object r2 = r6.next()
            int r4 = r1 + 1
            if (r1 < 0) goto L2c
            fa.a r2 = (p121fa.a) r2
            boolean r2 = r2 instanceof p121fa.e
            if (r2 == 0) goto L2a
            r5.f57196m = r1
            goto L30
        L2a:
            r1 = r4
            goto L12
        L2c:
            p042bi.o.z()
            throw r3
        L30:
            java.util.ArrayList r6 = r5.l
            java.util.Iterator r6 = r6.iterator()
        L36:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L57
            java.lang.Object r1 = r6.next()
            int r2 = r0 + 1
            if (r0 < 0) goto L53
            fa.a r1 = (p121fa.a) r1
            boolean r4 = r1 instanceof p121fa.c
            if (r4 == 0) goto L51
            int r1 = r1.f58061a
            if (r1 == 0) goto L51
            r5.f57197n = r0
            goto L57
        L51:
            r0 = r2
            goto L36
        L53:
            p042bi.o.z()
            throw r3
        L57:
            java.util.ArrayList r6 = r5.l
            super.x(r6)
            return
    }

    public final java.lang.Integer y(int r3) {
            r2 = this;
            if (r3 < 0) goto L2c
            java.lang.Object r0 = r2.w(r3)
            boolean r0 = r0 instanceof p121fa.d
            if (r0 == 0) goto Lb
            goto L2c
        Lb:
            java.lang.Object r2 = r2.w(r3)
            fa.a r2 = (p121fa.a) r2
            boolean r0 = r2 instanceof p121fa.c
            if (r0 == 0) goto L1e
            fa.c r2 = (p121fa.c) r2
            int r2 = r2.f58063b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "position ("
            java.lang.String r1 = ") is not a header"
            java.lang.String r3 = J3.C1358q.d(r3, r0, r1)
            r2.<init>(r3)
            throw r2
        L2c:
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    public final int z(int r6) {
            r5 = this;
            java.util.ArrayList r5 = r5.l
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
            r1 = r0
            r2 = r1
        L9:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r5.next()
            int r4 = r1 + 1
            if (r1 < 0) goto L24
            fa.a r3 = (p121fa.a) r3
            boolean r3 = r3 instanceof p121fa.e
            if (r3 != 0) goto L1f
            int r2 = r2 + 1
        L1f:
            if (r1 != r6) goto L22
            return r2
        L22:
            r1 = r4
            goto L9
        L24:
            p042bi.o.z()
            r5 = 0
            throw r5
        L29:
            return r0
    }
}
