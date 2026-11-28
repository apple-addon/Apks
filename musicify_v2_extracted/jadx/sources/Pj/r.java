package Pj;

import Nj.A;
import Nj.C1709l;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1721r0;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {BR.networkBadgeVisible}, m = "awaitClose")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t f15554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.a f15555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f15556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15557d;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15556c = obj;
            this.f15557d |= Integer.MIN_VALUE;
            return r.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f15558a;

        public b(C1709l c1709l) {
            this.f15558a = c1709l;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            Unit unit = Unit.f62964a;
            this.f15558a.resumeWith(unit);
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(t<?> tVar, p308oi.a<Unit> aVar, Continuation<? super Unit> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i10 = aVar2.f15557d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f15557d = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        Object obj = aVar2.f15556c;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar2.f15557d;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                if (aVar2.getContext().get(InterfaceC1721r0.a.f13653a) != tVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                aVar2.f15554a = tVar;
                aVar2.f15555b = aVar;
                aVar2.f15557d = 1;
                C1709l c1709l = new C1709l(1, W.c(aVar2));
                c1709l.s();
                tVar.D(new b(c1709l));
                if (c1709l.r() == aVar3) {
                    return aVar3;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = aVar2.f15555b;
                p020ai.r.b(obj);
            }
            aVar.invoke();
            return Unit.f62964a;
        } catch (Throwable th2) {
            aVar.invoke();
            throw th2;
        }
    }

    public static s b(G g10, int i10, p308oi.p pVar, int i11) {
        p108ei.f fVar = p108ei.f.f57341a;
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        Pj.a aVar = Pj.a.SUSPEND;
        I i12 = I.DEFAULT;
        s sVar = new s(A.b(g10, fVar), k.a(i10, 4, aVar));
        sVar.B0(i12, sVar, pVar);
        return sVar;
    }
}
