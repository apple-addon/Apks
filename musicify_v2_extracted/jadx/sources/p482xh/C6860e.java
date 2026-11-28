package p482xh;

import Nj.C1699g;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: renamed from: xh.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend")
public final class C6860e extends i implements q<G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ G f84003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ float f84004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84005c;

    /* JADX INFO: renamed from: xh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", l = {BR.horizontalPadding}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6870o<Object> f84007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f84008c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6870o<Object> c6870o, float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84007b = c6870o;
            this.f84008c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f84007b, this.f84008c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f84006a;
            if (i10 == 0) {
                r.b(obj);
                this.f84006a = 1;
                if (this.f84007b.i(this.f84008c, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6860e(C6870o<Object> c6870o, Continuation<? super C6860e> continuation) {
        super(3, continuation);
        this.f84005c = c6870o;
    }

    @Override // p308oi.q
    public final Object invoke(G g10, Float f10, Continuation<? super Unit> continuation) {
        float fFloatValue = f10.floatValue();
        C6860e c6860e = new C6860e(this.f84005c, continuation);
        c6860e.f84003a = g10;
        c6860e.f84004b = fFloatValue;
        return c6860e.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        C1699g.c(this.f84003a, null, null, new a(this.f84005c, this.f84004b, null), 3);
        return Unit.f62964a;
    }
}
