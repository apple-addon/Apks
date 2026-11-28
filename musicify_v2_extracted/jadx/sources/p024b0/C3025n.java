package p024b0;

import Nj.G;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: b0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1", f = "BasicSecureTextField.kt", l = {BR.footerAction}, m = "invokeSuspend", v = 1)
public final class C3025n extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3003f1 f34611b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3025n(C3003f1 c3003f1, Continuation<? super C3025n> continuation) {
        super(2, continuation);
        this.f34611b = c3003f1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3025n(this.f34611b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3025n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i10 = this.f34610a;
        if (i10 == 0) {
            r.b(obj);
            this.f34610a = 1;
            C3003f1 c3003f1 = this.f34611b;
            Object objK = Q0.k(Q0.m(c3003f1.f34507e), new C2997d1(c3003f1, null), this);
            if (objK != obj2) {
                objK = Unit.f62964a;
            }
            if (objK == obj2) {
                return obj2;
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
