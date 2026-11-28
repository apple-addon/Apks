package Qj;

import H.C1151a;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16243a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {BR.hideSeparator, BR.hideTitle, BR.highlighted, BR.hometown, BR.horizontalMarginOverride}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<? super s0>, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f16245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ int f16246c;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super s0> interfaceC1833h, Integer num, Continuation<? super Unit> continuation) {
            int iIntValue = num.intValue();
            a aVar = w0.this.new a(continuation);
            aVar.f16245b = interfaceC1833h;
            aVar.f16246c = iIntValue;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0067 A[PHI: r1
          0x0067: PHI (r1v3 Qj.h) = (r1v2 Qj.h), (r1v6 Qj.h) binds: [B:25:0x0064, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L32;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f16244a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                Qj.w0 r7 = Qj.w0.this
                if (r1 == 0) goto L36
                if (r1 == r6) goto L32
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L26
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L32
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L20:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L7a
            L26:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L67
            L2c:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L57
            L32:
                p020ai.r.b(r11)
                goto L88
            L36:
                p020ai.r.b(r11)
                Qj.h r1 = r10.f16245b
                int r11 = r10.f16246c
                if (r11 <= 0) goto L4a
                Qj.s0 r11 = Qj.s0.START
                r10.f16244a = r6
                java.lang.Object r10 = r1.emit(r11, r10)
                if (r10 != r0) goto L88
                goto L87
            L4a:
                long r8 = r7.f16243a
                r10.f16245b = r1
                r10.f16244a = r5
                java.lang.Object r11 = Nj.S.b(r8, r10)
                if (r11 != r0) goto L57
                goto L87
            L57:
                r7.getClass()
                Qj.s0 r11 = Qj.s0.STOP
                r10.f16245b = r1
                r10.f16244a = r4
                java.lang.Object r11 = r1.emit(r11, r10)
                if (r11 != r0) goto L67
                goto L87
            L67:
                r7.getClass()
                r10.f16245b = r1
                r10.f16244a = r3
                r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.Object r11 = Nj.S.b(r3, r10)
                if (r11 != r0) goto L7a
                goto L87
            L7a:
                Qj.s0 r11 = Qj.s0.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r10.f16245b = r3
                r10.f16244a = r2
                java.lang.Object r10 = r1.emit(r11, r10)
                if (r10 != r0) goto L88
            L87:
                return r0
            L88:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: Qj.w0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<s0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16248a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f16248a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(s0 s0Var, Continuation<? super Boolean> continuation) {
            return ((b) create(s0Var, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(((s0) this.f16248a) != s0.START);
        }
    }

    public w0(long j10) {
        this.f16243a = j10;
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
    }

    @Override // Qj.u0
    public final InterfaceC1832g<s0> b(x0<Integer> x0Var) {
        return Q0.o(new F(Q0.H(x0Var, new a(null)), new b(2, null)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w0) {
            return this.f16243a == ((w0) obj).f16243a;
        }
        return false;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return Long.hashCode(Long.MAX_VALUE) + (Long.hashCode(this.f16243a) * 31);
    }

    public final String toString() {
        p064ci.b bVar = new p064ci.b(2);
        long j10 = this.f16243a;
        if (j10 > 0) {
            bVar.add("stopTimeout=" + j10 + "ms");
        }
        return C1151a.f(new StringBuilder("SharingStarted.WhileSubscribed("), p042bi.v.j0(Bd.c.d(bVar), null, null, null, null, 63), ')');
    }
}
