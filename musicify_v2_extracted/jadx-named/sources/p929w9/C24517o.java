package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "declineFollowRequests")
public final class C24517o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f83405a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f83406b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f83407c;

    /* JADX INFO: renamed from: d */
    public Object f83408d;

    /* JADX INFO: renamed from: e */
    public Exception f83409e;

    /* JADX INFO: renamed from: f */
    public int f83410f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f83411g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83412h;

    /* JADX INFO: renamed from: j */
    public int f83413j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24517o(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83412h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83411g = obj;
        this.f83413j |= Integer.MIN_VALUE;
        return this.f83412h.mo30595X(null, this);
    }
}
