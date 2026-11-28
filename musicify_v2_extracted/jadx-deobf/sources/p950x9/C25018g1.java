package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiRadioImpl", m24904f = "MediaApiRadioImpl.kt", m24905l = {73, 88, 91, 91}, m24906m = "getNextTracks")
public final class C25018g1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85289a;

    /* JADX INFO: renamed from: b */
    public String f85290b;

    /* JADX INFO: renamed from: c */
    public Object f85291c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85292d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25027j1 f85293e;

    /* JADX INFO: renamed from: f */
    public int f85294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25018g1(C25027j1 c25027j1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85293e = c25027j1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85292d = obj;
        this.f85294f |= Integer.MIN_VALUE;
        return this.f85293e.mo31173b(null, null, null, null, null, null, this);
    }
}
