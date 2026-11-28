package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40009b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40008a = r2
            r0.f40009b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f40009b
            int r1 = r1.f40008a
            switch(r1) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            com.apple.android.music.data.emoji.repository.EmojiRepository r0 = (com.apple.android.music.data.emoji.repository.EmojiRepository) r0
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.apple.android.music.data.emoji.EmojiProvider.Companion.a(r0, r2)
            return
        Lf:
            com.apple.android.music.utils.StoreListener$b r2 = (com.apple.android.music.utils.StoreListener.b) r2
            int r1 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r0
            r2.getClass()
            r0.toString()
            return
    }
}
