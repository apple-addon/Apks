package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getAppleCuratorGrouping")
public final class C24409E extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82497a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82498b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82499c;

    /* JADX INFO: renamed from: d */
    public Object f82500d;

    /* JADX INFO: renamed from: e */
    public Exception f82501e;

    /* JADX INFO: renamed from: f */
    public int f82502f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82503g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82504h;

    /* JADX INFO: renamed from: j */
    public int f82505j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24409E(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82504h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82503g = obj;
        this.f82505j |= Integer.MIN_VALUE;
        return this.f82504h.mo30605d0(this, null, null);
    }
}
