package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", m24904f = "MediaApiListenNowImpl.kt", m24905l = {141, C13449BR.hasNext, C13449BR.hasProfile, C13449BR.hasProfile}, m24906m = "getRecommendationSuggestions")
public final class C24977T0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85123a;

    /* JADX INFO: renamed from: b */
    public String f85124b;

    /* JADX INFO: renamed from: c */
    public Object f85125c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85126d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25006c1 f85127e;

    /* JADX INFO: renamed from: f */
    public int f85128f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24977T0(C25006c1 c25006c1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85127e = c25006c1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85126d = obj;
        this.f85128f |= Integer.MIN_VALUE;
        return this.f85127e.mo31165c(null, null, null, null, null, this);
    }
}
