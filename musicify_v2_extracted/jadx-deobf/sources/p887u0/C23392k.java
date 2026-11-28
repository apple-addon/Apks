package p887u0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p210Ji.C2933e;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;

/* JADX INFO: renamed from: u0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23392k implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final C23390i f78112a;

    /* JADX INFO: renamed from: b */
    public final C23391j f78113b;

    /* JADX INFO: renamed from: c */
    public final boolean f78114c;

    /* JADX INFO: renamed from: u0.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", m24904f = "PullRefresh.kt", m24905l = {98}, m24906m = "onPreFling-QWom1Mo", m24907v = 1)
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f78115a;

        /* JADX INFO: renamed from: c */
        public int f78117c;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f78115a = obj;
            this.f78117c |= Integer.MIN_VALUE;
            return C23392k.this.mo25098F1(0L, this);
        }
    }

    public C23392k(C23390i c23390i, C23391j c23391j, boolean z10) {
        this.f78112a = c23390i;
        this.f78113b = c23391j;
        this.f78114c = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f78117c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f78117c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        Object objInvoke = aVar.f78115a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f78117c;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            Float f10 = new Float(C4305s.m6527c(j10));
            aVar.f78117c = 1;
            objInvoke = this.f78113b.invoke(f10, aVar);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objInvoke);
        }
        return new C4305s(C2933e.m4756b(0.0f, ((Number) objInvoke).floatValue()));
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        if (!this.f78114c || i10 != 1) {
            return 0L;
        }
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i11) >= 0.0f) {
            return 0L;
        }
        float fFloatValue = ((Number) this.f78112a.invoke(Float.valueOf(Float.intBitsToFloat(i11)))).floatValue();
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (!this.f78114c || i10 != 1) {
            return 0L;
        }
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) <= 0.0f) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((Number) this.f78112a.invoke(Float.valueOf(Float.intBitsToFloat(i11)))).floatValue())) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
