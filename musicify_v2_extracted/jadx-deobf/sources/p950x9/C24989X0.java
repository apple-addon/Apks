package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", m24904f = "MediaApiListenNowImpl.kt", m24905l = {141, C13449BR.hasNext, C13449BR.hasProfile, C13449BR.hasProfile}, m24906m = "getRecommendationsByModules")
public final class C24989X0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85177a;

    /* JADX INFO: renamed from: b */
    public String f85178b;

    /* JADX INFO: renamed from: c */
    public Object f85179c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85180d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25006c1 f85181e;

    /* JADX INFO: renamed from: f */
    public int f85182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24989X0(C25006c1 c25006c1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85181e = c25006c1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85180d = obj;
        this.f85182f |= Integer.MIN_VALUE;
        return this.f85181e.mo31164b(null, null, null, null, this);
    }
}
