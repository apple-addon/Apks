package p251m0;

import I.C1231c;
import I.C1250l0;
import I.C1257p;
import Nj.G;
import U0.c;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p311p0.X;

/* JADX INFO: renamed from: m0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", f = "AndroidTextFieldMagnifier.android.kt", l = {BR.hasVariation}, m = "invokeSuspend", v = 1)
public final class C5428h extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5429i f64702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f64703c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5428h(C5429i c5429i, long j10, Continuation<? super C5428h> continuation) {
        super(2, continuation);
        this.f64702b = c5429i;
        this.f64703c = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5428h(this.f64702b, this.f64703c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5428h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f64701a;
        if (i10 == 0) {
            r.b(obj);
            C1231c<c, C1257p> c1231c = this.f64702b.f64709X;
            c cVar = new c(this.f64703c);
            C1250l0<c> c1250l0 = X.f67571d;
            this.f64701a = 1;
            if (C1231c.c(c1231c, cVar, c1250l0, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
