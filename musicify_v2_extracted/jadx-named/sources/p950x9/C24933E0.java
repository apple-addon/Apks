package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "getStoreFront")
public final class C24933E0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84927a;

    /* JADX INFO: renamed from: b */
    public String f84928b;

    /* JADX INFO: renamed from: c */
    public Object f84929c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84930d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f84931e;

    /* JADX INFO: renamed from: f */
    public int f84932f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24933E0(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84931e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84930d = obj;
        this.f84932f |= Integer.MIN_VALUE;
        return this.f84931e.mo31114C(null, null, null, this);
    }
}
