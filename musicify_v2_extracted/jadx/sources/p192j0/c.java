package p192j0;

import O.C1755i0;
import T0.E;
import T0.H;
import T0.InterfaceC2342j;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;
import p173i1.M;
import p173i1.O;
import p173i1.T;
import p173i1.x;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.C5582q;
import p291o1.D0;
import p291o1.J0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC5575m implements D0, InterfaceC2342j, E {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.a<Unit> f59970Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f59971T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final O f59972U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: j0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", l = {BR.displayTextTitle, 144, BR.horizontalPadding}, m = "invokeSuspend", v = 1)
        public static final class C0713a extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public x f59974a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public EnumC5059p f59975b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f59976c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ Object f59977d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ c f59978e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0713a(c cVar, Continuation<? super C0713a> continuation) {
                super(2, continuation);
                this.f59978e = cVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0713a c0713a = new C0713a(this.f59978e, continuation);
                c0713a.f59977d = obj;
                return c0713a;
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
                return ((C0713a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:60:0x011a  */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
            
                if (r9 == r1) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:140:0x0235, code lost:
            
                if (r4 == r1) goto L141;
             */
            /* JADX WARN: Code restructure failed: missing block: B:141:0x0237, code lost:
            
                return r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00c3, code lost:
            
                if (r8 == r1) goto L141;
             */
            /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v36, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0235 -> B:142:0x0238). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c3 -> B:41:0x00c7). Please report as a decompilation issue!!! */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 642
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: j0.c.a.C0713a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
            Object objB = C1755i0.b(e10, new C0713a(c.this, null), continuation);
            return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
        }
    }

    public c(p308oi.a<Unit> aVar) {
        this.f59970Q = aVar;
        T tA = M.a(new a());
        r2(tA);
        this.f59972U = tA;
    }

    @Override // p291o1.D0
    public final long S0() {
        C5582q c5582q = b.f59969a;
        O1.c cVar = C5571k.g(this).f66481b0;
        c5582q.getClass();
        int i10 = J0.f66546b;
        return J0.a.b(cVar.x0(c5582q.f66792a), cVar.x0(c5582q.f66793b), cVar.x0(c5582q.f66794c), cVar.x0(c5582q.f66795d));
    }

    @Override // T0.InterfaceC2342j
    public final void d(H h3) {
        this.f59971T = h3.a();
    }

    @Override // p291o1.D0
    public final void m1() {
        this.f59972U.m1();
    }

    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        this.f59972U.p0(c5058o, enumC5059p, j10);
    }
}
