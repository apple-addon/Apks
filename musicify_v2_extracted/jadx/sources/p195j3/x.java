package p195j3;

import Nj.G;
import Qj.y0;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.E;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionWorkerKt$runSession$4", f = "SessionWorker.kt", l = {BR.isDarkArtwork}, m = "invokeSuspend", v = 1)
public final class x extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0 f60134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC5090j f60135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f60136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f60137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X2.p f60138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ G f60139h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F f60140j;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.glance.session.SessionWorkerKt$runSession$4$1", f = "SessionWorker.kt", l = {224, BR.isInUberHeader}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<U0.d, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f60142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC5090j f60143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ U0 f60144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ E f60145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ y0 f60146f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Context f60147g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ X2.p f60148h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ G f60149j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ F f60150k;
        public final /* synthetic */ G l;

        /* JADX INFO: renamed from: j3.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0716a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f60151a;

            static {
                int[] iArr = new int[U0.d.values().length];
                try {
                    iArr[U0.d.Idle.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[U0.d.ShutDown.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f60151a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC5090j abstractC5090j, U0 u9, E e10, y0 y0Var, Context context, X2.p pVar, G g10, F f10, G g11, Continuation continuation) {
            super(2, continuation);
            this.f60143c = abstractC5090j;
            this.f60144d = u9;
            this.f60145e = e10;
            this.f60146f = y0Var;
            this.f60147g = context;
            this.f60148h = pVar;
            this.f60149j = g10;
            this.f60150k = f10;
            this.l = g11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60143c, this.f60144d, this.f60145e, this.f60146f, this.f60147g, this.f60148h, this.f60149j, this.f60150k, this.l, continuation);
            aVar.f60142b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(U0.d dVar, Continuation<? super Unit> continuation) {
            return ((a) create(dVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
        
            if (kotlin.Unit.f62964a == r0) goto L27;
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
                int r1 = r11.f60141a
                kotlin.jvm.internal.E r2 = r11.f60145e
                z0.U0 r3 = r11.f60144d
                Qj.y0 r4 = r11.f60146f
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L23
                if (r1 == r6) goto L1f
                if (r1 != r5) goto L17
                p020ai.r.b(r12)
                goto L87
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                p020ai.r.b(r12)
                goto L67
            L23:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f60142b
                z0.U0$d r12 = (z0.U0.d) r12
                int[] r1 = j3.x.a.C0716a.f60151a
                int r12 = r12.ordinal()
                r12 = r1[r12]
                if (r12 == r6) goto L3e
                if (r12 == r5) goto L37
                goto L94
            L37:
                r12 = 0
                Nj.G r11 = r11.l
                Nj.H.d(r11, r12)
                goto L94
            L3e:
                long r7 = r3.f85929a
                long r9 = r2.f62968a
                int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r12 > 0) goto L52
                java.lang.Object r12 = r4.getValue()
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 != 0) goto L90
            L52:
                X2.p r12 = r11.f60148h
                X2.k r12 = r12.b()
                X2.p r12 = (X2.p) r12
                r11.f60141a = r6
                j3.j r1 = r11.f60143c
                android.content.Context r6 = r11.f60147g
                java.lang.Object r12 = r1.d(r6, r12, r11)
                if (r12 != r0) goto L67
                goto L86
            L67:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                java.lang.Object r1 = r4.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L90
                if (r12 == 0) goto L90
                java.lang.Boolean r12 = java.lang.Boolean.TRUE
                r11.f60141a = r5
                r4.setValue(r12)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                if (r12 != r0) goto L87
            L86:
                return r0
            L87:
                j3.F r12 = r11.f60150k
                long r0 = r12.f60010a
                j3.G r11 = r11.f60149j
                r11.n(r0)
            L90:
                long r11 = r3.f85929a
                r2.f62968a = r11
            L94:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: j3.x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(U0 u9, AbstractC5090j abstractC5090j, y0 y0Var, Context context, X2.p pVar, G g10, F f10, Continuation continuation) {
        super(2, continuation);
        this.f60134c = u9;
        this.f60135d = abstractC5090j;
        this.f60136e = y0Var;
        this.f60137f = context;
        this.f60138g = pVar;
        this.f60139h = g10;
        this.f60140j = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        x xVar = new x(this.f60134c, this.f60135d, this.f60136e, this.f60137f, this.f60138g, this.f60139h, this.f60140j, continuation);
        xVar.f60133b = obj;
        return xVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60132a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f60133b;
            E e10 = new E();
            U0 u9 = this.f60134c;
            e10.f62968a = u9.f85929a;
            a aVar2 = new a(this.f60135d, u9, e10, this.f60136e, this.f60137f, this.f60138g, this.f60139h, this.f60140j, g10, null);
            this.f60132a = 1;
            if (Q0.k(u9.f85949v, aVar2, this) == aVar) {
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
