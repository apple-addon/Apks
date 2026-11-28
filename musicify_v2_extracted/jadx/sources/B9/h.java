package B9;

import Gj.r;
import Nj.C1699g;
import Nj.C1706j0;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p455w9.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p380s9.c f980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1706j0 f982c;

    public /* synthetic */ h() {
        this(MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release());
    }

    @Override // B9.a
    public final Object a(p150gi.c cVar) throws Throwable {
        Object objF = C1699g.f(this.f982c, new b(this, null), cVar);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    @Override // B9.a
    public final Object b(p150gi.c cVar) {
        return C1699g.f(this.f982c, new c(this, null), cVar);
    }

    @Override // B9.a
    public final Object c(D1 d10) {
        return C1699g.f(this.f982c, new g(this, null), d10);
    }

    public h(p380s9.c mediaApiSharedPreferences) {
        l.g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
        this.f980a = mediaApiSharedPreferences;
        this.f981b = "MediaApiToken";
        this.f982c = r.h("MediaApiTokenProviderImpl");
    }
}
