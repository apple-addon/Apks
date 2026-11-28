package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3457e0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41426c;

    public /* synthetic */ C3457e0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f41424a = r2
            r0.f41425b = r1
            r0.f41426c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f41424a
            switch(r0) {
                case 0: goto L72;
                case 1: goto L5f;
                case 2: goto L50;
                case 3: goto L29;
                default: goto L5;
            }
        L5:
            Gj.j r4 = (Gj.j) r4
            java.lang.Object r0 = r3.f41425b
            kotlin.jvm.internal.D r0 = (kotlin.jvm.internal.D) r0
            int r1 = r0.f62967a
            r2 = -1
            if (r1 != r2) goto L18
            ui.f r1 = r4.a()
            int r1 = r1.f76976a
            r0.f62967a = r1
        L18:
            ui.f r4 = r4.a()
            int r4 = r4.f76977b
            int r4 = r4 + 1
            java.lang.Object r3 = r3.f41426c
            kotlin.jvm.internal.D r3 = (kotlin.jvm.internal.D) r3
            r3.f62967a = r4
            java.lang.String r3 = ""
            return r3
        L29:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r0 = r3.f41425b
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r0 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r0
            java.lang.String r1 = r0.f49126b
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 == 0) goto L4d
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r0.f49131g
            if (r4 == 0) goto L4d
            androidx.fragment.app.t r0 = r0.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r3 = r3.f41426c
            java.lang.String r3 = (java.lang.String) r3
            r4.onOfferClicked(r0, r3)
        L4d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L50:
            java.lang.Object r0 = r3.f41426c
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.f41425b
            com.apple.android.music.radio2.RadioViewModel r3 = (com.apple.android.music.radio2.RadioViewModel) r3
            kotlin.Unit r3 = com.apple.android.music.radio2.RadioViewModel.i(r3, r0, r4)
            return r3
        L5f:
            o5.a r4 = (p295o5.a) r4
            java.lang.Object r0 = r3.f41425b
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl) r0
            java.lang.Object r3 = r3.f41426c
            com.apple.android.music.data.emoji.db.entities.Emoji r3 = (com.apple.android.music.data.emoji.db.entities.Emoji) r3
            long r3 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.i(r0, r3, r4)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L72:
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.l.d(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L87
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L87
            goto L9e
        L87:
            java.util.Iterator r4 = r4.iterator()
        L8b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r4.next()
            com.apple.android.music.common.y r0 = (com.apple.android.music.common.C3569y) r0
            com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.NEW
            com.apple.android.music.common.z r0 = r0.f42696a
            if (r1 != r0) goto L8b
            goto Lda
        L9e:
            java.lang.Object r4 = r3.f41425b
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = (com.google.android.material.bottomnavigation.BottomNavigationView) r4
            r0 = 2131361889(0x7f0a0061, float:1.8343543E38)
            if (r4 == 0) goto Lb2
            android.view.Menu r1 = r4.getMenu()
            if (r1 == 0) goto Lb2
            android.view.MenuItem r1 = r1.findItem(r0)
            goto Lb3
        Lb2:
            r1 = 0
        Lb3:
            java.util.Objects.toString(r1)
            if (r1 == 0) goto Lda
            if (r4 == 0) goto Lc3
            android.view.Menu r4 = r4.getMenu()
            if (r4 == 0) goto Lc3
            r4.removeItem(r0)
        Lc3:
            java.lang.Object r3 = r3.f41426c
            com.apple.android.music.common.MainContentActivity r3 = (com.apple.android.music.common.MainContentActivity) r3
            M9.h r3 = r3.f40552r1
            java.lang.String r3 = r3.f12339a
            java.util.HashMap<java.lang.Integer, java.lang.String> r4 = M9.h.f12338e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            java.util.Objects.equals(r3, r4)
        Lda:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
