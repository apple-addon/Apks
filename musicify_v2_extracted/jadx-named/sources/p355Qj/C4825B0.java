package p355Qj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p376Rj.C5508w;

/* JADX INFO: renamed from: Qj.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m24904f = "Share.kt", m24905l = {C13449BR.subText, C13449BR.subtitleResId}, m24906m = "onSubscription")
public final class C4825B0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C4827C0 f16126a;

    /* JADX INFO: renamed from: b */
    public C5508w f16127b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f16128c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4827C0<Object> f16129d;

    /* JADX INFO: renamed from: e */
    public int f16130e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4825B0(C4827C0 c4827c0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f16129d = c4827c0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f16128c = obj;
        this.f16130e |= Integer.MIN_VALUE;
        return this.f16129d.m7096c(this);
    }
}
