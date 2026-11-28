package Sb;

import I.C1231c;
import I.C1235e;
import I.C1255o;
import Nj.C1699g;
import U.InterfaceC2412l;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C7012z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.L f19774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f19775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<Integer, Integer, Unit> f19776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<Integer, Unit> f19777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<Integer, Unit> f19778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f19779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.c f19780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C7012z0 f19781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.A0 f19782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f19783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1231c<Float, C1255o> f19784k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.DragDropState$onDragInterrupted$1", f = "ComposeDragAndDrop.kt", l = {BR.extendGradientColor, 140}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19785a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f19787c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19787c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return S0.this.new a(this.f19787c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (I.C1231c.c(r5, r6, r7, null, r11, 12) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f19785a
                r2 = 2
                Sb.S0 r3 = Sb.S0.this
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r12)
                goto L55
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                goto L33
            L1e:
                p020ai.r.b(r12)
                I.c<java.lang.Float, I.o> r12 = r3.f19784k
                java.lang.Float r1 = new java.lang.Float
                float r5 = r11.f19787c
                r1.<init>(r5)
                r11.f19785a = r4
                java.lang.Object r12 = r12.e(r1, r11)
                if (r12 != r0) goto L33
                goto L54
            L33:
                I.c<java.lang.Float, I.o> r5 = r3.f19784k
                java.lang.Float r6 = new java.lang.Float
                r12 = 0
                r6.<init>(r12)
                java.lang.Float r1 = new java.lang.Float
                r7 = 1065353216(0x3f800000, float:1.0)
                r1.<init>(r7)
                r7 = 1137180672(0x43c80000, float:400.0)
                I.l0 r7 = I.C1251m.e(r12, r7, r1, r4)
                r11.f19785a = r2
                r8 = 0
                r10 = 12
                r9 = r11
                java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L55
            L54:
                return r0
            L55:
                z0.C0 r11 = r3.f19783j
                r12 = 0
                r11.setValue(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: Sb.S0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public S0(U.L l, Nj.G scope, p308oi.p pVar, p308oi.l lVar, p308oi.l lVar2) {
        kotlin.jvm.internal.l.g(scope, "scope");
        this.f19774a = l;
        this.f19775b = scope;
        this.f19776c = pVar;
        this.f19777d = lVar;
        this.f19778e = lVar2;
        this.f19779f = C4.f.h(null);
        this.f19780g = Pj.k.a(0, 7, null);
        this.f19781h = new C7012z0(0.0f);
        this.f19782i = new p506z0.A0(0);
        this.f19783j = C4.f.h(null);
        this.f19784k = C1235e.a(0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer a() {
        return (Integer) this.f19779f.getValue();
    }

    public final InterfaceC2412l b() {
        Object next;
        Iterator<T> it = this.f19774a.j().h().iterator();
        while (it.hasNext()) {
            next = it.next();
            int index = ((InterfaceC2412l) next).getIndex();
            Integer numA = a();
            if (numA != null && index == numA.intValue()) {
                return (InterfaceC2412l) next;
            }
        }
        next = null;
        return (InterfaceC2412l) next;
    }

    public final float c() {
        InterfaceC2412l interfaceC2412lB = b();
        if (interfaceC2412lB == null) {
            return 0.0f;
        }
        return (this.f19781h.a() + this.f19782i.p()) - interfaceC2412lB.a();
    }

    public final void d() {
        if (a() != null) {
            this.f19783j.setValue(a());
            C1699g.c(this.f19775b, null, null, new a(c(), null), 3);
        }
        this.f19778e.invoke(a());
        this.f19781h.o(0.0f);
        this.f19779f.setValue(null);
        this.f19782i.f(0);
    }
}
