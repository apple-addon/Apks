package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.String, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.String r3) {
            r2 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.receiver
            com.apple.android.music.concerts.ConcertDetailsFragment r2 = (com.apple.android.music.concerts.ConcertDetailsFragment) r2
            int r0 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            r2.getClass()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1, r3)
            android.content.Context r2 = r2.requireContext()
            r2.startActivity(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
