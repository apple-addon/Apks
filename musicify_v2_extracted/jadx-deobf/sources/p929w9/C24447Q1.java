package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "unblockSocialProfiles")
public final class C24447Q1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82867a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82868b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82869c;

    /* JADX INFO: renamed from: d */
    public Object f82870d;

    /* JADX INFO: renamed from: e */
    public Exception f82871e;

    /* JADX INFO: renamed from: f */
    public int f82872f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82873g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82874h;

    /* JADX INFO: renamed from: j */
    public int f82875j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24447Q1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82874h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82873g = obj;
        this.f82875j |= Integer.MIN_VALUE;
        return this.f82874h.mo30586O(null, this);
    }
}
