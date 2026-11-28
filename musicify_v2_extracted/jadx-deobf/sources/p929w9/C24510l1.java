package p929w9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: w9.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {864, 1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getSocialProfile")
public final class C24510l1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f83352a;

    /* JADX INFO: renamed from: b */
    public Object f83353b;

    /* JADX INFO: renamed from: c */
    public Object f83354c;

    /* JADX INFO: renamed from: d */
    public Object f83355d;

    /* JADX INFO: renamed from: e */
    public Exception f83356e;

    /* JADX INFO: renamed from: f */
    public int f83357f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f83358g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83359h;

    /* JADX INFO: renamed from: j */
    public int f83360j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24510l1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83359h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83358g = obj;
        this.f83360j |= Integer.MIN_VALUE;
        return this.f83359h.mo30637u(null, null, this);
    }
}
