package p331q0;

import I.C1231c;
import I.C1255o;
import I.R0;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.a;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", l = {BR.progressContentItem}, m = "invokeSuspend", v = 1)
public final class L0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f68980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R0 f68982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f68983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(C1231c c1231c, boolean z10, R0 r10, a aVar, Continuation continuation) {
        super(2, continuation);
        this.f68980b = c1231c;
        this.f68981c = z10;
        this.f68982d = r10;
        this.f68983e = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L0(this.f68980b, this.f68981c, this.f68982d, this.f68983e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((L0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        L0 l10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f68979a;
        if (i10 == 0) {
            r.b(obj);
            Float f10 = new Float(this.f68981c ? 1.0f : 0.0f);
            this.f68979a = 1;
            l10 = this;
            if (C1231c.c(this.f68980b, f10, this.f68982d, null, l10, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            l10 = this;
        }
        l10.f68983e.invoke();
        return Unit.f62964a;
    }
}
