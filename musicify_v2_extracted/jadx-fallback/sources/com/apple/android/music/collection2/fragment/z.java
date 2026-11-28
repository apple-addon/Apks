package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r6 = this;
            java.lang.Object r6 = r6.receiver
            com.apple.android.music.collection2.fragment.AlbumPageFragment r6 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r6
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto L34
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = p220k7.f.f61884a
            java.lang.String r3 = "id"
            r1.<init>(r3, r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "locationType"
            r4.<init>(r5, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r5 = "name"
            r3.<init>(r5, r2)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r4, r3}
            java.util.Map r1 = p042bi.H.s(r1)
            java.util.List r1 = Bd.c.l(r1)
            com.apple.android.music.metrics.b.x(r0, r1)
        L34:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r6 = r6.y1()
            k7.d r6 = r6.getClassicalHelper()
            r6.b()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
