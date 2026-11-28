package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements com.airbnb.epoxy.b0<com.apple.android.music.u1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f25952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f25953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25954d;

    public T(com.apple.android.music.mediaapi.models.MediaEntity r1, X8.m0 r2, com.apple.android.music.common.C3492t0 r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f25951a = r1
            r0.f25952b = r2
            r0.f25953c = r3
            r0.f25954d = r4
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
            r9 = this;
            com.apple.android.music.u1 r10 = (com.apple.android.music.u1) r10
            com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
            r10 = 0
            if (r11 == 0) goto La
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto Lb
        La:
            r11 = r10
        Lb:
            boolean r0 = r11 instanceof p338q8.Ke
            if (r0 == 0) goto L12
            r10 = r11
            q8.Ke r10 = (p338q8.Ke) r10
        L12:
            if (r10 == 0) goto L4b
            X8.Q r11 = new X8.Q
            com.apple.android.music.common.t0 r0 = r9.f25953c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.f25951a
            java.lang.String r2 = r9.f25954d
            r11.<init>(r0, r1, r12, r2)
            android.view.View r8 = r10.f30564d
            r8.setOnClickListener(r11)
            X8.S r11 = new X8.S
            r2 = 0
            r11.<init>(r0, r1, r12, r2)
            r8.setOnLongClickListener(r11)
            java.lang.String r5 = r1.getId()
            java.lang.String r4 = "ShelfItem"
            r7 = 96
            android.view.View r2 = r10.f30564d
            r6 = 0
            r3 = r12
            com.apple.android.music.metrics.c.c(r1, r2, r3, r4, r5, r6, r7)
            X8.m0 r9 = r9.f25952b
            r9.getClass()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
            r8.setTag(r10, r9)
        L4b:
            return
    }
}
