package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "refreshRecommendation")
public final class C24423I1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82611a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82612b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82613c;

    /* JADX INFO: renamed from: d */
    public Object f82614d;

    /* JADX INFO: renamed from: e */
    public Exception f82615e;

    /* JADX INFO: renamed from: f */
    public int f82616f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82617g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82618h;

    /* JADX INFO: renamed from: j */
    public int f82619j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24423I1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82618h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82617g = obj;
        this.f82619j |= Integer.MIN_VALUE;
        return this.f82618h.mo30587P(this, null, null);
    }
}
