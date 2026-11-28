package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "fromUrl")
public final class C24547y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f83648a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f83649b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f83650c;

    /* JADX INFO: renamed from: d */
    public Object f83651d;

    /* JADX INFO: renamed from: e */
    public Exception f83652e;

    /* JADX INFO: renamed from: f */
    public int f83653f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f83654g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83655h;

    /* JADX INFO: renamed from: j */
    public int f83656j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24547y(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f83655h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f83654g = obj;
        this.f83656j |= Integer.MIN_VALUE;
        return this.f83655h.m30636t0(null, this);
    }
}
