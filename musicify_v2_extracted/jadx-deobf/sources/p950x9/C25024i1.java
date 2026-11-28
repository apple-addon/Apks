package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiRadioImpl", m24904f = "MediaApiRadioImpl.kt", m24905l = {73, 88, 91, 91}, m24906m = "getRadioRecentlyPlayed")
public final class C25024i1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85316a;

    /* JADX INFO: renamed from: b */
    public String f85317b;

    /* JADX INFO: renamed from: c */
    public Object f85318c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85319d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25027j1 f85320e;

    /* JADX INFO: renamed from: f */
    public int f85321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25024i1(C25027j1 c25027j1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85320e = c25027j1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85319d = obj;
        this.f85321f |= Integer.MIN_VALUE;
        return this.f85320e.mo31172a(null, null, null, null, this);
    }
}
