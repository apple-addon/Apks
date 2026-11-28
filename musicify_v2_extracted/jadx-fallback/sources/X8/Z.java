package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements com.airbnb.epoxy.b0<com.apple.android.music.x1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f25971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f25972c;

    public Z(com.apple.android.music.mediaapi.models.MediaEntity r1, X8.m0 r2, com.apple.android.music.common.C3492t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f25970a = r1
            r0.f25971b = r2
            r0.f25972c = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
            r8 = this;
            com.apple.android.music.x1 r9 = (com.apple.android.music.x1) r9
            com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
            r9 = 0
            if (r10 == 0) goto La
            androidx.databinding.ViewDataBinding r10 = r10.f37500a
            goto Lb
        La:
            r10 = r9
        Lb:
            boolean r0 = r10 instanceof p338q8.Qe
            if (r0 == 0) goto L12
            r9 = r10
            q8.Qe r9 = (p338q8.Qe) r9
        L12:
            if (r9 == 0) goto L49
            X8.X r10 = new X8.X
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r8.f25970a
            com.apple.android.music.common.t0 r1 = r8.f25972c
            r2 = 0
            r10.<init>(r11, r2, r0, r1)
            android.view.View r7 = r9.f30564d
            r7.setOnClickListener(r10)
            X8.Y r10 = new X8.Y
            r10.<init>(r11, r1, r0)
            r7.setOnLongClickListener(r10)
            java.lang.String r4 = r0.getId()
            java.lang.String r3 = "ShelfItem"
            r6 = 96
            android.view.View r1 = r9.f30564d
            r5 = 0
            r2 = r11
            com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            X8.m0 r8 = r8.f25971b
            r8.getClass()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r9 = 2131363718(0x7f0a0786, float:1.8347253E38)
            r7.setTag(r9, r8)
        L49:
            return
    }
}
