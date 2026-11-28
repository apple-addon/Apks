package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Ga.e implements com.apple.android.music.common.S0 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f5234W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.search.fragments.viewpager.v f5235X;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5236a = null;

        static {
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Ga.b.a.f5236a = r0
                return
        }
    }

    public b(boolean r1, com.apple.android.music.search.fragments.viewpager.v r2) {
            r0 = this;
            r0.<init>(r2, r1)
            r0.f5234W = r1
            r0.f5235X = r2
            return
    }

    public static void z0(Ga.b r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4.getClass()
            r0 = 0
            if (r5 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r5.getLibraryAttributes()
            if (r1 == 0) goto L11
            boolean r1 = r1.getInMyLibrary()
            goto L12
        L11:
            r1 = r0
        L12:
            r2 = 0
            if (r1 == 0) goto L40
            com.apple.android.music.common.activity.BaseActivity r1 = r4.K()
            if (r5 == 0) goto L20
            com.apple.android.music.model.CollectionItemView r3 = r5.toCollectionItemView(r2)
            goto L21
        L20:
            r3 = r2
        L21:
            com.apple.android.music.metrics.b.O(r1, r3)
            com.apple.android.music.common.activity.BaseActivity r4 = r4.K()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            if (r5 == 0) goto L33
            com.apple.android.music.model.CollectionItemView r2 = r5.toCollectionItemView(r2)
        L33:
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"
            kotlin.jvm.internal.l.e(r2, r5)
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            r5 = 28
            com.apple.android.music.download.controller.a.d(r4, r2, r0, r5)
            return
        L40:
            if (r5 == 0) goto L46
            com.apple.android.music.model.CollectionItemView r2 = r5.toCollectionItemView(r2)
        L46:
            r4.w0(r2)
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void A(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            r0 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            r1.toCollectionItemView(r0)
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void a(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void g(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void j(com.apple.android.music.mediaapi.models.MediaEntity r19, android.view.View r20, int r21, android.os.Bundle r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r7 = r21
            java.lang.String r3 = "item"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.g(r2, r3)
            int r3 = r1.getContentType()
            com.apple.android.music.search.fragments.viewpager.v r4 = r0.f5235X
            r5 = 0
            r6 = 14
            r8 = 1
            if (r3 == r6) goto L67
            r6 = 16
            if (r3 == r6) goto L5e
            r6 = 22
            if (r3 == r6) goto L5b
            r6 = 30
            if (r3 == r6) goto L4c
            r6 = 33
            if (r3 == r6) goto L4c
            r6 = 37
            if (r3 == r6) goto L4c
            r6 = 42
            if (r3 == r6) goto L67
            r6 = 45
            if (r3 == r6) goto L4c
            r6 = 26
            if (r3 == r6) goto L4c
            r6 = 27
            if (r3 == r6) goto L4c
            switch(r3) {
                case 1: goto L67;
                case 2: goto L67;
                case 3: goto L4c;
                case 4: goto L4c;
                case 5: goto L4c;
                case 6: goto L4c;
                default: goto L45;
            }
        L45:
            switch(r3) {
                case 8: goto L4c;
                case 9: goto L67;
                case 10: goto L4c;
                case 11: goto L4c;
                case 12: goto L4c;
                default: goto L48;
            }
        L48:
            r1.getContentType()
            goto L65
        L4c:
            if (r4 == 0) goto L57
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r6 = r4.f2844c0
            if (r6 == 0) goto L57
            r6.setShowSearchKeyboardAutomatically(r3)
        L57:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r3 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate
        L59:
            r9 = r3
            goto L6a
        L5b:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r3 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint
            goto L59
        L5e:
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r1, r5, r8, r5)
            r0.z(r7, r2, r3)
        L65:
            r9 = r5
            goto L6a
        L67:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r3 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
            goto L59
        L6a:
            boolean r3 = r0.f5234W
            if (r9 == 0) goto L88
            int[] r6 = Ga.b.a.f5236a
            int r10 = r9.ordinal()
            r6 = r6[r10]
            java.lang.String r10 = "locationPosition"
            java.lang.String r11 = "locationType"
            java.lang.String r12 = "id"
            java.lang.String r13 = "kind"
            java.lang.String r14 = "name"
            if (r6 == r8) goto L126
            r8 = 2
            if (r6 == r8) goto L126
            r8 = 3
            if (r6 == r8) goto L8c
        L88:
            r12 = r3
            r3 = r7
            goto L21d
        L8c:
            boolean r6 = r1 instanceof com.apple.android.music.mediaapi.models.Search2Hint
            if (r6 == 0) goto L98
            r8 = r1
            com.apple.android.music.mediaapi.models.Search2Hint r8 = (com.apple.android.music.mediaapi.models.Search2Hint) r8
            java.lang.String r8 = r8.getDisplayTerm()
            goto L99
        L98:
            r8 = r5
        L99:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r15 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.HintListItem
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r16 = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r17 = r4
            java.lang.String r4 = "hint"
            r3.put(r12, r4)
            r3.put(r11, r15)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3.put(r10, r4)
            if (r6 == 0) goto Lcd
            r4 = r1
            com.apple.android.music.mediaapi.models.Search2Hint r4 = (com.apple.android.music.mediaapi.models.Search2Hint) r4
            java.lang.String r6 = r4.getDisplayTerm()
            r3.put(r14, r6)
            java.lang.String r6 = "modelSource"
            java.lang.String r4 = r4.getSource()
            r3.put(r6, r4)
        Lcd:
            java.lang.String r4 = "search"
            r3.put(r13, r4)
            r5.add(r3)
            r12 = 0
            r14 = 0
            r10 = r15
            java.lang.String r15 = "hint"
            r13 = r5
            r11 = r8
            r8 = r17
            com.apple.android.music.metrics.b.I(r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r8
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            boolean r3 = r4 instanceof com.apple.android.music.search.fragments.viewpager.C4063b
            if (r3 == 0) goto L10e
            com.apple.android.music.search.fragments.viewpager.b r4 = (com.apple.android.music.search.fragments.viewpager.C4063b) r4
            androidx.fragment.app.o r3 = r4.getParentFragment()
            if (r3 == 0) goto Lf8
            androidx.fragment.app.o r3 = r3.getParentFragment()
            goto Lf9
        Lf8:
            r3 = 0
        Lf9:
            boolean r4 = r3 instanceof com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment
            if (r4 == 0) goto L10e
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r3 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r3
            com.apple.android.music.common.views.CustomSearchView r3 = r3.f48950b
            if (r3 == 0) goto L10e
            java.lang.CharSequence r3 = r3.getQuery()
            if (r3 == 0) goto L10e
            java.lang.String r3 = r3.toString()
            goto L10f
        L10e:
            r3 = 0
        L10f:
            java.lang.String r4 = "searchPrefix"
            r8.put(r4, r3)
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r6 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint
            r9 = 0
            r5 = r11
            r4 = r11
            r15 = 0
            com.apple.android.music.metrics.b.J(r3, r4, r5, r6, r7, r8, r9)
            r3 = r7
            r12 = r16
            goto L21d
        L126:
            r16 = r3
            r15 = r5
            r3 = r7
            r5 = r9
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r6 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ContentListItem
            java.lang.String r7 = r1.catalogId()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r15 = r1.getId()
            r8.put(r12, r15)
            r8.put(r11, r6)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            r8.put(r10, r11)
            java.lang.String r10 = "libraryItem"
            if (r16 == 0) goto L15c
            r8.put(r14, r10)
            r8.put(r13, r10)
            java.lang.String r11 = "description"
            r8.put(r11, r10)
            goto L173
        L15c:
            java.lang.String r11 = r1.getTitle()
            r8.put(r14, r11)
            N8.c$c r11 = N8.c.Companion
            int r12 = r1.getContentType()
            r11.getClass()
            java.lang.String r11 = N8.c.C0128c.a(r12)
            r8.put(r13, r11)
        L173:
            r9.add(r8)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r11 = "playType"
            java.lang.String r12 = "artistName"
            java.lang.String r15 = "lyricSnippet"
            if (r16 == 0) goto L19c
            r8.put(r13, r10)
            r8.put(r12, r10)
            r8.put(r15, r10)
            N8.c$c r12 = N8.c.Companion
            r12.getClass()
            boolean r12 = N8.c.C0128c.c(r1)
            if (r12 == 0) goto L212
            r8.put(r11, r10)
            goto L212
        L19c:
            N8.c$c r10 = N8.c.Companion
            int r17 = r1.getContentType()
            r10.getClass()
            java.lang.String r10 = N8.c.C0128c.a(r17)
            if (r10 != 0) goto L1ad
            java.lang.String r10 = "unknown"
        L1ad:
            r8.put(r13, r10)
            boolean r10 = N8.c.C0128c.c(r1)
            if (r10 == 0) goto L1bb
            java.lang.String r10 = "trackSelection"
            r8.put(r11, r10)
        L1bb:
            java.lang.String r10 = N8.c.C0128c.b(r1)
            java.lang.String r11 = ""
            if (r10 != 0) goto L1c4
            r10 = r11
        L1c4:
            r8.put(r12, r10)
            com.apple.android.music.mediaapi.models.internals.Meta r10 = r1.getMeta()
            if (r10 == 0) goto L1d2
            java.util.List r10 = r10.getSnippets()
            goto L1d3
        L1d2:
            r10 = 0
        L1d3:
            r12 = r10
            java.util.Collection r12 = (java.util.Collection) r12
            if (r12 == 0) goto L204
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L1df
            goto L204
        L1df:
            r12 = 0
            java.lang.Object r13 = r10.get(r12)
            com.apple.android.music.mediaapi.models.internals.Snippet r13 = (com.apple.android.music.mediaapi.models.internals.Snippet) r13
            java.lang.String r13 = r13.getText()
            if (r13 == 0) goto L204
            boolean r13 = Gj.A.Q(r13)
            if (r13 == 0) goto L1f3
            goto L204
        L1f3:
            java.lang.Object r10 = r10.get(r12)
            com.apple.android.music.mediaapi.models.internals.Snippet r10 = (com.apple.android.music.mediaapi.models.internals.Snippet) r10
            java.lang.String r10 = r10.getText()
            if (r10 != 0) goto L200
            r10 = r11
        L200:
            r8.put(r15, r10)
            goto L207
        L204:
            r8.put(r15, r11)
        L207:
            java.lang.String r10 = r1.getTitle()
            if (r10 != 0) goto L20e
            goto L20f
        L20e:
            r11 = r10
        L20f:
            r8.put(r14, r11)
        L212:
            java.lang.String r11 = r1.getId()
            r10 = r8
            r8 = 0
            r12 = r16
            com.apple.android.music.metrics.b.I(r4, r5, r6, r7, r8, r9, r10, r11)
        L21d:
            Ga.f$a r4 = new Ga.f$a
            r4.<init>()
            r4.f5245a = r12
            Ga.f r4 = new Ga.f
            r4.<init>(r12)
            r15 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r15)
            r0.y0(r1, r2, r3, r4)
            return
    }

    @Override // com.apple.android.music.common.r
    public final boolean p0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final boolean q(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3, android.os.Bundle r4) {
            r0 = this;
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r4)
            boolean r0 = r0.s(r3, r2, r1)
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final void u(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3) {
            r0 = this;
            return
    }
}
