package p170I;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p022B0.C0212c;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2069O {

    /* JADX INFO: renamed from: a */
    public final C0212c<a<?, ?>> f6703a = new C0212c<>(0, new a[16]);

    /* JADX INFO: renamed from: b */
    public final C25512C0 f6704b = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: c */
    public long f6705c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f6706d = C0558f.m1093h(Boolean.TRUE);

    /* JADX INFO: renamed from: I.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a<T, V extends AbstractC2146s> implements InterfaceC25516D1<T> {

        /* JADX INFO: renamed from: a */
        public Number f6707a;

        /* JADX INFO: renamed from: b */
        public Number f6708b;

        /* JADX INFO: renamed from: c */
        public final C2079T0 f6709c;

        /* JADX INFO: renamed from: d */
        public final C25512C0 f6710d;

        /* JADX INFO: renamed from: e */
        public InterfaceC2125l<T> f6711e;

        /* JADX INFO: renamed from: f */
        public C2159w0<T, V> f6712f;

        /* JADX INFO: renamed from: g */
        public boolean f6713g;

        /* JADX INFO: renamed from: h */
        public boolean f6714h;

        /* JADX INFO: renamed from: j */
        public long f6715j;

        public a(Number number, Number number2, C2079T0 c2079t0, C2065M c2065m) {
            this.f6707a = number;
            this.f6708b = number2;
            this.f6709c = c2079t0;
            this.f6710d = C0558f.m1093h(number);
            this.f6711e = c2065m;
            this.f6712f = new C2159w0<>(c2065m, c2079t0, this.f6707a, this.f6708b, null);
        }

        @Override // p984z0.InterfaceC25516D1
        public final T getValue() {
            return this.f6710d.getValue();
        }
    }

    /* JADX INFO: renamed from: I.O$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", m24904f = "InfiniteTransition.kt", m24905l = {172, C13449BR.imageWidth}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19961C f6717a;

        /* JADX INFO: renamed from: b */
        public int f6718b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f6719c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<InterfaceC25516D1<Long>> f6720d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2069O f6721e;

        /* JADX INFO: renamed from: I.O$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", m24904f = "InfiniteTransition.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Float, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ float f6722a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f6722a = ((Number) obj).floatValue();
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Float f10, Continuation<? super Boolean> continuation) {
                return ((a) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Boolean.valueOf(this.f6722a > 0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC25623t0<InterfaceC25516D1<Long>> interfaceC25623t0, C2069O c2069o, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6720d = interfaceC25623t0;
            this.f6721e = c2069o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f6720d, this.f6721e, continuation);
            bVar.f6719c = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r7.f6718b
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L2a
                if (r1 == r2) goto L1f
                if (r1 != r3) goto L17
                kotlin.jvm.internal.C r1 = r7.f6717a
                java.lang.Object r4 = r7.f6719c
                Nj.G r4 = (p292Nj.InterfaceC4052G) r4
                ai.C8541r.m11034b(r8)
                r8 = r4
                goto L3a
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                kotlin.jvm.internal.C r1 = r7.f6717a
                java.lang.Object r4 = r7.f6719c
                Nj.G r4 = (p292Nj.InterfaceC4052G) r4
                ai.C8541r.m11034b(r8)
                r8 = r4
                goto L50
            L2a:
                ai.C8541r.m11034b(r8)
                java.lang.Object r8 = r7.f6719c
                Nj.G r8 = (p292Nj.InterfaceC4052G) r8
                kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f64584a = r4
            L3a:
                I.P r4 = new I.P
                z0.t0<z0.D1<java.lang.Long>> r5 = r7.f6720d
                I.O r6 = r7.f6721e
                r4.<init>()
                r7.f6719c = r8
                r7.f6717a = r1
                r7.f6718b = r2
                java.lang.Object r4 = p170I.C2063L.m3416a(r4, r7)
                if (r4 != r0) goto L50
                goto L73
            L50:
                float r4 = r1.f64584a
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L3a
                I.Q r4 = new I.Q
                r5 = 0
                r4.<init>(r8, r5)
                Qj.m0 r4 = p048C4.C0558f.m1097l(r4)
                I.O$b$a r5 = new I.O$b$a
                r6 = 0
                r5.<init>(r3, r6)
                r7.f6719c = r8
                r7.f6717a = r1
                r7.f6718b = r3
                java.lang.Object r4 = com.apple.android.music.library3.C12947Q0.m16693w(r4, r5, r7)
                if (r4 != r0) goto L3a
            L73:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p170I.C2069O.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m3417a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-318043801);
        int i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            if (((Boolean) this.f6706d.getValue()).booleanValue() || ((Boolean) this.f6704b.getValue()).booleanValue()) {
                c25613qMo31819i.mo31810P(-144841960);
                boolean zMo31797C = c25613qMo31819i.mo31797C(this);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new b(interfaceC25623t0, this, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31754g(this, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31810P(-151918981);
            }
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2067N(i10, 0, this);
        }
    }
}
