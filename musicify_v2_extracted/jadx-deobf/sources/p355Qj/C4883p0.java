package p355Qj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4124r0;

/* JADX INFO: renamed from: Qj.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.SharedFlowImpl", m24904f = "SharedFlow.kt", m24905l = {387, 394, C13449BR.showcaseTimeCaption}, m24906m = "collect$suspendImpl")
public final class C4883p0<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C4881o0 f16377a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4866h f16378b;

    /* JADX INFO: renamed from: c */
    public C4887r0 f16379c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4124r0 f16380d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16381e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4881o0<T> f16382f;

    /* JADX INFO: renamed from: g */
    public int f16383g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4883p0(C4881o0<T> c4881o0, Continuation<? super C4883p0> continuation) {
        super(continuation);
        this.f16382f = c4881o0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f16381e = obj;
        this.f16383g |= Integer.MIN_VALUE;
        return C4881o0.m7109l(this.f16382f, null, this);
    }
}
