package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getRecommendations")
public final class C24434M0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82697a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82698b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82699c;

    /* JADX INFO: renamed from: d */
    public Object f82700d;

    /* JADX INFO: renamed from: e */
    public Exception f82701e;

    /* JADX INFO: renamed from: f */
    public int f82702f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82703g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82704h;

    /* JADX INFO: renamed from: j */
    public int f82705j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24434M0(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82704h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82703g = obj;
        this.f82705j |= Integer.MIN_VALUE;
        return this.f82704h.mo30600b(null, this);
    }
}
