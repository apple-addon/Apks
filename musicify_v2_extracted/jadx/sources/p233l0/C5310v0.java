package p233l0;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p312p1.R0;

/* JADX INFO: renamed from: l0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", l = {BR.explicit}, m = "invokeSuspend", v = 1)
public final class C5310v0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5312w0 f63383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5270b f63384c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5310v0(C5312w0 c5312w0, C5270b c5270b, Continuation continuation) {
        super(2, continuation);
        this.f63383b = c5312w0;
        this.f63384c = c5270b;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5310v0(this.f63383b, this.f63384c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5310v0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f63382a;
        if (i10 == 0) {
            r.b(obj);
            this.f63382a = 1;
            if (R0.a(this.f63383b, this.f63384c, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
