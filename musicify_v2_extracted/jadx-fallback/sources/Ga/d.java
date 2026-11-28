package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Ga.e implements com.apple.android.music.common.S0 {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f5239X = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.apple.android.music.search2.RecentlySearchedFragment f5240W;

    public d(com.apple.android.music.search2.RecentlySearchedFragment r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r1.f5240W = r2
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
            r3 = r21
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r2, r4)
            int r4 = r1.getContentType()
            r5 = 26
            r6 = 1
            r7 = 0
            if (r4 == r5) goto L4e
            r5 = 27
            if (r4 == r5) goto L4e
            r5 = 30
            if (r4 == r5) goto L4e
            r5 = 33
            if (r4 == r5) goto L4e
            r5 = 37
            if (r4 == r5) goto L4e
            r5 = 42
            if (r4 == r5) goto L4a
            r5 = 45
            if (r4 == r5) goto L4e
            switch(r4) {
                case 1: goto L4a;
                case 2: goto L4a;
                case 3: goto L4e;
                case 4: goto L4e;
                case 5: goto L4e;
                case 6: goto L4e;
                default: goto L37;
            }
        L37:
            switch(r4) {
                case 8: goto L4e;
                case 9: goto L4a;
                case 10: goto L4e;
                case 11: goto L4e;
                case 12: goto L4e;
                default: goto L3a;
            }
        L3a:
            switch(r4) {
                case 14: goto L4a;
                case 15: goto L4e;
                case 16: goto L42;
                default: goto L3d;
            }
        L3d:
            r1.getContentType()
            r9 = r7
            goto L5e
        L42:
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r1, r7, r6, r7)
            r0.z(r3, r2, r1)
            return
        L4a:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
        L4c:
            r9 = r4
            goto L5e
        L4e:
            com.apple.android.music.search2.RecentlySearchedFragment r4 = r0.f5240W
            if (r4 == 0) goto L5b
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r4 = r4.f2844c0
            if (r4 == 0) goto L5b
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setShowSearchKeyboardAutomatically(r5)
        L5b:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate
            goto L4c
        L5e:
            if (r9 == 0) goto L1b6
            java.lang.Boolean r4 = r1.isFromLibrary()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L70
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r4 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ForceTouch
        L6e:
            r10 = r4
            goto L73
        L70:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r4 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ContentListItem
            goto L6e
        L73:
            java.lang.String r11 = r1.catalogId()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r8 = r1.getId()
            java.lang.String r12 = "id"
            r4.put(r12, r8)
            java.lang.String r8 = "ContentListItem"
            java.lang.String r14 = "locationType"
            r4.put(r14, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.String r15 = "locationPosition"
            r4.put(r15, r8)
            java.lang.Boolean r8 = r1.isFromLibrary()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r5)
            java.lang.String r7 = "kind"
            java.lang.String r6 = "libraryItem"
            r16 = r8
            java.lang.String r8 = "name"
            if (r16 == 0) goto Lbd
            r4.put(r12, r6)
            r4.put(r8, r6)
            r4.put(r7, r6)
            r16 = r9
            java.lang.String r9 = "description"
            r4.put(r9, r6)
            goto Ld6
        Lbd:
            r16 = r9
            java.lang.String r9 = r1.getTitle()
            r4.put(r8, r9)
            N8.c$c r9 = N8.c.Companion
            int r17 = r1.getContentType()
            r9.getClass()
            java.lang.String r9 = N8.c.C0128c.a(r17)
            r4.put(r7, r9)
        Ld6:
            r13.add(r4)
            java.lang.Boolean r4 = r1.isFromLibrary()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L103
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r9 = r1.getId()
            r4.put(r12, r9)
            java.lang.String r9 = "button"
            r4.put(r14, r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r4.put(r15, r9)
            java.lang.String r9 = "addToLibrary"
            r4.put(r8, r9)
            r13.add(r4)
        L103:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.Boolean r4 = r1.isFromLibrary()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            java.lang.String r8 = "playType"
            java.lang.String r9 = "artistName"
            java.lang.String r12 = "lyricSnippet"
            if (r4 == 0) goto L131
            r14.put(r7, r6)
            r14.put(r9, r6)
            r14.put(r12, r6)
            N8.c$c r4 = N8.c.Companion
            r4.getClass()
            boolean r4 = N8.c.C0128c.c(r1)
            if (r4 == 0) goto L19d
            r14.put(r8, r6)
            goto L19d
        L131:
            N8.c$c r4 = N8.c.Companion
            int r15 = r1.getContentType()
            r4.getClass()
            java.lang.String r4 = N8.c.C0128c.a(r15)
            if (r4 != 0) goto L142
            java.lang.String r4 = "unknown"
        L142:
            r14.put(r7, r4)
            boolean r4 = N8.c.C0128c.c(r1)
            if (r4 == 0) goto L150
            java.lang.String r4 = "trackSelection"
            r14.put(r8, r4)
        L150:
            java.lang.String r4 = N8.c.C0128c.b(r1)
            java.lang.String r7 = ""
            if (r4 != 0) goto L159
            r4 = r7
        L159:
            r14.put(r9, r4)
            com.apple.android.music.mediaapi.models.internals.Meta r4 = r1.getMeta()
            if (r4 == 0) goto L167
            java.util.List r4 = r4.getSnippets()
            goto L168
        L167:
            r4 = 0
        L168:
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L19a
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L174
            goto L19a
        L174:
            r8 = 0
            java.lang.Object r9 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Snippet r9 = (com.apple.android.music.mediaapi.models.internals.Snippet) r9
            java.lang.String r9 = r9.getText()
            if (r9 == 0) goto L19a
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto L188
            goto L19a
        L188:
            java.lang.Object r4 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Snippet r4 = (com.apple.android.music.mediaapi.models.internals.Snippet) r4
            java.lang.String r4 = r4.getText()
            if (r4 != 0) goto L195
            goto L196
        L195:
            r7 = r4
        L196:
            r14.put(r12, r7)
            goto L19d
        L19a:
            r14.put(r12, r7)
        L19d:
            java.lang.Boolean r4 = r1.isFromLibrary()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L1a9
        L1a7:
            r15 = r6
            goto L1ae
        L1a9:
            java.lang.String r6 = r1.getId()
            goto L1a7
        L1ae:
            com.apple.android.music.search2.RecentlySearchedFragment r8 = r0.f5240W
            r12 = 0
            r9 = r16
            com.apple.android.music.metrics.b.I(r8, r9, r10, r11, r12, r13, r14, r15)
        L1b6:
            boolean r4 = r2 instanceof androidx.appcompat.widget.SearchView
            if (r4 == 0) goto L1d7
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r0 = "key_show_keyboard_automatically"
            r1 = 1
            r7.putBoolean(r0, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.e(r2, r7)
            O4.w r5 = O4.Q.a(r2)
            r8 = 0
            r9 = 0
            r6 = 2131363430(0x7f0a0666, float:1.8346669E38)
            r10 = 12
            M9.p.p(r5, r6, r7, r8, r9, r10)
            return
        L1d7:
            boolean r4 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialItem
            if (r4 == 0) goto L1df
            r18.x0(r19)
            return
        L1df:
            Ga.f$a r4 = new Ga.f$a
            r4.<init>()
            java.lang.Boolean r5 = r1.isFromLibrary()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            r4.f5245a = r5
            Ga.f r4 = new Ga.f
            r4.<init>(r5)
            r5 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r5)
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
