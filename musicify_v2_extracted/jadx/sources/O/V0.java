package O;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f13901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13902b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", l = {977}, m = "onPostFling-RZ2iAVY", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f13904b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13906d;

        public a(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f13904b = obj;
            this.f13906d |= Integer.MIN_VALUE;
            return V0.this.z(0L, 0L, this);
        }
    }

    public V0(m1 m1Var, boolean z10) {
        this.f13901a = m1Var;
        this.f13902b = z10;
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (!this.f13902b) {
            return 0L;
        }
        m1 m1Var = this.f13901a;
        if (m1Var.f14090a.b()) {
            return 0L;
        }
        return m1Var.h(m1Var.d(m1Var.f14090a.e(m1Var.d(m1Var.g(j11)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super O1.s> continuation) throws Throwable {
        a aVar;
        long jD;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f13906d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13906d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((p150gi.c) continuation);
            }
        } else {
            aVar = new a((p150gi.c) continuation);
        }
        Object objA = aVar.f13904b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f13906d;
        if (i11 == 0) {
            p020ai.r.b(objA);
            jD = 0;
            if (this.f13902b) {
                m1 m1Var = this.f13901a;
                if (!m1Var.f14098i) {
                    aVar.f13903a = j11;
                    aVar.f13906d = 1;
                    objA = m1Var.a(j11, aVar);
                    if (objA == aVar2) {
                        return aVar2;
                    }
                }
                jD = O1.s.d(j11, jD);
            }
            return new O1.s(jD);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j11 = aVar.f13903a;
        p020ai.r.b(objA);
        jD = ((O1.s) objA).f14413a;
        jD = O1.s.d(j11, jD);
        return new O1.s(jD);
    }
}
