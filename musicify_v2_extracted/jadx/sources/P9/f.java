package P9;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Qj.k0;
import Qj.o0;
import Qj.q0;
import Uj.C2505d;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f15333a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15334b = f.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f15335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2505d f15336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o0 f15337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o0 f15338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o0 f15339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o0 f15340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k0 f15341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k0 f15342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k0 f15343k;
    public static final k0 l;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.notifications.NotificationCenter$notify$1", f = "NotificationCenter.kt", l = {44, 49, 54, 59, 64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.f f15345b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.apple.android.music.viewmodel.f fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15345b = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15345b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
        
            return r0;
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
                int r1 = r7.f15344a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L23
                if (r1 == r6) goto L1e
                if (r1 == r5) goto L1e
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                goto L1e
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                p020ai.r.b(r8)
                goto Lad
            L23:
                p020ai.r.b(r8)
                com.apple.android.music.viewmodel.f r8 = r7.f15345b
                boolean r1 = r8 instanceof P9.e
                if (r1 == 0) goto L41
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.e r1 = (P9.e) r1
                com.apple.android.music.viewmodel.g r1 = r1.f15332a
                java.util.Objects.toString(r1)
                Qj.o0 r1 = P9.f.f15335c
                r7.f15344a = r6
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L41:
                boolean r1 = r8 instanceof P9.a
                if (r1 == 0) goto L5a
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.a r1 = (P9.a) r1
                com.apple.android.music.viewmodel.e r1 = r1.f15327a
                java.util.Objects.toString(r1)
                Qj.o0 r1 = P9.f.f15338f
                r7.f15344a = r5
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L5a:
                boolean r1 = r8 instanceof P9.d
                if (r1 == 0) goto L6e
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.d r1 = (P9.d) r1
                Qj.o0 r1 = P9.f.f15337e
                r7.f15344a = r4
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L6e:
                boolean r1 = r8 instanceof P9.b
                if (r1 == 0) goto L82
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.b r1 = (P9.b) r1
                Qj.o0 r1 = P9.f.f15339g
                r7.f15344a = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L82:
                boolean r1 = r8 instanceof P9.c
                if (r1 == 0) goto L96
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.c r1 = (P9.c) r1
                Qj.o0 r1 = P9.f.f15340h
                r7.f15344a = r2
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
            L95:
                return r0
            L96:
                java.lang.String r7 = P9.f.f15334b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Ignoring unknown event "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                int r7 = android.util.Log.w(r7, r8)
                Nj.K.c(r7)
            Lad:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: P9.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        o0 o0VarB = q0.b(0, 0, null, 6);
        f15335c = o0VarB;
        f15336d = H.a(ei.e.a.C0675a.c(Gj.p.c(), Y.f13596a));
        o0 o0VarB2 = q0.b(0, 0, null, 6);
        f15337e = o0VarB2;
        o0 o0VarB3 = q0.b(0, 0, null, 6);
        f15338f = o0VarB3;
        f15339g = q0.b(0, 0, null, 6);
        o0 o0VarB4 = q0.b(0, 0, null, 6);
        f15340h = o0VarB4;
        f15341i = Q0.e(o0VarB);
        f15342j = Q0.e(o0VarB3);
        f15343k = Q0.e(o0VarB2);
        l = Q0.e(o0VarB4);
    }

    public static final void a(com.apple.android.music.viewmodel.f fVar) {
        C1699g.c(f15336d, null, null, new a(fVar, null), 3);
    }

    public static final J0 b(G g10, l lVar) {
        return C1699g.c(g10, null, null, new g(lVar, null), 3);
    }
}
