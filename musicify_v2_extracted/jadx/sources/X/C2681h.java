package X;

import O.C1755i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: renamed from: X.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2681h implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2677d f25304a;

    /* JADX INFO: renamed from: X.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", l = {BR.maskShapeAppearanceOverlayResource}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f25306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2677d f25307c;

        /* JADX INFO: renamed from: X.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", l = {BR.memoryUsageString, BR.message}, m = "invokeSuspend", v = 1)
        public static final class C0266a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p173i1.x f25308a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p173i1.x f25309b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f25310c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ Object f25311d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ C2677d f25312e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0266a(C2677d c2677d, Continuation continuation) {
                super(2, continuation);
                this.f25312e = c2677d;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0266a c0266a = new C0266a(this.f25312e, continuation);
                c0266a.f25311d = obj;
                return c0266a;
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
                return ((C0266a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0076  */
            /* JADX WARN: Code duplicated, block: B:23:0x0083 A[LOOP:0: B:19:0x0074->B:23:0x0083, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x0086 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:28:0x0055 A[EDGE_INSN: B:28:0x0055->B:14:0x0055 BREAK  A[LOOP:0: B:19:0x0074->B:23:0x0083], SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r11.f25310c
                    r2 = 1
                    X.d r3 = r11.f25312e
                    r4 = 2
                    r5 = 0
                    if (r1 == 0) goto L2b
                    if (r1 == r2) goto L23
                    if (r1 != r4) goto L1b
                    i1.x r1 = r11.f25309b
                    i1.x r2 = r11.f25308a
                    java.lang.Object r6 = r11.f25311d
                    i1.c r6 = (p173i1.InterfaceC5046c) r6
                    p020ai.r.b(r12)
                    goto L68
                L1b:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L23:
                    java.lang.Object r1 = r11.f25311d
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    p020ai.r.b(r12)
                    goto L40
                L2b:
                    p020ai.r.b(r12)
                    java.lang.Object r12 = r11.f25311d
                    r1 = r12
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    i1.p r12 = p173i1.EnumC5059p.Initial
                    r11.f25311d = r1
                    r11.f25310c = r2
                    java.lang.Object r12 = O.n1.b(r1, r5, r12, r11)
                    if (r12 != r0) goto L40
                    goto L67
                L40:
                    i1.x r12 = (p173i1.x) r12
                    r3.getClass()
                    U0.c r2 = new U0.c
                    r6 = 0
                    r2.<init>(r6)
                    z0.C0 r6 = r3.f25234c
                    r6.setValue(r2)
                    r2 = 0
                    r6 = r1
                    r1 = r2
                    r2 = r12
                L55:
                    if (r1 != 0) goto L90
                    i1.p r12 = p173i1.EnumC5059p.Initial
                    r11.f25311d = r6
                    r11.f25308a = r2
                    r11.f25309b = r1
                    r11.f25310c = r4
                    java.lang.Object r12 = r6.H1(r12, r11)
                    if (r12 != r0) goto L68
                L67:
                    return r0
                L68:
                    i1.o r12 = (p173i1.C5058o) r12
                    java.lang.Object r7 = r12.f59518a
                    r8 = r7
                    java.util.Collection r8 = (java.util.Collection) r8
                    int r8 = r8.size()
                    r9 = r5
                L74:
                    if (r9 >= r8) goto L86
                    java.lang.Object r10 = r7.get(r9)
                    i1.x r10 = (p173i1.x) r10
                    boolean r10 = Oc.c.f(r10)
                    if (r10 != 0) goto L83
                    goto L55
                L83:
                    int r9 = r9 + 1
                    goto L74
                L86:
                    java.lang.Object r12 = r12.f59518a
                    java.lang.Object r12 = r12.get(r5)
                    r1 = r12
                    i1.x r1 = (p173i1.x) r1
                    goto L55
                L90:
                    long r11 = r2.f59533c
                    long r0 = r1.f59533c
                    long r11 = U0.c.e(r0, r11)
                    r3.getClass()
                    U0.c r0 = new U0.c
                    r0.<init>(r11)
                    z0.C0 r11 = r3.f25234c
                    r11.setValue(r0)
                    kotlin.Unit r11 = kotlin.Unit.f62964a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2681h.a.C0266a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p173i1.E e10, C2677d c2677d, Continuation continuation) {
            super(2, continuation);
            this.f25306b = e10;
            this.f25307c = c2677d;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25306b, this.f25307c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f25305a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C0266a c0266a = new C0266a(this.f25307c, null);
                this.f25305a = 1;
                if (C1755i0.b(this.f25306b, c0266a, this) == aVar) {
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

    public C2681h(C2677d c2677d) {
        this.f25304a = c2677d;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Object objE = Nj.H.e(new a(e10, this.f25304a, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
