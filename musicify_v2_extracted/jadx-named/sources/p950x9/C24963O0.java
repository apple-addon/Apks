package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "reportAConcern")
public final class C24963O0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85062a;

    /* JADX INFO: renamed from: b */
    public String f85063b;

    /* JADX INFO: renamed from: c */
    public Object f85064c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85065d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f85066e;

    /* JADX INFO: renamed from: f */
    public int f85067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24963O0(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85066e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85065d = obj;
        this.f85067f |= Integer.MIN_VALUE;
        return this.f85066e.mo31135s(null, null, null, null, null, this);
    }
}
