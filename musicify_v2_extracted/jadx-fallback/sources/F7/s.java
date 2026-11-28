package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4018b;

    public /* synthetic */ s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4017a = r2
            r0.f4018b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            java.lang.Object r0 = r9.f4018b
            int r9 = r9.f4017a
            switch(r9) {
                case 0: goto L3a;
                case 1: goto L22;
                default: goto L7;
            }
        L7:
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            r9 = -1376593684(0xffffffffadf2d8ec, float:-2.7608547E-11)
            r10.P(r9)
            android.app.RemoteAction r0 = (android.app.RemoteAction) r0
            java.lang.CharSequence r9 = r0.getTitle()
            java.lang.String r9 = r9.toString()
            r10.J()
            return r9
        L22:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            java.util.List r11 = (java.util.List) r11
            java.lang.String r10 = "entities"
            kotlin.jvm.internal.l.g(r11, r10)
            int r10 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            r10 = 0
            com.apple.android.music.social.fragments.SocialProfileFragment r0 = (com.apple.android.music.social.fragments.SocialProfileFragment) r0
            r0.onLockupLongClicked(r9, r11, r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L3a:
            java.lang.String r10 = (java.lang.String) r10
            r1 = r11
            D7.u$a r1 = (D7.u.a) r1
            java.lang.String r9 = "<unused var>"
            kotlin.jvm.internal.l.g(r10, r9)
            java.lang.String r9 = "state"
            kotlin.jvm.internal.l.g(r1, r9)
            F7.x r0 = (F7.x) r0
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r9 = r0.f4027b
            boolean r9 = r9.hasNetworkConnection()
            if (r9 != 0) goto L65
            D7.o$b r9 = D7.o.f2721a
            r9.getClass()
            D7.o$a r9 = D7.o.b.f2728f
            D7.o r10 = r1.f2746a
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 != 0) goto L65
            r9 = 1
        L63:
            r7 = r9
            goto L67
        L65:
            r9 = 0
            goto L63
        L67:
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r8 = 31
            D7.u$a r9 = D7.u.a.a(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }
}
