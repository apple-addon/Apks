package Y;

import Nj.C1699g;
import Nj.C1709l;
import Nj.G;
import Nj.InterfaceC1721r0;
import O.C1773s;
import O.C1781w;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p020ai.r;
import p291o1.AbstractC5558d0;
import p308oi.p;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", l = {}, m = "invokeSuspend", v = 1)
public final class h extends p150gi.i implements p<G, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f26514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC5558d0 f26515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p391t1.b f26516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f26517e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f26519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC5558d0 f26520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p391t1.b f26521d;

        /* JADX INFO: renamed from: Y.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0285a extends C5267k implements p308oi.a<U0.d> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ i f26522a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC5558d0 f26523b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p391t1.b f26524c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0285a(i iVar, AbstractC5558d0 abstractC5558d0, p391t1.b bVar) {
                super(0, l.a.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                this.f26522a = iVar;
                this.f26523b = abstractC5558d0;
                this.f26524c = bVar;
            }

            @Override // p308oi.a
            public final U0.d invoke() {
                return i.r2(this.f26522a, this.f26523b, this.f26524c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar, AbstractC5558d0 abstractC5558d0, p391t1.b bVar, Continuation continuation) {
            super(2, continuation);
            this.f26519b = iVar;
            this.f26520c = abstractC5558d0;
            this.f26521d = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26519b, this.f26520c, this.f26521d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objR;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26518a;
            if (i10 == 0) {
                r.b(obj);
                i iVar = this.f26519b;
                C1781w c1781w = iVar.f26528L;
                C0285a c0285a = new C0285a(iVar, this.f26520c, this.f26521d);
                this.f26518a = 1;
                c1781w.getClass();
                U0.d dVar = (U0.d) c0285a.invoke();
                if (dVar == null || C1781w.s2(c1781w, dVar, 0L, 0L, 3)) {
                    objR = Unit.f62964a;
                } else {
                    C1709l c1709l = new C1709l(1, W.c(this));
                    c1709l.s();
                    C1781w.a aVar2 = new C1781w.a(c0285a, c1709l);
                    C1773s c1773s = c1781w.f14281V;
                    c1773s.getClass();
                    U0.d dVar2 = (U0.d) c0285a.invoke();
                    if (dVar2 == null) {
                        c1709l.resumeWith(Unit.f62964a);
                    } else {
                        c1709l.u(new O.r(c1773s, 0, aVar2));
                        B0.c<C1781w.a> cVar = c1773s.f14231a;
                        p425ui.f fVarN = j.n(0, cVar.f757c);
                        int i11 = fVarN.f76976a;
                        int i12 = fVarN.f76977b;
                        if (i11 > i12) {
                            cVar.d(0, aVar2);
                            break;
                        }
                        while (true) {
                            U0.d dVar3 = (U0.d) cVar.f755a[i12].f14285a.invoke();
                            if (dVar3 != null) {
                                U0.d dVarG = dVar2.g(dVar3);
                                if (!dVarG.equals(dVar2)) {
                                    if (!dVarG.equals(dVar3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i13 = cVar.f757c - 1;
                                        if (i13 <= i12) {
                                            while (true) {
                                                cVar.f755a[i12].f14286b.q(cancellationException);
                                                if (i13 == i12) {
                                                    break;
                                                }
                                                i13++;
                                            }
                                        }
                                    }
                                } else {
                                    cVar.d(i12 + 1, aVar2);
                                    break;
                                }
                            }
                            if (i12 == i11) {
                                cVar.d(0, aVar2);
                                break;
                            }
                            i12--;
                        }
                        if (!c1781w.f14284Y) {
                            c1781w.t2(0L);
                        }
                    }
                    objR = c1709l.r();
                    if (objR != p129fi.a.COROUTINE_SUSPENDED) {
                        objR = Unit.f62964a;
                    }
                }
                if (objR == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", l = {BR.imageUrls}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f26526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g f26527c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(i iVar, g gVar, Continuation continuation) {
            super(2, continuation);
            this.f26526b = iVar;
            this.f26527c = gVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f26526b, this.f26527c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26525a;
            if (i10 == 0) {
                r.b(obj);
                this.f26525a = 1;
                if (p391t1.c.a(this.f26526b, this.f26527c, this) == aVar) {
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
    public h(i iVar, AbstractC5558d0 abstractC5558d0, p391t1.b bVar, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f26514b = iVar;
        this.f26515c = abstractC5558d0;
        this.f26516d = bVar;
        this.f26517e = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p391t1.b bVar = this.f26516d;
        g gVar = this.f26517e;
        h hVar = new h(this.f26514b, this.f26515c, bVar, gVar, continuation);
        hVar.f26513a = obj;
        return hVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super InterfaceC1721r0> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f26513a;
        AbstractC5558d0 abstractC5558d0 = this.f26515c;
        p391t1.b bVar = this.f26516d;
        i iVar = this.f26514b;
        C1699g.c(g10, null, null, new a(iVar, abstractC5558d0, bVar, null), 3);
        return C1699g.c(g10, null, null, new b(iVar, this.f26517e, null), 3);
    }
}
