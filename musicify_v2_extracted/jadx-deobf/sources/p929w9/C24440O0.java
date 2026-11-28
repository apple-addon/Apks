package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getRecommendationsByModules")
public final class C24440O0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82742a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82743b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82744c;

    /* JADX INFO: renamed from: d */
    public Object f82745d;

    /* JADX INFO: renamed from: e */
    public Exception f82746e;

    /* JADX INFO: renamed from: f */
    public int f82747f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82748g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82749h;

    /* JADX INFO: renamed from: j */
    public int f82750j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24440O0(C24445Q c24445q, Continuation<? super C24440O0> continuation) {
        super(continuation);
        this.f82749h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82748g = obj;
        this.f82750j |= Integer.MIN_VALUE;
        return this.f82749h.mo30590S(null, this);
    }
}
