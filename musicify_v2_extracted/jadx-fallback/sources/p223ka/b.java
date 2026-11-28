package p223ka;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Boolean f62647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f62648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f62649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F7.m f62650d;

    public /* synthetic */ b(java.lang.Boolean r1, com.apple.android.music.mediaapi.models.Recommendation r2, boolean r3, F7.m r4) {
            r0 = this;
            r0.<init>()
            r0.f62647a = r1
            r0.f62648b = r2
            r0.f62649c = r3
            r0.f62650d = r4
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r4, java.lang.Object r5, int r6) {
            r3 = this;
            com.apple.android.music.G0 r4 = (com.apple.android.music.G0) r4
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            r4 = 0
            if (r5 == 0) goto La
            androidx.databinding.ViewDataBinding r5 = r5.f37500a
            goto Lb
        La:
            r5 = r4
        Lb:
            boolean r6 = r5 instanceof p338q8.AbstractC6181wa
            if (r6 == 0) goto L12
            q8.wa r5 = (p338q8.AbstractC6181wa) r5
            goto L13
        L12:
            r5 = r4
        L13:
            if (r5 == 0) goto L4f
            q8.d7 r6 = r5.f73781X
            android.view.View r6 = r6.f30564d
            ka.c r0 = new ka.c
            F7.m r1 = r3.f62650d
            boolean r2 = r3.f62649c
            r0.<init>(r2, r1)
            r6.setOnClickListener(r0)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r3.f62647a
            boolean r6 = kotlin.jvm.internal.l.c(r0, r6)
            r0 = 2131363690(0x7f0a076a, float:1.8347196E38)
            android.view.View r5 = r5.f30564d
            if (r6 == 0) goto L4c
            com.apple.android.music.mediaapi.models.Recommendation r3 = r3.f62648b
            java.lang.String r3 = r3.getId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "seeAll"
            r4.<init>(r6)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r5.setTag(r0, r3)
            return
        L4c:
            r5.setTag(r0, r4)
        L4f:
            return
    }
}
