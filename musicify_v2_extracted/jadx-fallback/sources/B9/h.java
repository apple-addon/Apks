package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements B9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p380s9.c f980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C1706j0 f982c;

    public /* synthetic */ h() {
            r1 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r0 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            r1.<init>(r0)
            return
    }

    public h(p380s9.c r2) {
            r1 = this;
            java.lang.String r0 = "mediaApiSharedPreferences"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f980a = r2
            java.lang.String r2 = "MediaApiToken"
            r1.f981b = r2
            java.lang.String r2 = "MediaApiTokenProviderImpl"
            Nj.j0 r2 = Gj.r.h(r2)
            r1.f982c = r2
            return
    }

    @Override // B9.a
    public final java.lang.Object a(p150gi.c r3) {
            r2 = this;
            B9.b r0 = new B9.b
            r1 = 0
            r0.<init>(r2, r1)
            Nj.j0 r2 = r2.f982c
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // B9.a
    public final java.lang.Object b(p150gi.c r3) {
            r2 = this;
            B9.c r0 = new B9.c
            r1 = 0
            r0.<init>(r2, r1)
            Nj.j0 r2 = r2.f982c
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r3)
            return r2
    }

    @Override // B9.a
    public final java.lang.Object c(p455w9.D1 r3) {
            r2 = this;
            B9.g r0 = new B9.g
            r1 = 0
            r0.<init>(r2, r1)
            Nj.j0 r2 = r2.f982c
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r3)
            return r2
    }
}
