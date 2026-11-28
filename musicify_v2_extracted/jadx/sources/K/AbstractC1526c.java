package K;

import Nj.C1699g;
import Nj.InterfaceC1688a0;
import Nj.InterfaceC1721r0;
import Uj.C2505d;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.C5573l;
import p291o1.C5574l0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5569j;
import p291o1.InterfaceC5572k0;
import p312p1.C5675o0;
import p447w1.C6546a;
import p447w1.C6557l;
import p447w1.C6561p;

/* JADX INFO: renamed from: K.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1526c extends AbstractC5575m implements p291o1.D0, p133g1.f, p291o1.G0, p291o1.L0, InterfaceC5565h, InterfaceC5572k0, p112f1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final b f9582n0 = new b();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Q.k f9583Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public I0 f9584T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f9585U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f9586V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public C6557l f9587W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f9588X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p308oi.a<Unit> f9589Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final C1545l0 f9590Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public I0 f9591a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p173i1.O f9592b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public InterfaceC5569j f9593c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Q.m.b f9594d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Q.g f9595e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final F.E<Q.m.b> f9596f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f9597g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Q.m.b f9598h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Q.k f9599i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f9600j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public a f9601k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Nj.J0 f9602l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f9603m0;

    /* JADX INFO: renamed from: K.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1526c f9604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p112f1.c f9605b;

        public a(AbstractC1526c abstractC1526c) {
            this.f9604a = abstractC1526c;
        }

        public final void a() {
            if (this.f9605b != null) {
                this.f9605b = null;
                this.f9604a.y2(true);
            }
        }
    }

    /* JADX INFO: renamed from: K.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: K.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class C0081c extends C5267k implements p308oi.l<Boolean, Unit> {
        /* JADX WARN: Code duplicated, block: B:19:0x0064 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:0: B:10:0x0026->B:20:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x0069 A[EDGE_INSN: B:28:0x0069->B:21:0x0069 BREAK  A[LOOP:0: B:10:0x0026->B:20:0x0066], SYNTHETIC] */
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            AbstractC1526c abstractC1526c = (AbstractC1526c) this.receiver;
            if (zBooleanValue) {
                abstractC1526c.B2();
            } else {
                Q.k kVar = abstractC1526c.f9583Q;
                F.E<Q.m.b> e10 = abstractC1526c.f9596f0;
                if (kVar != null) {
                    Object[] objArr = e10.f3665c;
                    long[] jArr = e10.f3663a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i10 != length) {
                                    break;
                                    break;
                                }
                                i10++;
                            } else {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        C1699g.c(abstractC1526c.f2(), null, null, new C1534g(abstractC1526c, (Q.m.b) objArr[(i10 << 3) + i12], null), 3);
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 != 8) {
                                    break;
                                }
                                if (i10 != length) {
                                    break;
                                }
                                i10++;
                            }
                        }
                    }
                    Q.m.b bVar = abstractC1526c.f9598h0;
                    if (bVar != null) {
                        C1699g.c(abstractC1526c.f2(), null, null, new C1536h(abstractC1526c, bVar, null), 3);
                    }
                }
                e10.c();
                abstractC1526c.f9598h0 = null;
                abstractC1526c.C2();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: K.c$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", l = {1726}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.a f9608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1688a0 f9609d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Q.k kVar, Q.m.a aVar, InterfaceC1688a0 interfaceC1688a0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9607b = kVar;
            this.f9608c = aVar;
            this.f9609d = interfaceC1688a0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f9607b, this.f9608c, this.f9609d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9606a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f9606a = 1;
                if (this.f9607b.b(this.f9608c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            InterfaceC1688a0 interfaceC1688a0 = this.f9609d;
            if (interfaceC1688a0 != null) {
                interfaceC1688a0.dispose();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: K.c$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1", f = "Clickable.kt", l = {1669, 1674, 1675}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q.m.c f9610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f9612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f9613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Q.k f9614e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Nj.J0 j10, long j11, Q.k kVar, Continuation continuation) {
            super(2, continuation);
            this.f9612c = j10;
            this.f9613d = j11;
            this.f9614e = kVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f9612c, this.f9613d, this.f9614e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
        
            if (r2.b(r1, r7) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f9611b
                Q.k r2 = r7.f9614e
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L15
                p020ai.r.b(r8)
                goto L58
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                Q.m$c r1 = r7.f9610a
                p020ai.r.b(r8)
                goto L4c
            L23:
                p020ai.r.b(r8)
                goto L35
            L27:
                p020ai.r.b(r8)
                r7.f9611b = r5
                Nj.J0 r8 = r7.f9612c
                java.lang.Object r8 = r8.L(r7)
                if (r8 != r0) goto L35
                goto L57
            L35:
                Q.m$b r8 = new Q.m$b
                long r5 = r7.f9613d
                r8.<init>(r5)
                Q.m$c r1 = new Q.m$c
                r1.<init>(r8)
                r7.f9610a = r1
                r7.f9611b = r4
                java.lang.Object r8 = r2.b(r8, r7)
                if (r8 != r0) goto L4c
                goto L57
            L4c:
                r8 = 0
                r7.f9610a = r8
                r7.f9611b = r3
                java.lang.Object r7 = r2.b(r1, r7)
                if (r7 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: K.AbstractC1526c.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: K.c$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", l = {1686}, m = "invokeSuspend", v = 1)
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.k f9617c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Q.k kVar, Q.m.b bVar, Continuation continuation) {
            super(2, continuation);
            this.f9616b = bVar;
            this.f9617c = kVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f9617c, this.f9616b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9615a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.m.c cVar = new Q.m.c(this.f9616b);
                this.f9615a = 1;
                if (this.f9617c.b(cVar, this) == aVar) {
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

    /* JADX INFO: renamed from: K.c$g */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$1", f = "Clickable.kt", l = {1624, 1625}, m = "invokeSuspend", v = 1)
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f9621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AbstractC1526c f9622e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Q.k kVar, Q.m.b bVar, boolean z10, AbstractC1526c abstractC1526c, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f9619b = kVar;
            this.f9620c = bVar;
            this.f9621d = z10;
            this.f9622e = abstractC1526c;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f9619b, this.f9620c, this.f9621d, this.f9622e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r7.f9619b.b(r2, r7) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f9618a
                Q.m$b r2 = r7.f9620c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r8)
                goto L37
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                p020ai.r.b(r8)
                goto L2c
            L1e:
                p020ai.r.b(r8)
                long r5 = K.W.f9555a
                r7.f9618a = r4
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L2c
                goto L36
            L2c:
                r7.f9618a = r3
                Q.k r8 = r7.f9619b
                java.lang.Object r8 = r8.b(r2, r7)
                if (r8 != r0) goto L37
            L36:
                return r0
            L37:
                boolean r8 = r7.f9621d
                K.c r7 = r7.f9622e
                if (r8 == 0) goto L40
                r7.f9598h0 = r2
                goto L42
            L40:
                r7.f9594d0 = r2
            L42:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: K.AbstractC1526c.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: K.c$h */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", l = {1638}, m = "invokeSuspend", v = 1)
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9625c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Q.k kVar, Q.m.b bVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f9624b = kVar;
            this.f9625c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f9624b, this.f9625c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9623a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f9623a = 1;
                if (this.f9624b.b(this.f9625c, this) == aVar) {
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

    /* JADX INFO: renamed from: K.c$i */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", l = {1548}, m = "invokeSuspend", v = 1)
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9626a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9628c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Q.m.b bVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f9628c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC1526c.this.new i(this.f9628c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9626a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.k kVar = AbstractC1526c.this.f9583Q;
                if (kVar != null) {
                    this.f9626a = 1;
                    if (kVar.b(this.f9628c, this) == aVar) {
                        return aVar;
                    }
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

    /* JADX INFO: renamed from: K.c$j */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2", f = "Clickable.kt", l = {1559}, m = "invokeSuspend", v = 1)
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9629a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9631c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Q.m.b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f9631c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC1526c.this.new j(this.f9631c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9629a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Q.k kVar = AbstractC1526c.this.f9583Q;
                if (kVar != null) {
                    Q.m.c cVar = new Q.m.c(this.f9631c);
                    this.f9629a = 1;
                    if (kVar.b(cVar, this) == aVar) {
                        return aVar;
                    }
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

    /* JADX INFO: renamed from: K.c$k */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC1526c.this.new k(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            AbstractC1526c abstractC1526c = AbstractC1526c.this;
            if (abstractC1526c.f9595e0 == null) {
                Q.g gVar = new Q.g();
                Q.k kVar = abstractC1526c.f9583Q;
                if (kVar != null) {
                    C1699g.c(abstractC1526c.f2(), null, null, new C1528d(kVar, gVar, null), 3);
                }
                abstractC1526c.f9595e0 = gVar;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: K.c$l */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC1526c.this.new l(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            AbstractC1526c abstractC1526c = AbstractC1526c.this;
            Q.g gVar = abstractC1526c.f9595e0;
            if (gVar != null) {
                Q.h hVar = new Q.h(gVar);
                Q.k kVar = abstractC1526c.f9583Q;
                if (kVar != null) {
                    C1699g.c(abstractC1526c.f2(), null, null, new C1530e(kVar, hVar, null), 3);
                }
                abstractC1526c.f9595e0 = null;
            }
            return Unit.f62964a;
        }
    }

    public AbstractC1526c() {
        throw null;
    }

    public AbstractC1526c(Q.k kVar, I0 i10, boolean z10, boolean z11, String str, C6557l c6557l, p308oi.a aVar) {
        this.f9583Q = kVar;
        this.f9584T = i10;
        this.f9585U = z10;
        this.f9586V = str;
        this.f9587W = c6557l;
        this.f9588X = z11;
        this.f9589Y = aVar;
        this.f9590Z = new C1545l0(kVar, 0, new C0081c(1, this, AbstractC1526c.class, "onFocusChange", "onFocusChange(Z)V", 0));
        int i11 = F.r.f3668a;
        this.f9596f0 = new F.E<>(6);
        this.f9597g0 = 0L;
        Q.k kVar2 = this.f9583Q;
        this.f9599i0 = kVar2;
        this.f9600j0 = kVar2 == null;
        this.f9603m0 = f9582n0;
    }

    public final void A2(long j10, boolean z10) {
        Q.k kVar = this.f9583Q;
        if (kVar != null) {
            Q.m.b bVar = new Q.m.b(j10);
            if (w2()) {
                this.f9602l0 = C1699g.c(f2(), null, null, new g(kVar, bVar, z10, this, null), 3);
                return;
            }
            if (z10) {
                this.f9598h0 = bVar;
            } else {
                this.f9594d0 = bVar;
            }
            C1699g.c(f2(), null, null, new h(kVar, bVar, null), 3);
        }
    }

    public final void B2() {
        if (this.f9593c0 != null) {
            return;
        }
        I0 i10 = this.f9585U ? this.f9591a0 : this.f9584T;
        if (i10 != null) {
            if (this.f9583Q == null) {
                this.f9583Q = new Q.l();
            }
            this.f9590Z.w2(this.f9583Q);
            Q.k kVar = this.f9583Q;
            kotlin.jvm.internal.l.d(kVar);
            InterfaceC5569j interfaceC5569jA = i10.a(kVar);
            r2(interfaceC5569jA);
            this.f9593c0 = interfaceC5569jA;
        }
    }

    @Override // p112f1.d
    public final void C1() {
        a aVar = this.f9601k0;
        if (aVar != null) {
            aVar.a();
        }
    }

    public abstract boolean D2(KeyEvent keyEvent);

    public abstract void E2(KeyEvent keyEvent);

    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    public final void F2(Q.k kVar, I0 i10, boolean z10, boolean z11, String str, C6557l c6557l, p308oi.a<Unit> aVar) {
        boolean z12;
        boolean z13;
        InterfaceC5569j interfaceC5569j;
        if (kotlin.jvm.internal.l.c(this.f9599i0, kVar)) {
            z12 = false;
        } else {
            x2();
            this.f9599i0 = kVar;
            this.f9583Q = kVar;
            z12 = true;
        }
        if (!kotlin.jvm.internal.l.c(this.f9584T, i10)) {
            this.f9584T = i10;
            z12 = true;
        }
        if (this.f9585U != z10) {
            this.f9585U = z10;
            if (z10) {
                u0();
            }
            z12 = true;
        }
        boolean z14 = this.f9588X;
        C1545l0 c1545l0 = this.f9590Z;
        if (z14 != z11) {
            if (z11) {
                r2(c1545l0);
            } else {
                s2(c1545l0);
                x2();
            }
            C5571k.g(this).Q();
            this.f9588X = z11;
        }
        if (!kotlin.jvm.internal.l.c(this.f9586V, str)) {
            this.f9586V = str;
            C5571k.g(this).Q();
        }
        if (!kotlin.jvm.internal.l.c(this.f9587W, c6557l)) {
            this.f9587W = c6557l;
            C5571k.g(this).Q();
        }
        this.f9589Y = aVar;
        boolean z15 = this.f9600j0;
        Q.k kVar2 = this.f9599i0;
        if (z15 != (kVar2 == null)) {
            boolean z16 = kVar2 == null;
            this.f9600j0 = z16;
            z13 = (z16 || this.f9593c0 != null) ? z12 : true;
        }
        if (z13 && ((interfaceC5569j = this.f9593c0) != null || !this.f9600j0)) {
            if (interfaceC5569j != null) {
                s2(interfaceC5569j);
            }
            this.f9593c0 = null;
            B2();
        }
        c1545l0.w2(this.f9583Q);
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l10) {
        C6557l c6557l = this.f9587W;
        if (c6557l != null) {
            p447w1.H.n(l10, c6557l.f80145a);
        }
        String str = this.f9586V;
        C1524b c1524b = new C1524b(this, 0);
        p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
        l10.d(C6561p.f80154b, new C6546a(str, c1524b));
        if (this.f9588X) {
            this.f9590Z.I0(l10);
        } else {
            p447w1.H.a(l10);
        }
        u2(l10);
    }

    @Override // p133g1.f
    public final boolean O0(KeyEvent keyEvent) {
        return false;
    }

    @Override // p112f1.d
    public final void V0(p112f1.a aVar, EnumC5059p enumC5059p) {
        B2();
        if (!this.f9588X) {
            return;
        }
        if (this.f9601k0 == null) {
            this.f9601k0 = new a(this);
        }
        a aVar2 = this.f9601k0;
        if (aVar2 == null) {
            return;
        }
        p308oi.a<Unit> aVar3 = this.f9589Y;
        EnumC5059p enumC5059p2 = EnumC5059p.Main;
        ArrayList arrayList = aVar.f57472a;
        int i10 = 0;
        if (enumC5059p != enumC5059p2) {
            if (enumC5059p != EnumC5059p.Final || aVar2.f9605b == null) {
                return;
            }
            int size = arrayList.size();
            while (i10 < size) {
                p112f1.c cVar = (p112f1.c) arrayList.get(i10);
                if (cVar.f57484i && !cVar.equals(aVar2.f9605b)) {
                    aVar2.a();
                    return;
                }
                i10++;
            }
            return;
        }
        p112f1.c cVar2 = aVar2.f9605b;
        AbstractC1526c abstractC1526c = aVar2.f9604a;
        if (cVar2 == null) {
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                p112f1.c cVar3 = (p112f1.c) arrayList.get(i11);
                if (!cVar3.f57483h && cVar3.f57479d) {
                    p112f1.c cVar4 = (p112f1.c) arrayList.get(0);
                    aVar2.f9605b = cVar4;
                    abstractC1526c.A2(cVar4.f57478c, true);
                    cVar4.f57484i = true;
                    return;
                }
            }
            return;
        }
        int size3 = arrayList.size();
        int i12 = 0;
        while (true) {
            long j10 = cVar2.f57478c;
            if (i12 >= size3) {
                int size4 = arrayList.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    p112f1.c cVar5 = (p112f1.c) arrayList.get(i13);
                    if (cVar5.f57484i || !cVar5.f57483h || cVar5.f57479d) {
                        int size5 = arrayList.size();
                        while (i10 < size5) {
                            if (((p112f1.c) arrayList.get(i10)).f57484i) {
                                aVar2.a();
                                return;
                            }
                            i10++;
                        }
                        return;
                    }
                }
                ((p112f1.c) arrayList.get(0)).f57484i = true;
                abstractC1526c.z2(j10, true);
                aVar3.invoke();
                aVar2.f9605b = null;
                return;
            }
            p112f1.c cVar6 = (p112f1.c) arrayList.get(i12);
            if (cVar6.f57483h && cVar6.f57479d) {
                if (Math.abs(U0.c.c(U0.c.e(((p112f1.c) arrayList.get(0)).f57478c, j10))) > ((p312p1.p1) C5567i.a(abstractC1526c, C5675o0.f67976s)).g()) {
                    aVar2.a();
                    return;
                }
                return;
            }
            i12++;
        }
    }

    @Override // p291o1.G0
    public final boolean X1() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[RETURN] */
    @Override // p133g1.f
    public final boolean g1(KeyEvent keyEvent) {
        boolean z10;
        B2();
        long jI = p133g1.c.i(keyEvent);
        boolean z11 = this.f9588X;
        F.E<Q.m.b> e10 = this.f9596f0;
        if (z11 && p133g1.c.j(keyEvent) == 2 && U.f(keyEvent)) {
            if (e10.a(jI)) {
                z10 = false;
            } else {
                Q.m.b bVar = new Q.m.b(this.f9597g0);
                e10.g(jI, bVar);
                if (this.f9583Q != null) {
                    C1699g.c(f2(), null, null, new i(bVar, null), 3);
                }
                z10 = true;
            }
            if (D2(keyEvent) || z10) {
                return true;
            }
            return false;
        }
        if (this.f9588X && p133g1.c.j(keyEvent) == 1 && U.f(keyEvent)) {
            Q.m.b bVarF = e10.f(jI);
            if (bVarF != null) {
                if (this.f9583Q != null) {
                    C1699g.c(f2(), null, null, new j(bVarF, null), 3);
                }
                E2(keyEvent);
            }
            if (bVarF != null) {
                return true;
            }
        }
        return false;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        u0();
        if (!this.f9600j0) {
            B2();
        }
        if (this.f9588X) {
            r2(this.f9590Z);
        }
    }

    @Override // O0.i.c
    public final void k2() {
        x2();
        if (this.f9599i0 == null) {
            this.f9583Q = null;
        }
        InterfaceC5569j interfaceC5569j = this.f9593c0;
        if (interfaceC5569j != null) {
            s2(interfaceC5569j);
        }
        this.f9593c0 = null;
    }

    public void m1() {
        Q.g gVar;
        Q.k kVar = this.f9583Q;
        if (kVar != null && (gVar = this.f9595e0) != null) {
            kVar.a(new Q.h(gVar));
        }
        this.f9595e0 = null;
        p173i1.O o10 = this.f9592b0;
        if (o10 != null) {
            o10.m1();
        }
    }

    public void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        p173i1.T tV2;
        long j11 = ((j10 >> 33) << 32) | (((j10 << 32) >> 33) & 4294967295L);
        this.f9597g0 = (((long) Float.floatToRawIntBits((int) (j11 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L);
        B2();
        if (this.f9588X && enumC5059p == EnumC5059p.Main) {
            int i10 = c5058o.f59523f;
            if (i10 == 4) {
                C1699g.c(f2(), null, null, new k(null), 3);
            } else if (i10 == 5) {
                C1699g.c(f2(), null, null, new l(null), 3);
            }
        }
        if (this.f9592b0 == null && (tV2 = v2()) != null) {
            r2(tV2);
            this.f9592b0 = tV2;
        }
        p173i1.O o10 = this.f9592b0;
        if (o10 != null) {
            o10.p0(c5058o, enumC5059p, j10);
        }
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        if (this.f9585U) {
            C5574l0.a(this, new Ck.C(this, 1));
        }
    }

    public abstract p173i1.T v2();

    public final boolean w2() {
        kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
        R6.b.i(this, O.P0.f13831Q, new P(b10, 0));
        if (b10.f62965a) {
            return true;
        }
        int i10 = W.f9556b;
        ViewParent parent = C5573l.a(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    @Override // p291o1.L0
    public final Object x() {
        return this.f9603m0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void x2() {
        Q.k kVar = this.f9583Q;
        F.E<Q.m.b> e10 = this.f9596f0;
        if (kVar != null) {
            Q.m.b bVar = this.f9594d0;
            if (bVar != null) {
                kVar.a(new Q.m.a(bVar));
            }
            Q.m.b bVar2 = this.f9598h0;
            if (bVar2 != null) {
                kVar.a(new Q.m.a(bVar2));
            }
            Q.g gVar = this.f9595e0;
            if (gVar != null) {
                kVar.a(new Q.h(gVar));
            }
            Object[] objArr = e10.f3665c;
            long[] jArr = e10.f3663a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                kVar.a(new Q.m.a((Q.m.b) objArr[(i10 << 3) + i12]));
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        this.f9594d0 = null;
        this.f9598h0 = null;
        this.f9595e0 = null;
        e10.c();
    }

    public final void y2(boolean z10) {
        Q.k kVar = this.f9583Q;
        if (kVar != null) {
            Nj.J0 j10 = this.f9602l0;
            if (j10 == null || !j10.isActive()) {
                Q.m.b bVar = z10 ? this.f9598h0 : this.f9594d0;
                if (bVar != null) {
                    Q.m.a aVar = new Q.m.a(bVar);
                    InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) ((C2505d) f2()).f22923a.get(InterfaceC1721r0.a.f13653a);
                    C1699g.c(f2(), null, null, new d(kVar, aVar, interfaceC1721r0 != null ? interfaceC1721r0.G(new C1522a(kVar, 0, aVar)) : null, null), 3);
                }
            } else {
                Nj.J0 j11 = this.f9602l0;
                if (j11 != null) {
                    j11.a(null);
                }
            }
            if (z10) {
                this.f9598h0 = null;
            } else {
                this.f9594d0 = null;
            }
        }
    }

    public final void z2(long j10, boolean z10) {
        Q.k kVar = this.f9583Q;
        if (kVar != null) {
            Nj.J0 j11 = this.f9602l0;
            if (j11 == null || !j11.isActive()) {
                Q.m.b bVar = z10 ? this.f9598h0 : this.f9594d0;
                if (bVar != null) {
                    C1699g.c(f2(), null, null, new f(kVar, bVar, null), 3);
                }
            } else {
                j11.a(null);
                C1699g.c(f2(), null, null, new e(j11, j10, kVar, null), 3);
            }
            if (z10) {
                this.f9598h0 = null;
            } else {
                this.f9594d0 = null;
            }
        }
    }

    public void C2() {
    }

    public void u2(p447w1.L l10) {
    }
}
