package p929w9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "findRecommendedFriends")
public final class C24529s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f83499a;

    /* JADX INFO: renamed from: b */
    public C24477a2 f83500b;

    /* JADX INFO: renamed from: c */
    public Object f83501c;

    /* JADX INFO: renamed from: d */
    public Exception f83502d;

    /* JADX INFO: renamed from: e */
    public int f83503e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f83504f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C24445Q f83505g;

    /* JADX INFO: renamed from: h */
    public int f83506h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24529s(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83505g = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83504f = obj;
        this.f83506h |= Integer.MIN_VALUE;
        return this.f83505g.mo30631r(null, this);
    }
}
