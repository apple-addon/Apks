package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4048c;

    public /* synthetic */ z(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f4046a = r2
            r0.f4047b = r1
            r0.f4048c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f4046a
            switch(r0) {
                case 0: goto La4;
                case 1: goto L91;
                case 2: goto L7f;
                case 3: goto L4c;
                case 4: goto L3c;
                case 5: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f4047b
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r0 = (com.apple.android.music.model.extensions.DelegatingCollectionItemView) r0
            androidx.lifecycle.H r0 = r0.getLiveImageUrls()
            java.lang.Object r4 = r4.f4048c
            y7.I r4 = (p493y7.I) r4
            r0.removeObserver(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L17:
            java.lang.Object r0 = r4.f4048c
            q0.U r0 = (p331q0.U) r0
            java.lang.Object r1 = r0.f69025a
            java.lang.Object r4 = r4.f4047b
            q0.E0 r4 = (p331q0.E0) r4
            boolean r1 = kotlin.jvm.internal.l.c(r4, r1)
            if (r1 != 0) goto L39
            java.util.ArrayList r1 = r0.f69026b
            Sb.k0 r2 = new Sb.k0
            r3 = 7
            r2.<init>(r4, r3)
            p042bi.s.K(r1, r2)
            z0.Q0 r4 = r0.f69027c
            if (r4 == 0) goto L39
            r4.invalidate()
        L39:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3c:
            java.lang.Object r0 = r4.f4047b
            la.d r0 = (p242la.C5328d) r0
            Gj.l r0 = r0.f63896e
            java.lang.Object r4 = r4.f4048c
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r0.invoke(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4c:
            java.lang.Object r0 = r4.f4047b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            z0.t0 r0 = r0.getLoadingText()
            java.lang.Object r0 = r0.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 1
            if (r0 == 0) goto L66
            int r0 = r0.length()
            if (r0 != 0) goto L64
            goto L66
        L64:
            r0 = 0
            goto L67
        L66:
            r0 = r1
        L67:
            r0 = r0 ^ r1
            java.lang.Object r4 = r4.f4048c
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r4
            boolean r4 = Ta.a0.d(r4)
            if (r4 == 0) goto L79
            goto L7a
        L79:
            r1 = r0
        L7a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        L7f:
            java.lang.Object r0 = r4.f4047b
            Sa.O r0 = (Sa.O) r0
            java.lang.String r0 = r0.f19223a
            if (r0 == 0) goto L8e
            java.lang.Object r4 = r4.f4048c
            Sb.w r4 = (Sb.C2305w) r4
            r4.invoke(r0)
        L8e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L91:
            java.lang.Object r0 = r4.f4048c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            java.lang.Object r4 = r4.f4047b
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        La4:
            java.lang.Object r0 = r4.f4047b
            F7.x r0 = (F7.x) r0
            java.util.concurrent.ConcurrentHashMap$KeySetView<t8.c, java.lang.Boolean> r0 = r0.f4036k
            java.lang.Object r4 = r4.f4048c
            F7.A$a r4 = (F7.A.a) r4
            r0.remove(r4)
            com.apple.android.music.download.controller.a.u(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
