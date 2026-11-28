package p024b0;

import Nj.S;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: b0.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2", f = "BasicSecureTextField.kt", l = {BR.isSeeAllVisible}, m = "invokeSuspend", v = 1)
public final class C2997d1 extends i implements p<Unit, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3003f1 f34488b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2997d1(C3003f1 c3003f1, Continuation<? super C2997d1> continuation) {
        super(2, continuation);
        this.f34488b = c3003f1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2997d1(this.f34488b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((C2997d1) create(unit, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f34487a;
        if (i10 == 0) {
            r.b(obj);
            this.f34487a = 1;
            if (S.b(1500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        this.f34488b.f34504b.b(-1);
        return Unit.f62964a;
    }
}
