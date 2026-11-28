package p242la;

import C4.f;
import F3.m;
import I.C1273x0;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.m0;
import V0.C2558y;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.D1;

/* JADX INFO: renamed from: la.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1", f = "ArtistInfoSheet.kt", l = {338}, m = "invokeSuspend")
public final class C5342h1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1<Float> f63992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FloatingElementsViewModel f63993c;

    /* JADX INFO: renamed from: la.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingElementsViewModel f63994a;

        public a(FloatingElementsViewModel floatingElementsViewModel) {
            this.f63994a = floatingElementsViewModel;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            int iIntValue = ((Number) obj).intValue();
            FloatingElementsViewModel floatingElementsViewModel = this.f63994a;
            floatingElementsViewModel.setContainerTopGradientOverlayColor(iIntValue);
            floatingElementsViewModel.setContainerBottomGradientOverlayColor(iIntValue);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: la.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1832g<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m0 f63995a;

        /* JADX INFO: renamed from: la.h1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f63996a;

            /* JADX INFO: renamed from: la.h1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", f = "ArtistInfoSheet.kt", l = {50}, m = "emit")
            public static final class C0758a extends c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f63997a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f63998b;

                public C0758a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f63997a = obj;
                    this.f63998b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f63996a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0758a c0758a;
                if (continuation instanceof C0758a) {
                    c0758a = (C0758a) continuation;
                    int i10 = c0758a.f63998b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0758a.f63998b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0758a = new C0758a(continuation);
                    }
                } else {
                    c0758a = new C0758a(continuation);
                }
                Object obj2 = c0758a.f63997a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0758a.f63998b;
                if (i11 == 0) {
                    r.b(obj2);
                    float fFloatValue = ((Number) obj).floatValue();
                    Integer num = new Integer(fFloatValue > 0.0f ? m.L(C2558y.b(C2558y.f23304b, fFloatValue)) : m.L(C2558y.f23310h));
                    c0758a.f63998b = 1;
                    if (this.f63996a.emit(num, c0758a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public b(m0 m0Var) {
            this.f63995a = m0Var;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Integer> interfaceC1833h, Continuation continuation) throws Throwable {
            Object objCollect = this.f63995a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5342h1(D1<Float> d10, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super C5342h1> continuation) {
        super(2, continuation);
        this.f63992b = d10;
        this.f63993c = floatingElementsViewModel;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5342h1(this.f63992b, this.f63993c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5342h1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f63991a;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC1832g interfaceC1832gO = Q0.o(new b(f.l(new C1273x0(this.f63992b, 10))));
            a aVar2 = new a(this.f63993c);
            this.f63991a = 1;
            if (interfaceC1832gO.collect(aVar2, this) == aVar) {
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
