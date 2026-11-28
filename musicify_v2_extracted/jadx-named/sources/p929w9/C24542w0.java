package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getNextTracks")
public final class C24542w0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f83607a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f83608b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f83609c;

    /* JADX INFO: renamed from: d */
    public Object f83610d;

    /* JADX INFO: renamed from: e */
    public Exception f83611e;

    /* JADX INFO: renamed from: f */
    public int f83612f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f83613g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83614h;

    /* JADX INFO: renamed from: j */
    public int f83615j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24542w0(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83614h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83613g = obj;
        this.f83615j |= Integer.MIN_VALUE;
        return this.f83614h.m30645y0(null, null, this);
    }
}
