package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getMultiroom")
public final class C24506k0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f83322a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f83323b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f83324c;

    /* JADX INFO: renamed from: d */
    public Object f83325d;

    /* JADX INFO: renamed from: e */
    public Exception f83326e;

    /* JADX INFO: renamed from: f */
    public int f83327f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f83328g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83329h;

    /* JADX INFO: renamed from: j */
    public int f83330j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24506k0(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83329h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83328g = obj;
        this.f83330j |= Integer.MIN_VALUE;
        return this.f83329h.mo30644y(null, null, this);
    }
}
