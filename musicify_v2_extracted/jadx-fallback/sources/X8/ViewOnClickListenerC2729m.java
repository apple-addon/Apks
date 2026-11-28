package X8;

/* JADX INFO: renamed from: X8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2729m implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26049e;

    public /* synthetic */ ViewOnClickListenerC2729m(com.apple.android.music.common.C3492t0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, java.lang.String r5) {
            r1 = this;
            r0 = 1
            r1.f26045a = r0
            r1.<init>()
            r1.f26048d = r2
            r1.f26049e = r3
            r1.f26046b = r4
            r1.f26047c = r5
            return
    }

    public /* synthetic */ ViewOnClickListenerC2729m(p318p7.a r2, int r3, com.apple.android.music.groupings.EditorialGroupingEpoxyController r4, java.lang.String r5) {
            r1 = this;
            r0 = 0
            r1.f26045a = r0
            r1.<init>()
            r1.f26048d = r2
            r1.f26046b = r3
            r1.f26049e = r4
            r1.f26047c = r5
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r11) {
            r10 = this;
            java.lang.Object r0 = r10.f26048d
            int r1 = r10.f26046b
            java.lang.Object r2 = r10.f26049e
            int r3 = r10.f26045a
            switch(r3) {
                case 0: goto L20;
                default: goto Lb;
            }
        Lb:
            android.os.Bundle r3 = A.b.b(r11)
            java.lang.String r4 = "KEY_RECOMMENDATION_ID"
            java.lang.String r10 = r10.f26047c
            r3.putString(r4, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            r0.j(r2, r11, r1, r3)
            return
        L20:
            r4 = r0
            p7.a r4 = (p318p7.a) r4
            com.apple.android.music.model.CollectionItemView r5 = r4.getItemAtIndex(r1)
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r2 = (com.apple.android.music.groupings.EditorialGroupingEpoxyController) r2
            android.content.Context r6 = com.apple.android.music.groupings.EditorialGroupingEpoxyController.access$getContext$p(r2)
            r11 = 0
            android.util.Pair[] r8 = new android.util.Pair[r11]
            r9 = 16
            java.lang.String r7 = r10.f26047c
            com.apple.android.music.player.L0.x(r4, r5, r6, r7, r8, r9)
            return
    }
}
