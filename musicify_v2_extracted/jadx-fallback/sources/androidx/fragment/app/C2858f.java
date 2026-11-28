package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2858f implements r2.d.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f31070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31073d;

    public /* synthetic */ C2858f(android.view.View r1, androidx.fragment.app.C2861i.a r2, androidx.fragment.app.C2861i r3, androidx.fragment.app.d0.b r4) {
            r0 = this;
            r0.<init>()
            r0.f31070a = r1
            r0.f31071b = r3
            r0.f31072c = r2
            r0.f31073d = r4
            return
    }

    public /* synthetic */ C2858f(com.apple.android.music.common.r r1, com.apple.android.music.common.activity.BaseActivity r2, android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r0 = this;
            r0.<init>()
            r0.f31071b = r1
            r0.f31072c = r2
            r0.f31070a = r3
            r0.f31073d = r4
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r7) {
            r6 = this;
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            java.lang.Object r0 = r6.f31071b
            com.apple.android.music.common.r r0 = (com.apple.android.music.common.r) r0
            r0.getClass()
            if (r7 == 0) goto L5f
            int r1 = r7.getItemCount()
            java.lang.Object r2 = r6.f31072c
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            android.view.View r3 = r6.f31070a
            r4 = 1
            if (r1 != r4) goto L23
            r6 = 0
            com.apple.android.music.model.CollectionItemView r6 = r7.getItemAtIndex(r6)
            com.apple.android.music.model.BaseShow r6 = (com.apple.android.music.model.BaseShow) r6
            r0.f0(r6, r2, r3)
            goto L5c
        L23:
            r1 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            java.lang.Object r6 = r6.f31073d
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            M9.s$a r0 = r0.F(r1, r3, r2, r6)
            android.os.Bundle r1 = r0.f12367a
            java.lang.String r2 = r6.getTitle()
            java.lang.String r5 = "intent_key_library_detail_title"
            r1.putString(r5, r2)
            java.lang.String r2 = "intent_key_show_albums"
            r1.putBoolean(r2, r4)
            java.lang.String r2 = "intent_key_show_albums_for_type"
            r4 = 33
            r1.putInt(r2, r4)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r2 = r2.getPosition()
            java.lang.String r4 = "intent_key_library_detail_pagetype_position"
            r1.putInt(r4, r2)
            java.lang.String r2 = "intent_key_library_see_more_title"
            java.lang.String r6 = r6.getTitle()
            r1.putString(r2, r6)
            com.apple.android.music.common.r.V(r3, r0)
        L5c:
            r7.release()
        L5f:
            return
    }

    @Override // r2.d.a
    public void onCancel() {
            r4 = this;
            java.lang.String r0 = "this$0"
            java.lang.Object r1 = r4.f31071b
            androidx.fragment.app.i r1 = (androidx.fragment.app.C2861i) r1
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "$animationInfo"
            java.lang.Object r2 = r4.f31072c
            androidx.fragment.app.i$a r2 = (androidx.fragment.app.C2861i.a) r2
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "$operation"
            java.lang.Object r3 = r4.f31073d
            androidx.fragment.app.d0$b r3 = (androidx.fragment.app.d0.b) r3
            kotlin.jvm.internal.l.g(r3, r0)
            android.view.View r4 = r4.f31070a
            r4.clearAnimation()
            android.view.ViewGroup r0 = r1.f31052a
            r0.endViewTransition(r4)
            r2.a()
            r4 = 2
            boolean r4 = androidx.fragment.app.G.M(r4)
            if (r4 == 0) goto L32
            r3.toString()
        L32:
            return
    }
}
