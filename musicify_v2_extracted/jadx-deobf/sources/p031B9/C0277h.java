package p031B9;

import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1727r;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p871s9.InterfaceC23132c;
import p929w9.C24408D1;

/* JADX INFO: renamed from: B9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0277h implements InterfaceC0270a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23132c f962a;

    /* JADX INFO: renamed from: b */
    public final String f963b;

    /* JADX INFO: renamed from: c */
    public final C4108j0 f964c;

    public /* synthetic */ C0277h() {
        this(MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release());
    }

    @Override // p031B9.InterfaceC0270a
    /* JADX INFO: renamed from: a */
    public final Object mo523a(AbstractC18775c abstractC18775c) throws Throwable {
        Object objM6224f = C4101g.m6224f(this.f964c, new C0271b(this, null), abstractC18775c);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    @Override // p031B9.InterfaceC0270a
    /* JADX INFO: renamed from: b */
    public final Object mo524b(AbstractC18775c abstractC18775c) {
        return C4101g.m6224f(this.f964c, new C0272c(this, null), abstractC18775c);
    }

    @Override // p031B9.InterfaceC0270a
    /* JADX INFO: renamed from: c */
    public final Object mo525c(C24408D1 c24408d1) {
        return C4101g.m6224f(this.f964c, new C0276g(this, null), c24408d1);
    }

    public C0277h(InterfaceC23132c mediaApiSharedPreferences) {
        C19981l.m26525g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
        this.f962a = mediaApiSharedPreferences;
        this.f963b = "MediaApiToken";
        this.f964c = C1727r.m2958h("MediaApiTokenProviderImpl");
    }
}
