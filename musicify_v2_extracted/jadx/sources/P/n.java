package P;

import Gj.p;
import I.C1247k;
import I.C1250l0;
import I.C1253n;
import I.C1269v0;
import I.InterfaceC1274y;
import K.C1522a;
import O.i1;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C;
import p020ai.r;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f15243a = BR.sidePadding;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(final i1.a aVar, final float f10, C1253n c1253n, InterfaceC1274y interfaceC1274y, final C1522a c1522a, p150gi.c cVar) {
        l lVar;
        C c10;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f15236e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f15236e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(cVar);
            }
        } else {
            lVar = new l(cVar);
        }
        Object obj = lVar.f15235d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f15236e;
        if (i11 == 0) {
            r.b(obj);
            final C c11 = new C();
            boolean z10 = ((Number) c1253n.d()).floatValue() == 0.0f;
            p308oi.l lVar2 = new p308oi.l() { // from class: P.j
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    C1247k c1247k = (C1247k) obj2;
                    float fAbs = Math.abs(((Number) c1247k.f6784e.getValue()).floatValue());
                    float f11 = f10;
                    float fAbs2 = Math.abs(f11);
                    C c12 = c11;
                    C0 c13 = c1247k.f6784e;
                    i1.a aVar3 = aVar;
                    C1522a c1522a2 = c1522a;
                    if (fAbs >= fAbs2) {
                        float fD = n.d(((Number) c13.getValue()).floatValue(), f11);
                        n.c(c1247k, aVar3, c1522a2, fD - c12.f62966a);
                        c1247k.a();
                        c12.f62966a = fD;
                    } else {
                        n.c(c1247k, aVar3, c1522a2, ((Number) c13.getValue()).floatValue() - c12.f62966a);
                        c12.f62966a = ((Number) c13.getValue()).floatValue();
                    }
                    return Unit.f62964a;
                }
            };
            lVar.f15233b = c1253n;
            lVar.f15234c = c11;
            lVar.f15232a = f10;
            lVar.f15236e = 1;
            if (C1269v0.d(c1253n, interfaceC1274y, !z10, lVar2, lVar) == aVar2) {
                return aVar2;
            }
            c10 = c11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = lVar.f15232a;
            c10 = lVar.f15234c;
            c1253n = lVar.f15233b;
            r.b(obj);
        }
        return new a(new Float(f10 - c10.f62966a), c1253n);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(final i1.a aVar, float f10, final float f11, C1253n c1253n, C1250l0 c1250l0, final p308oi.l lVar, p150gi.c cVar) {
        m mVar;
        C c10;
        C1253n c1253n2;
        float f12;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f15242f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f15242f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(cVar);
            }
        } else {
            mVar = new m(cVar);
        }
        m mVar2 = mVar;
        Object obj = mVar2.f15241e;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar2.f15242f;
        if (i11 == 0) {
            r.b(obj);
            final C c11 = new C();
            float fFloatValue = ((Number) c1253n.d()).floatValue();
            Float f13 = new Float(f10);
            boolean z10 = ((Number) c1253n.d()).floatValue() == 0.0f;
            p308oi.l lVar2 = new p308oi.l() { // from class: P.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    float fC;
                    i1.a aVar3 = aVar;
                    C1247k c1247k = (C1247k) obj2;
                    float fD = n.d(((Number) c1247k.f6784e.getValue()).floatValue(), f11);
                    C c12 = c11;
                    float f14 = fD - c12.f62966a;
                    try {
                        fC = aVar3.c(f14);
                    } catch (CancellationException unused) {
                        c1247k.a();
                        fC = 0.0f;
                    }
                    lVar.invoke(Float.valueOf(fC));
                    if (Math.abs(f14 - fC) > 0.5f || fD != ((Number) c1247k.f6784e.getValue()).floatValue()) {
                        c1247k.a();
                    }
                    c12.f62966a += fC;
                    return Unit.f62964a;
                }
            };
            mVar2.f15239c = c1253n;
            mVar2.f15240d = c11;
            mVar2.f15237a = f10;
            mVar2.f15238b = fFloatValue;
            mVar2.f15242f = 1;
            if (C1269v0.e(c1253n, f13, c1250l0, !z10, lVar2, mVar2) == aVar2) {
                return aVar2;
            }
            c10 = c11;
            c1253n2 = c1253n;
            f12 = fFloatValue;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = mVar2.f15238b;
            f10 = mVar2.f15237a;
            c10 = mVar2.f15240d;
            c1253n2 = mVar2.f15239c;
            r.b(obj);
        }
        return new a(new Float(f10 - c10.f62966a), p.e(c1253n2, 0.0f, d(((Number) c1253n2.d()).floatValue(), f12), 29));
    }

    public static final void c(C1247k c1247k, i1.a aVar, C1522a c1522a, float f10) {
        float fC;
        try {
            fC = aVar.c(f10);
        } catch (CancellationException unused) {
            c1247k.a();
            fC = 0.0f;
        }
        c1522a.invoke(Float.valueOf(fC));
        if (Math.abs(f10 - fC) > 0.5f) {
            c1247k.a();
        }
    }

    public static final float d(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (f11 <= 0.0f ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }
}
