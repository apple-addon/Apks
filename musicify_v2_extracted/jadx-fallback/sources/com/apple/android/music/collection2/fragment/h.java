package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f39773c;

    public /* synthetic */ h(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, int r2, android.content.Context r3) {
            r0 = this;
            r0.<init>()
            r0.f39771a = r1
            r0.f39772b = r2
            r0.f39773c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r5.f39771a
            r0.getClass()
            java.lang.String r0 = "android.intent.action.VIEW"
            int r1 = r5.f39772b
            android.content.Context r5 = r5.f39773c
            r2 = 1
            java.lang.String r3 = "getString(...)"
            if (r1 == r2) goto L50
            r2 = 2
            r4 = 2132018756(0x7f140644, float:1.9675828E38)
            if (r1 == r2) goto L3c
            r2 = 3
            if (r1 == r2) goto L28
            r0 = 4
            if (r1 == r0) goto L1f
            goto L66
        L1f:
            r0 = 2131364277(0x7f0a09b5, float:1.8348387E38)
            r1 = 6
            r2 = 0
            M9.p.d(r5, r0, r2, r1)
            goto L66
        L28:
            java.lang.String r1 = r5.getString(r4)
            kotlin.jvm.internal.l.f(r1, r3)
            android.content.Intent r2 = new android.content.Intent
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2.<init>(r0, r1)
            r5.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L66
            goto L66
        L3c:
            java.lang.String r1 = r5.getString(r4)
            kotlin.jvm.internal.l.f(r1, r3)
            android.content.Intent r2 = new android.content.Intent
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2.<init>(r0, r1)
            r5.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L66
            goto L66
        L50:
            r1 = 2132018269(0x7f14045d, float:1.967484E38)
            java.lang.String r1 = r5.getString(r1)
            kotlin.jvm.internal.l.f(r1, r3)
            android.content.Intent r2 = new android.content.Intent
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2.<init>(r0, r1)
            r5.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L66
        L66:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
