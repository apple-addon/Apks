package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f5241T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.util.BitSet f5242U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final com.apple.android.music.common.BaseActivityFragment f5243V;

    public e(com.apple.android.music.common.BaseActivityFragment r3, boolean r4) {
            r2 = this;
            android.content.Context r0 = r3.getContext()
            r1 = 0
            r2.<init>(r0, r1)
            java.util.BitSet r0 = new java.util.BitSet
            r1 = 2
            r0.<init>(r1)
            r2.f5242U = r0
            r2.f5241T = r4
            r2.f5243V = r3
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(android.widget.CompoundButton r3, boolean r4, com.apple.android.music.model.CollectionItemView r5, int r6) {
            r2 = this;
            J9.a r3 = r2.f41695b
            if (r3 == 0) goto L68
            java.util.BitSet r3 = r2.f5242U
            r0 = 35
            r1 = 0
            if (r4 == 0) goto L2d
            boolean r4 = r3.get(r6)
            if (r4 != 0) goto L68
            r3.set(r6)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r5 == 0) goto L68
            int r3 = r5.getContentType()
            if (r3 != r0) goto L1f
            goto L68
        L1f:
            r5.getTitle()
            J9.a r2 = r2.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r5)
            r4 = -1
            r2.E(r3, r1, r4)
            return
        L2d:
            boolean r4 = r3.get(r6)
            if (r4 == 0) goto L4e
            r3.clear(r6)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r5 == 0) goto L68
            int r3 = r5.getContentType()
            if (r3 != r0) goto L41
            goto L68
        L41:
            r5.getTitle()
            J9.a r2 = r2.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r5)
            r2.n(r3, r1)
            return
        L4e:
            r3.clear(r6)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            if (r5 == 0) goto L68
            int r3 = r5.getContentType()
            if (r3 != r0) goto L5c
            goto L68
        L5c:
            r5.getTitle()
            J9.a r2 = r2.f41695b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r5)
            r2.n(r3, r1)
        L68:
            return
    }

    @Override // com.apple.android.music.common.r
    public final void i0(Z6.f r1) {
            r0 = this;
            r0.f41694a = r1
            return
    }

    @Override // com.apple.android.music.common.r
    public final boolean l0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int r2) {
            r1 = this;
            J9.a r0 = r1.f41695b
            if (r0 == 0) goto Lb
            Z6.f r0 = r1.f41694a
            if (r0 == 0) goto Lb
            r0.getItemAtIndex(r2)
        Lb:
            java.util.BitSet r1 = r1.f5242U
            boolean r1 = r1.get(r2)
            return r1
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(com.apple.android.music.common.activity.BaseActivity r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            boolean r0 = r0.f5241T
            return r0
    }

    @Override // com.apple.android.music.common.r
    public final boolean n0(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L27
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L13
            goto L27
        L13:
            int r0 = r3.getContentType()
            r1 = 6
            if (r0 != r1) goto L22
            boolean r0 = r3.isInLibrary()
            if (r0 == 0) goto L22
            r2 = 1
            return r2
        L22:
            boolean r2 = super.n0(r3)
            return r2
        L27:
            r2 = 0
            return r2
    }

    public final void w0(com.apple.android.music.model.CollectionItemView r10) {
            r9 = this;
            if (r10 != 0) goto L3
            return
        L3:
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r1 = r9.K()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 != 0) goto L23
            gc.d r10 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r9 = r9.K()
            r10.getClass()
            p144gc.d.i(r9)
            return
        L23:
            com.apple.android.music.common.activity.BaseActivity r0 = r9.K()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r1 = "addTo"
            java.lang.String r2 = "Library"
            java.util.HashMap r6 = J3.B.b(r1, r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            java.lang.String r3 = r10.getId()
            r7 = 0
            java.lang.String r8 = "swipeMenu"
            r4 = 0
            r5 = 0
            com.apple.android.music.metrics.b.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.model.BaseContentItem r10 = (com.apple.android.music.model.BaseContentItem) r10
            com.apple.android.music.common.activity.BaseActivity r9 = r9.K()
            F9.o.a(r10, r9)
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(android.view.View r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            return
    }

    public final void x0(com.apple.android.music.mediaapi.models.MediaEntity r9) {
            r8 = this;
            java.lang.String r0 = r9.getUrl()
            if (r0 == 0) goto L62
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            goto L62
        Ld:
            com.apple.android.music.common.activity.BaseActivity r4 = r8.K()
            if (r4 != 0) goto L14
            goto L62
        L14:
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r9.getAttributes()
            if (r8 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r9.getAttributes()
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r8 = r8.getEditorialNotes()
            if (r8 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r9.getAttributes()
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r8 = r8.getEditorialNotes()
            java.lang.String r8 = r8.getName()
            if (r8 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r9.getAttributes()
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r8 = r8.getEditorialNotes()
            java.lang.String r8 = r8.getName()
            goto L41
        L3f:
            java.lang.String r8 = ""
        L41:
            java.lang.String r9 = "titleOfPage"
            android.os.Bundle r6 = F9.g.d(r9, r8)
            android.net.Uri r3 = android.net.Uri.parse(r0)
            com.apple.android.music.navigation.deeplink.e r8 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            java.lang.String r8 = "uri"
            kotlin.jvm.internal.l.g(r3, r8)
            androidx.lifecycle.x r8 = E.a.g(r4)
            com.apple.android.music.navigation.deeplink.g r2 = new com.apple.android.music.navigation.deeplink.g
            r7 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = 3
            r0 = 0
            Nj.C1699g.c(r8, r0, r0, r2, r9)
        L62:
            return
    }

    public final void y0(com.apple.android.music.model.CollectionItemView r17, android.view.View r18, int r19, Ga.f r20) {
            r16 = this;
            r0 = r16
            r3 = r17
            r5 = r18
            r1 = r19
            int r2 = r3.getContentType()
            r4 = 8
            r6 = 27
            r7 = 42
            r8 = 33
            r9 = 30
            r10 = 14
            r11 = 12
            r12 = 11
            if (r2 == r4) goto L47
            r4 = 9
            if (r2 == r4) goto L44
            if (r2 == r12) goto L47
            if (r2 == r11) goto L47
            if (r2 == r10) goto L44
            if (r2 == r9) goto L47
            if (r2 == r8) goto L47
            r4 = 37
            if (r2 == r4) goto L47
            if (r2 == r7) goto L44
            r4 = 45
            if (r2 == r4) goto L47
            r4 = 26
            if (r2 == r4) goto L47
            if (r2 == r6) goto L47
            switch(r2) {
                case 1: goto L44;
                case 2: goto L44;
                case 3: goto L47;
                case 4: goto L47;
                case 5: goto L47;
                case 6: goto L47;
                default: goto L3f;
            }
        L3f:
            r3.getContentType()
            r2 = 0
            goto L49
        L44:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
            goto L49
        L47:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.select
        L49:
            int r4 = r3.getContentType()
            com.apple.android.music.common.BaseActivityFragment r14 = r0.f5243V
            r15 = 1
            r13 = 0
            if (r4 == r15) goto L15d
            r15 = 2
            if (r4 == r15) goto L15d
            r15 = 6
            if (r4 == r15) goto L10b
            boolean r15 = r0.f5241T
            if (r4 == r6) goto Lf6
            if (r4 == r9) goto Lf6
            if (r4 == r8) goto Le1
            if (r4 == r12) goto Ld0
            if (r4 == r11) goto Ld0
            if (r4 == r10) goto L15d
            r6 = 15
            if (r4 == r6) goto Lac
            r2 = 18
            if (r4 == r2) goto L16a
            r2 = 19
            if (r4 == r2) goto L16a
            r2 = 22
            if (r4 == r2) goto L99
            r2 = 23
            if (r4 == r2) goto L87
            r2 = 41
            if (r4 == r2) goto L16a
            if (r4 == r7) goto L15d
            r2 = 0
            r0.a0(r3, r5, r1, r2)
            goto L16a
        L87:
            ja.i0 r2 = p202ja.C5120i0.f60834a
            ja.E0 r2 = p202ja.C5120i0.h()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5120i0.f60839f
            r2.h(r6, r4)
            r0.n(r1, r5, r3)
            goto L16a
        L99:
            boolean r0 = r5 instanceof android.widget.LinearLayout
            if (r0 == 0) goto La0
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.recent
            goto Lac
        La0:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint
            boolean r0 = r14 instanceof com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment
            if (r0 == 0) goto Lac
            r0 = r14
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r0
            r0.getClass()
        Lac:
            int r0 = r3.getContentType()
            if (r0 != r6) goto Lb4
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.trending
        Lb4:
            boolean r0 = r3 instanceof com.apple.android.music.model.SearchHint
            if (r0 == 0) goto Lc7
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.e(r5, r0)
            r1 = 2131364167(0x7f0a0947, float:1.8348163E38)
            M9.p.o(r5, r1, r0)
            return
        Lc7:
            if (r2 == 0) goto L16a
            com.apple.android.music.search.d r0 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            r0.getClass()
            goto L16a
        Ld0:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r4 = 0
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            M9.s$a r0 = r0.G(r1, r2, r3, r4, r5)
            com.apple.android.music.common.r.V(r5, r0)
            goto L16a
        Le1:
            if (r15 == 0) goto Lf0
            boolean r2 = r3 instanceof com.apple.android.music.model.BaseShow
            if (r2 == 0) goto Lf0
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r0.g0(r3, r1, r13, r5)
            goto L16a
        Lf0:
            r2 = 0
            r0.a0(r3, r5, r1, r2)
            goto L16a
        Lf6:
            J9.a r2 = r0.f41695b
            if (r2 != 0) goto L16a
            if (r15 == 0) goto L106
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.util.Pair[] r1 = new android.util.Pair[r13]
            com.apple.android.music.player.L0.u(r3, r0, r1)
            goto L16a
        L106:
            r2 = 0
            r0.a0(r3, r5, r1, r2)
            goto L16a
        L10b:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r2 = r3
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            boolean r2 = r2.isStrictLibraryInstance()
            if (r2 == 0) goto L13f
            r2 = r20
            boolean r2 = r2.f5244a
            if (r2 == 0) goto L13f
            r4 = 0
            r2 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            M9.s$a r0 = r0.G(r1, r2, r3, r4, r5)
            java.lang.String r1 = r17.getTitle()
            android.os.Bundle r2 = r0.f12367a
            java.lang.String r3 = "intent_key_library_detail_title"
            r2.putString(r3, r1)
            java.lang.String r1 = "intent_key_show_albums"
            r3 = 1
            r2.putBoolean(r1, r3)
            java.lang.String r1 = "intent_key_show_albums_for_type"
            r2.putInt(r1, r15)
            r5 = r18
            goto L159
        L13f:
            J9.a r2 = r0.f41695b
            if (r2 == 0) goto L14d
            boolean r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.d(r18)
            if (r2 == 0) goto L14d
            r2 = 2131362831(0x7f0a040f, float:1.8345454E38)
            goto L150
        L14d:
            r2 = 2131362056(0x7f0a0108, float:1.8343882E38)
        L150:
            r4 = 0
            r3 = r17
            r5 = r18
            M9.s$a r0 = r0.G(r1, r2, r3, r4, r5)
        L159:
            com.apple.android.music.common.r.V(r5, r0)
            goto L16a
        L15d:
            J9.a r1 = r0.f41695b
            if (r1 != 0) goto L16a
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.util.Pair[] r1 = new android.util.Pair[r13]
            com.apple.android.music.player.L0.u(r3, r0, r1)
        L16a:
            r14.dismissKeyboard()
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r3, android.view.View r4, com.apple.android.music.model.CollectionItemView r5) {
            r2 = this;
            Ga.f$a r0 = new Ga.f$a
            r0.<init>()
            Ga.f r1 = new Ga.f
            boolean r0 = r0.f5245a
            r1.<init>(r0)
            r2.y0(r5, r4, r3, r1)
            return
    }
}
