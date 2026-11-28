package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 implements com.airbnb.epoxy.i0<com.apple.android.music.F1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f26037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f26038b;

    public k0(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f26037a = r2
            r0.f26038b = r1
            return
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(com.airbnb.epoxy.AbstractC3245w r8, com.airbnb.epoxy.AbstractC3235l.a r9, int r10) {
            r7 = this;
            com.apple.android.music.F1 r8 = (com.apple.android.music.F1) r8
            com.airbnb.epoxy.l$a r9 = (com.airbnb.epoxy.AbstractC3235l.a) r9
            if (r10 != 0) goto L46
            r8 = 0
            if (r9 == 0) goto Lc
            androidx.databinding.ViewDataBinding r9 = r9.f37500a
            goto Ld
        Lc:
            r9 = r8
        Ld:
            boolean r10 = r9 instanceof p338q8.Ge
            if (r10 == 0) goto L14
            q8.Ge r9 = (p338q8.Ge) r9
            goto L15
        L14:
            r9 = r8
        L15:
            if (r9 == 0) goto L46
            r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
            android.view.View r0 = r9.f30564d
            java.lang.Object r10 = r0.getTag(r10)
            boolean r0 = r10 instanceof java.lang.Integer
            if (r0 == 0) goto L27
            r8 = r10
            java.lang.Integer r8 = (java.lang.Integer) r8
        L27:
            if (r8 == 0) goto L2f
            int r8 = r8.intValue()
        L2d:
            r2 = r8
            goto L31
        L2f:
            r8 = -1
            goto L2d
        L31:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r7.f26037a
            java.lang.String r4 = r0.getId()
            java.lang.String r3 = "ShelfItem"
            r6 = 96
            android.view.View r1 = r9.f30564d
            r5 = 0
            com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            X8.m0 r7 = r7.f26038b
            r7.getClass()
        L46:
            return
    }
}
