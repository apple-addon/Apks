package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19596c;

    public /* synthetic */ K(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19594a = r2
            r0.f19595b = r1
            r0.f19596c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f19595b
            java.lang.Object r2 = r3.f19596c
            int r3 = r3.f19594a
            switch(r3) {
                case 0: goto L72;
                case 1: goto L57;
                case 2: goto L47;
                case 3: goto L3e;
                case 4: goto L1b;
                default: goto La;
            }
        La:
            y7.H$a r3 = new y7.H$a
            D7.h r2 = (D7.h) r2
            D7.s r0 = r2.f2691a
            r3.<init>(r0)
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1b:
            db.g r1 = (p079db.g) r1
            java.lang.String r3 = r1.f56715a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            if (r2 == 0) goto L27
            java.lang.Integer r0 = r2.getHttpStatusCode()
        L27:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "toggleFollow rejected for "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " httpStatusCode="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
        L3e:
            oi.a r2 = (p308oi.a) r2
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = (com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState) r1
            kotlin.Unit r3 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.f(r1, r2)
            return r3
        L47:
            int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            com.apple.android.music.library2.LibraryViewModel r3 = r1.getLibraryViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r3.removePinItemFromCache(r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L57:
            X.d r1 = (X.C2677d) r1
            boolean r3 = r1.c()
            if (r3 == 0) goto L6c
            X.y r3 = new X.y
            r3.<init>(r1, r0)
            r1 = 3
            Nj.G r2 = (Nj.G) r2
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            r3 = 1
            goto L6d
        L6c:
            r3 = 0
        L6d:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L72:
            Sb.P r2 = (Sb.P) r2
            int r3 = r2.a()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
