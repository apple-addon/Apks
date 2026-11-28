package I;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<a<?, ?>> f6638a = new B0.c<>(0, new a[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6639b = C4.f.h(Boolean.FALSE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6640c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f6641d = C4.f.h(Boolean.TRUE);

    /* JADX INFO: compiled from: MusicApp */
    public final class a<T, V extends AbstractC1262s> implements D1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Number f6642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Number f6643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T0 f6644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p506z0.C0 f6645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1249l<T> f6646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public C1271w0<T, V> f6647f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f6648g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f6649h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f6650j;

        public a(Number number, Number number2, T0 t9, M m10) {
            this.f6642a = number;
            this.f6643b = number2;
            this.f6644c = t9;
            this.f6645d = C4.f.h(number);
            this.f6646e = m10;
            this.f6647f = new C1271w0<>(m10, t9, this.f6642a, this.f6643b, null);
        }

        @Override // p506z0.D1
        public final T getValue() {
            return this.f6645d.getValue();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", l = {172, BR.imageWidth}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.C f6652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f6654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<D1<Long>> f6655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ O f6656e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<Float, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ float f6657a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f6657a = ((Number) obj).floatValue();
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Float f10, Continuation<? super Boolean> continuation) {
                return ((a) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return Boolean.valueOf(this.f6657a > 0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7000t0<D1<Long>> interfaceC7000t0, O o10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6655d = interfaceC7000t0;
            this.f6656e = o10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f6655d, this.f6656e, continuation);
            bVar.f6654c = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003a A[PHI: r1 r8
          0x003a: PHI (r1v3 kotlin.jvm.internal.C) = (r1v1 kotlin.jvm.internal.C), (r1v2 kotlin.jvm.internal.C), (r1v2 kotlin.jvm.internal.C), (r1v5 kotlin.jvm.internal.C) binds: [B:10:0x002a, B:15:0x0055, B:17:0x0071, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]
          0x003a: PHI (r8v4 Nj.G) = (r8v2 Nj.G), (r8v3 Nj.G), (r8v3 Nj.G), (r8v7 Nj.G) binds: [B:10:0x002a, B:15:0x0055, B:17:0x0071, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x0050 A[PHI: r1 r8
          0x0050: PHI (r1v2 kotlin.jvm.internal.C) = (r1v3 kotlin.jvm.internal.C), (r1v4 kotlin.jvm.internal.C) binds: [B:12:0x004d, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
          0x0050: PHI (r8v3 Nj.G) = (r8v4 Nj.G), (r8v5 Nj.G) binds: [B:12:0x004d, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x0057  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0055 -> B:11:0x003a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0071 -> B:11:0x003a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f6653b
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L2a
                if (r1 == r2) goto L1f
                if (r1 != r3) goto L17
                kotlin.jvm.internal.C r1 = r7.f6652a
                java.lang.Object r4 = r7.f6654c
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r8)
                r8 = r4
                goto L3a
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                kotlin.jvm.internal.C r1 = r7.f6652a
                java.lang.Object r4 = r7.f6654c
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r8)
                r8 = r4
                goto L50
            L2a:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f6654c
                Nj.G r8 = (Nj.G) r8
                kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f62966a = r4
            L3a:
                I.P r4 = new I.P
                z0.t0<z0.D1<java.lang.Long>> r5 = r7.f6655d
                I.O r6 = r7.f6656e
                r4.<init>()
                r7.f6654c = r8
                r7.f6652a = r1
                r7.f6653b = r2
                java.lang.Object r4 = I.L.a(r4, r7)
                if (r4 != r0) goto L50
                goto L73
            L50:
                float r4 = r1.f62966a
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L3a
                I.Q r4 = new I.Q
                r5 = 0
                r4.<init>(r8, r5)
                Qj.m0 r4 = C4.f.l(r4)
                I.O$b$a r5 = new I.O$b$a
                r6 = 0
                r5.<init>(r3, r6)
                r7.f6654c = r8
                r7.f6652a = r1
                r7.f6653b = r3
                java.lang.Object r4 = com.apple.android.music.library3.Q0.w(r4, r5, r7)
                if (r4 != r0) goto L3a
            L73:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: I.O.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-318043801);
        int i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(null);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            if (((Boolean) this.f6641d.getValue()).booleanValue() || ((Boolean) this.f6639b.getValue()).booleanValue()) {
                c6994qI.P(-144841960);
                boolean zC = c6994qI.C(this);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new b(interfaceC7000t0, this, null);
                    c6994qI.t(objA2);
                }
                p506z0.V.g(this, (p308oi.p) objA2, c6994qI);
            } else {
                c6994qI.P(-151918981);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(i10, 0, this);
        }
    }
}
