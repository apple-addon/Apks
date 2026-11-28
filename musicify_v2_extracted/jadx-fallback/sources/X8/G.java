package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f25903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f25906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f25907e;

    public /* synthetic */ G(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4, com.apple.android.music.common.C3492t0 r5) {
            r0 = this;
            r0.<init>()
            r0.f25903a = r1
            r0.f25904b = r2
            r0.f25905c = r3
            r0.f25906d = r4
            r0.f25907e = r5
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r10, java.lang.Object r11, int r12) {
            r9 = this;
            com.apple.android.music.G1 r10 = (com.apple.android.music.G1) r10
            com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
            androidx.databinding.ViewDataBinding r10 = r11.f37500a
            boolean r11 = r10 instanceof p338q8.AbstractC6085qf
            if (r11 == 0) goto Ld
            q8.qf r10 = (p338q8.AbstractC6085qf) r10
            goto Le
        Ld:
            r10 = 0
        Le:
            if (r10 == 0) goto L3c
            r11 = 327(0x147, float:4.58E-43)
            java.lang.String r1 = java.lang.String.valueOf(r11)
            android.view.View r10 = r10.f30564d
            java.lang.String r11 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r9.f25904b
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r9.f25906d
            com.apple.android.music.common.t0 r4 = r9.f25907e
            X8.m0 r7 = r9.f25903a
            r7.getClass()
            X8.J r0 = new X8.J
            java.lang.String r6 = r9.f25905c
            r8 = 0
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.setOnClickListener(r0)
            X8.K r9 = new X8.K
            r9.<init>(r5, r4, r3)
            r10.setOnLongClickListener(r9)
        L3c:
            return
    }
}
