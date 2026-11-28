package p410u0;

import O1.s;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f76366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f76367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76368c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", f = "PullRefresh.kt", l = {98}, m = "onPreFling-QWom1Mo", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f76369a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76371c;

        public a(c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f76369a = obj;
            this.f76371c |= Integer.MIN_VALUE;
            return k.this.F1(0L, this);
        }
    }

    public k(i iVar, j jVar, boolean z10) {
        this.f76366a = iVar;
        this.f76367b = jVar;
        this.f76368c = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p154h1.a
    public final Object F1(long j10, Continuation<? super s> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f76371c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f76371c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((c) continuation);
            }
        } else {
            aVar = new a((c) continuation);
        }
        Object objInvoke = aVar.f76369a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f76371c;
        if (i11 == 0) {
            r.b(objInvoke);
            Float f10 = new Float(s.c(j10));
            aVar.f76371c = 1;
            objInvoke = this.f76367b.invoke(f10, aVar);
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objInvoke);
        }
        return new s(Ji.e.b(0.0f, ((Number) objInvoke).floatValue()));
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        if (!this.f76368c || i10 != 1) {
            return 0L;
        }
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i11) >= 0.0f) {
            return 0L;
        }
        float fFloatValue = ((Number) this.f76366a.invoke(Float.valueOf(Float.intBitsToFloat(i11)))).floatValue();
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (!this.f76368c || i10 != 1) {
            return 0L;
        }
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) <= 0.0f) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((Number) this.f76366a.invoke(Float.valueOf(Float.intBitsToFloat(i11)))).floatValue())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
