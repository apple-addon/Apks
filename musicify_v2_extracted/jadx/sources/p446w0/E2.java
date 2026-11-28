package p446w0;

import K.O0;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p466x0.C6742k;
import p466x0.C6752v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", l = {BR.heroImageUrl}, m = "invokeSuspend")
public final class E2 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f78099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78100c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(C6461n4 c6461n4, float f10, Continuation<? super E2> continuation) {
        super(2, continuation);
        this.f78099b = c6461n4;
        this.f78100c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new E2(this.f78099b, this.f78100c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((E2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i10 = this.f78098a;
        if (i10 == 0) {
            r.b(obj);
            this.f78098a = 1;
            C6752v<EnumC6468o4> c6752v = this.f78099b.f79432d;
            T value = c6752v.f82715g.getValue();
            float fG = c6752v.g();
            float f10 = this.f78100c;
            Object objC = c6752v.c(fG, f10, value);
            if (c6752v.f82712d.invoke((T) objC).booleanValue()) {
                objB = c6752v.b(objC, O0.Default, new C6742k(c6752v, f10, null), this);
                if (objB != obj2) {
                    objB = Unit.f62964a;
                }
                if (objB != obj2) {
                    objB = Unit.f62964a;
                }
            } else {
                objB = c6752v.b(value, O0.Default, new C6742k(c6752v, f10, null), this);
                if (objB != obj2) {
                    objB = Unit.f62964a;
                }
                if (objB != obj2) {
                    objB = Unit.f62964a;
                }
            }
            if (objB != obj2) {
                objB = Unit.f62964a;
            }
            if (objB == obj2) {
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
