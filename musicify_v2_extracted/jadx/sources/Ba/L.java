package Ba;

import Qj.InterfaceC1833h;
import Qj.m0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$3$1", f = "AppBarAware.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V.Z f1033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FloatingElementsViewModel f1034c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingElementsViewModel f1035a;

        public a(FloatingElementsViewModel floatingElementsViewModel) {
            this.f1035a = floatingElementsViewModel;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f1035a.setPageTitleVisible(((Number) obj).intValue() == 0);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(V.Z z10, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super L> continuation) {
        super(2, continuation);
        this.f1033b = z10;
        this.f1034c = floatingElementsViewModel;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L(this.f1033b, this.f1034c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((L) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f1032a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            m0 m0VarL = C4.f.l(new K(this.f1033b, 0));
            a aVar2 = new a(this.f1034c);
            this.f1032a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
