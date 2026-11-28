package Sb;

import O.C1755i0;
import O.C1758k;
import O.C1768p;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A4 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f19331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f19332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2248n4 f19333c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1", f = "SwipeToReveal.kt", l = {BR.inviter_email_id, BR.isActivated, BR.isDownloading}, m = "invokeSuspend")
    public static final class a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.C f19334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.B f19335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f19336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f19337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1768p<Object> f19338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Nj.G f19339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C2248n4 f19340g;

        /* JADX INFO: renamed from: Sb.A4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1$2", f = "SwipeToReveal.kt", l = {224}, m = "invokeSuspend")
        public static final class C0200a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f19341a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1768p<Object> f19342b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0200a(C1768p<Object> c1768p, Continuation<? super C0200a> continuation) {
                super(2, continuation);
                this.f19342b = c1768p;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0200a(this.f19342b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0200a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object objB;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f19341a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f19341a = 1;
                    C1768p<Object> c1768p = this.f19342b;
                    if (!c1768p.d()) {
                        R.d.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
                    }
                    T value = c1768p.f14166g.getValue();
                    O.Y<Object> yC = c1768p.c();
                    float fE = c1768p.e();
                    C2223k0 c2223k0 = c1768p.f14161b;
                    if (c2223k0 == null) {
                        kotlin.jvm.internal.l.m("positionalThreshold");
                        throw null;
                    }
                    C2255o4 c2255o4 = c1768p.f14162c;
                    if (c2255o4 == null) {
                        kotlin.jvm.internal.l.m("velocityThreshold");
                        throw null;
                    }
                    if (Float.isNaN(fE)) {
                        throw new IllegalArgumentException("The offset provided to computeTarget must not be NaN.");
                    }
                    if (Math.abs(0.0f) > 0.0f) {
                        if (Math.abs(0.0f) >= Math.abs(((Number) c2255o4.invoke()).floatValue())) {
                            objB = yC.a(fE, false);
                            kotlin.jvm.internal.l.d(objB);
                        } else {
                            Object objA = yC.a(fE, false);
                            kotlin.jvm.internal.l.d(objA);
                            float fC = yC.c(objA);
                            Object objA2 = yC.a(fE, true);
                            kotlin.jvm.internal.l.d(objA2);
                            float fC2 = yC.c(objA2);
                            boolean z10 = Math.abs(fC2 - fE) >= Math.abs(((Number) c2223k0.invoke(Float.valueOf(Math.abs(fC - fC2)))).floatValue());
                            if (z10) {
                                objB = objA;
                            } else {
                                if (z10) {
                                    throw new p020ai.n();
                                }
                                objB = objA2;
                            }
                        }
                    } else {
                        objB = yC.b(fE);
                        kotlin.jvm.internal.l.d(objB);
                    }
                    if ((c1768p.f14160a.invoke(objB).booleanValue() ? C1758k.e(c1768p, objB, this) : C1758k.e(c1768p, value, this)) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1768p<Object> c1768p, Nj.G g10, C2248n4 c2248n4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19338e = c1768p;
            this.f19339f = g10;
            this.f19340g = c2248n4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19338e, this.f19339f, this.f19340g, continuation);
            aVar.f19337d = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
        
            if (O.S.g(r5, r12.f59531a, r1, r11) == r0) goto L26;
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
                int r1 = r11.f19336c
                r2 = 2
                r3 = 3
                r4 = 0
                r5 = 1
                O.p<java.lang.Object> r6 = r11.f19338e
                if (r1 == 0) goto L34
                if (r1 == r5) goto L2b
                if (r1 == r2) goto L1f
                if (r1 != r3) goto L17
                p020ai.r.b(r12)
                goto L92
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.jvm.internal.B r1 = r11.f19335b
                kotlin.jvm.internal.C r2 = r11.f19334a
                java.lang.Object r5 = r11.f19337d
                i1.c r5 = (p173i1.InterfaceC5046c) r5
                p020ai.r.b(r12)
                goto L6e
            L2b:
                java.lang.Object r1 = r11.f19337d
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r12)
                r5 = r1
                goto L48
            L34:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f19337d
                i1.c r12 = (p173i1.InterfaceC5046c) r12
                r11.f19337d = r12
                r11.f19336c = r5
                java.lang.Object r1 = O.n1.c(r12, r4, r11, r2)
                if (r1 != r0) goto L46
                goto L91
            L46:
                r5 = r12
                r12 = r1
            L48:
                i1.x r12 = (p173i1.x) r12
                kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
                r1.<init>()
                kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
                r7.<init>()
                long r8 = r12.f59531a
                Sb.z4 r12 = new Sb.z4
                Sb.n4 r10 = r11.f19340g
                r12.<init>()
                r11.f19337d = r5
                r11.f19334a = r1
                r11.f19335b = r7
                r11.f19336c = r2
                java.lang.Object r12 = O.S.b(r5, r8, r12, r11)
                if (r12 != r0) goto L6c
                goto L91
            L6c:
                r2 = r1
                r1 = r7
            L6e:
                i1.x r12 = (p173i1.x) r12
                if (r12 == 0) goto L9c
                boolean r1 = r1.f62965a
                if (r1 == 0) goto L9c
                float r1 = r2.f62966a
                r6.b(r1)
                Gj.l r1 = new Gj.l
                r2 = 1
                r1.<init>(r6, r2)
                r11.f19337d = r4
                r11.f19334a = r4
                r11.f19335b = r4
                r11.f19336c = r3
                long r7 = r12.f59531a
                java.lang.Object r12 = O.S.g(r5, r7, r1, r11)
                if (r12 != r0) goto L92
            L91:
                return r0
            L92:
                Sb.A4$a$a r12 = new Sb.A4$a$a
                r12.<init>(r6, r4)
                Nj.G r11 = r11.f19339f
                Nj.C1699g.c(r11, r4, r4, r12, r3)
            L9c:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: Sb.A4.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public A4(C1768p<Object> c1768p, Nj.G g10, C2248n4 c2248n4) {
        this.f19331a = c1768p;
        this.f19332b = g10;
        this.f19333c = c2248n4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Object objB = C1755i0.b(e10, new a(this.f19331a, this.f19332b, this.f19333c, null), continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }
}
