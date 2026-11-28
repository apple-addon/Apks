package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Ga.e implements com.apple.android.music.common.S0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f5229a0 = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f5230W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment f5231X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public java.lang.String f5232Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.lang.Integer f5233Z;

    public a(boolean r1, com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r2) {
            r0 = this;
            r0.<init>(r2, r1)
            r0.f5230W = r1
            r0.f5231X = r2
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
    public final void j(com.apple.android.music.mediaapi.models.MediaEntity r18, android.view.View r19, int r20, android.os.Bundle r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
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
            goto L51
        L42:
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r1, r7, r6, r7)
            r0.z(r3, r2, r1)
            return
        L4a:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
        L4c:
            r9 = r4
            goto L51
        L4e:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate
            goto L4c
        L51:
            boolean r4 = r0.f5230W
            if (r9 == 0) goto L170
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r10 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ContentListItem
            java.lang.String r11 = r1.catalogId()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r8 = r1.getId()
            java.lang.String r12 = "id"
            r5.put(r12, r8)
            java.lang.String r8 = "searchResultItem"
            java.lang.String r14 = "locationType"
            r5.put(r14, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.String r15 = "locationPosition"
            r5.put(r15, r8)
            java.lang.String r8 = "libraryItem"
            java.lang.String r7 = "kind"
            java.lang.String r6 = "name"
            if (r4 == 0) goto L97
            r5.put(r12, r8)
            r5.put(r6, r8)
            r5.put(r7, r8)
            java.lang.String r6 = "description"
            r5.put(r6, r8)
            r16 = r9
            goto Lb0
        L97:
            r16 = r9
            java.lang.String r9 = r1.getTitle()
            r5.put(r6, r9)
            N8.c$c r6 = N8.c.Companion
            int r9 = r1.getContentType()
            r6.getClass()
            java.lang.String r6 = N8.c.C0128c.a(r9)
            r5.put(r7, r6)
        Lb0:
            r13.add(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r6 = r0.f5232Y
            if (r6 == 0) goto Lbf
            r5.put(r12, r6)
        Lbf:
            java.lang.String r6 = "filter"
            r5.put(r14, r6)
            java.lang.Integer r6 = r0.f5233Z
            if (r6 == 0) goto Ld3
            int r6 = r6.intValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r15, r6)
        Ld3:
            r13.add(r5)
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.String r5 = "playType"
            java.lang.String r6 = "artistName"
            java.lang.String r9 = "lyricSnippet"
            if (r4 == 0) goto Lfc
            r14.put(r7, r8)
            r14.put(r6, r8)
            r14.put(r9, r8)
            N8.c$c r6 = N8.c.Companion
            r6.getClass()
            boolean r6 = N8.c.C0128c.c(r1)
            if (r6 == 0) goto L164
            r14.put(r5, r8)
            goto L164
        Lfc:
            N8.c$c r8 = N8.c.Companion
            int r12 = r1.getContentType()
            r8.getClass()
            java.lang.String r8 = N8.c.C0128c.a(r12)
            r14.put(r7, r8)
            boolean r7 = N8.c.C0128c.c(r1)
            if (r7 == 0) goto L117
            java.lang.String r7 = "trackSelection"
            r14.put(r5, r7)
        L117:
            java.lang.String r5 = N8.c.C0128c.b(r1)
            java.lang.String r7 = ""
            if (r5 != 0) goto L120
            r5 = r7
        L120:
            r14.put(r6, r5)
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r1.getMeta()
            if (r5 == 0) goto L12e
            java.util.List r5 = r5.getSnippets()
            goto L12f
        L12e:
            r5 = 0
        L12f:
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L161
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L13b
            goto L161
        L13b:
            r6 = 0
            java.lang.Object r8 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Snippet r8 = (com.apple.android.music.mediaapi.models.internals.Snippet) r8
            java.lang.String r8 = r8.getText()
            if (r8 == 0) goto L161
            boolean r8 = Gj.A.Q(r8)
            if (r8 == 0) goto L14f
            goto L161
        L14f:
            java.lang.Object r5 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Snippet r5 = (com.apple.android.music.mediaapi.models.internals.Snippet) r5
            java.lang.String r5 = r5.getText()
            if (r5 != 0) goto L15c
            goto L15d
        L15c:
            r7 = r5
        L15d:
            r14.put(r9, r7)
            goto L164
        L161:
            r14.put(r9, r7)
        L164:
            java.lang.String r15 = r1.getId()
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r8 = r0.f5231X
            r12 = 0
            r9 = r16
            com.apple.android.music.metrics.b.I(r8, r9, r10, r11, r12, r13, r14, r15)
        L170:
            boolean r5 = r2 instanceof androidx.appcompat.widget.SearchView
            if (r5 == 0) goto L191
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r0 = "key_show_keyboard_automatically"
            r1 = 1
            r8.putBoolean(r0, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.e(r2, r8)
            O4.w r6 = O4.Q.a(r2)
            r9 = 0
            r10 = 0
            r7 = 2131363430(0x7f0a0666, float:1.8346669E38)
            r11 = 12
            M9.p.p(r6, r7, r8, r9, r10, r11)
            return
        L191:
            boolean r5 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialItem
            if (r5 == 0) goto L199
            r17.x0(r18)
            return
        L199:
            Ga.f$a r5 = new Ga.f$a
            r5.<init>()
            r5.f5245a = r4
            Ga.f r5 = new Ga.f
            r5.<init>(r4)
            r4 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r4)
            r0.y0(r1, r2, r3, r5)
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
