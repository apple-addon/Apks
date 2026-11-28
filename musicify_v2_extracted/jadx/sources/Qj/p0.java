package Qj;

import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, BR.showcaseTimeCaption}, m = "collect$suspendImpl")
public final class p0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o0 f16177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1833h f16178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f16179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1721r0 f16180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0<T> f16182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16183g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(o0<T> o0Var, Continuation<? super p0> continuation) {
        super(continuation);
        this.f16182f = o0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f16181e = obj;
        this.f16183g |= Integer.MIN_VALUE;
        return o0.l(this.f16182f, null, this);
    }
}
