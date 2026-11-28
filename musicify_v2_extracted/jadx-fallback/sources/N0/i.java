package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12652a;

    public /* synthetic */ i(int r1) {
            r0 = this;
            r0.f12652a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f12652a
            switch(r3) {
                case 0: goto L2b;
                case 1: goto L12;
                case 2: goto Ld;
                case 3: goto L8;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = "Error approving all follow requests"
            return r3
        L8:
            w9.a r3 = com.apple.android.music.viewmodel.SocialBadgingViewModel.b()
            return r3
        Ld:
            bk.c r3 = com.apple.android.music.model.notifications.Payload.NotificationType.a()
            return r3
        L12:
            int r3 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            h8.a r3 = new h8.a
            r0 = 2131362425(0x7f0a0279, float:1.834463E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131362427(0x7f0a027b, float:1.8344634E38)
            r3.<init>(r2, r0, r1)
            h8.a[] r3 = new p160h8.a[]{r3}
            java.util.ArrayList r3 = p042bi.o.v(r3)
            return r3
        L2b:
            z0.E1 r3 = N0.j.f12653a
            r3 = 0
            return r3
    }
}
