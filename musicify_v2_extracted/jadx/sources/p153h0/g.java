package p153h0;

import Nj.C1699g;
import O.C1755i0;
import U0.c;
import U0.d;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p172i0.h;
import p172i0.i;
import p172i0.j;
import p173i1.E;
import p173i1.M;
import p252m1.A;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5584t;
import p308oi.l;
import p308oi.p;
import p506z0.C0;
import p506z0.C7004v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC5575m implements InterfaceC5565h, InterfaceC5584t {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p<? super c, ? super Continuation<? super Unit>, ? extends Object> f58980Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C0 f58981T = new C0(null, C7004v0.f86196a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: h0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0698a extends C5267k implements l<c, Unit> {
            @Override // p308oi.l
            public final Unit invoke(c cVar) {
                long j10 = cVar.f21743a;
                g gVar = (g) this.receiver;
                gVar.getClass();
                i iVar = (i) C5567i.a(gVar, j.f59406a);
                if (iVar != null) {
                    C1699g.c(gVar.f2(), null, null, new h(gVar, j10, iVar, gVar.new b(j10), null), 3);
                }
                return Unit.f62964a;
            }
        }

        public a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            Object objB = C1755i0.b(e10, new p111f0.b(new C0698a(1, g.this, g.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0), null), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objB != aVar) {
                objB = Unit.f62964a;
            }
            return objB == aVar ? objB : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f58983a;

        public b(long j10) {
            this.f58983a = j10;
        }

        @Override // p172i0.h
        public final d I(A a10) {
            return L0.a.e(N(a10), 0L);
        }

        @Override // p172i0.h
        public final long N(A a10) {
            A a11 = (A) g.this.f58981T.getValue();
            if (a11 != null) {
                return a10.q(a11, this.f58983a);
            }
            R.d.d("Tried to open context menu before the anchor was placed.");
            throw new p020ai.h();
        }

        @Override // p172i0.h
        public final p090e0.c Y() {
            return j.a(g.this);
        }
    }

    public g(p<? super c, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        this.f58980Q = pVar;
        r2(M.a(new a()));
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f58981T.setValue(abstractC5558d0);
    }
}
