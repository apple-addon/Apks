package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f81250b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p455w9.Q f81251a;

    public a2(p455w9.Q r1) {
            r0 = this;
            r0.<init>()
            r0.f81251a = r1
            return
    }

    public static java.lang.Object a(p150gi.c r2) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r2 = com.apple.android.music.library3.W.c(r2)
            r1 = 1
            r0.<init>(r1, r2)
            r0.s()
            lb.a r2 = Oc.c.h()
            mb.a r2 = r2.f()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            mb.b r2 = (p262mb.b) r2
            boolean r2 = r2.e(r1)
            if (r2 == 0) goto L38
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r2 = r2.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r2 == 0) goto L36
            boolean r2 = r2.a()
            goto L52
        L36:
            r2 = 0
            goto L52
        L38:
            lb.a r2 = Oc.c.h()
            mb.a r2 = r2.f()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            mb.b r2 = (p262mb.b) r2
            boolean r2 = r2.g(r1)
        L52:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            w9.Y1 r1 = p455w9.Y1.f81213a
            r0.d(r1, r2)
            java.lang.Object r2 = r0.r()
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }
}
