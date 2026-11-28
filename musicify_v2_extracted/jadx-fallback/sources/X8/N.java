package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements com.airbnb.epoxy.b0, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f25934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25936c;

    public /* synthetic */ N(java.io.Serializable r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f25934a = r1
            r0.f25935b = r2
            r0.f25936c = r3
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.F0 r2 = (com.apple.android.music.F0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r2 = r1.f25936c
            com.apple.android.music.profiles.BaseProfileEpoxyController r2 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r2
            r3 = 4
            java.io.Serializable r0 = r1.f25934a
            java.lang.String r0 = (java.lang.String) r0
            if (r4 != r3) goto L27
            if (r0 == 0) goto L36
            boolean r3 = Gj.A.Q(r0)
            if (r3 == 0) goto L18
            goto L36
        L18:
            java.lang.Object r1 = r1.f25935b
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L36
            r3 = 0
            r4 = 0
            r2.onConfigureHeaderImpressions(r0, r1, r3, r4)
            r2.onAddToCurrentlyVisibleIds(r0)
            return
        L27:
            if (r0 == 0) goto L36
            boolean r1 = Gj.A.Q(r0)
            if (r1 == 0) goto L30
            goto L36
        L30:
            r2.onLogItemDurationOnScreenById(r0)
            r2.onRemoveFromCurrentlyVisibleIds(r0)
        L36:
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r10, java.lang.Object r11, int r12) {
            r9 = this;
            com.apple.android.music.D1 r10 = (com.apple.android.music.D1) r10
            com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
            r10 = 0
            if (r11 == 0) goto La
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto Lb
        La:
            r11 = r10
        Lb:
            boolean r0 = r11 instanceof p338q8.AbstractC5882ef
            if (r0 == 0) goto L12
            r10 = r11
            q8.ef r10 = (p338q8.AbstractC5882ef) r10
        L12:
            if (r10 == 0) goto L50
            X8.D r11 = new X8.D
            java.lang.Object r0 = r9.f25936c
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            java.io.Serializable r1 = r9.f25934a
            r2 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r1 = 0
            r11.<init>(r0, r2, r12, r1)
            android.view.View r1 = r10.f30564d
            r1.setOnClickListener(r11)
            X8.E r11 = new X8.E
            r11.<init>(r12, r0, r2)
            r1.setOnLongClickListener(r11)
            java.lang.String r6 = r2.getId()
            java.lang.String r5 = "ShelfItem"
            r7 = 0
            android.view.View r3 = r10.f30564d
            r8 = 96
            r4 = r12
            com.apple.android.music.metrics.c.c(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r9 = r9.f25935b
            X8.m0 r9 = (X8.m0) r9
            r9.getClass()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
            r1.setTag(r10, r9)
        L50:
            return
    }
}
