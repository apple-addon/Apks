package p467x1;

import E1.M;
import F.B;
import F.C1104l;
import K.I;
import W.C2633c;
import p291o1.AbstractC5558d0;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B<a> f82767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f82768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f82769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f82770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f82771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f82772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f82773g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2633c.a f82775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I f82776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f82777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f82778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f82779f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f82780g = Long.MIN_VALUE;

        public a(int i10, C2633c.a aVar, I i11) {
            this.f82774a = i10;
            this.f82775b = aVar;
            this.f82776c = i11;
        }

        public final void a(long j10, long j11, long j12, long j13, float[] fArr) {
            e eVar;
            e eVar2;
            long j14 = f.this.f82772f;
            C2633c.a aVar = this.f82775b;
            AbstractC5558d0 abstractC5558d0E = C5571k.e(aVar, 2);
            E eG = C5571k.g(aVar);
            if (eG.h()) {
                C5554b0 c5554b0 = eG.f66494i0;
                if (c5554b0.f66678d != abstractC5558d0E) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32);
                    long j15 = abstractC5558d0E.f65021c;
                    AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
                    abstractC5558d0.getClass();
                    long jS = M.s(abstractC5558d0.H(abstractC5558d0E, jFloatToRawIntBits));
                    eVar = new e(jS, (4294967295L & ((long) (((int) (jS & 4294967295L)) + ((int) (j15 & 4294967295L))))) | (((long) (((int) (jS >> 32)) + ((int) (j15 >> 32)))) << 32), j12, j13, j14, fArr, aVar);
                } else {
                    eVar = new e(j10, j11, j12, j13, j14, fArr, aVar);
                }
                eVar2 = eVar;
            } else {
                eVar2 = null;
            }
            if (eVar2 == null) {
                return;
            }
            this.f82776c.invoke(eVar2);
        }

        public final void b() {
            f fVar = f.this;
            B<a> b10 = fVar.f82767a;
            int i10 = this.f82774a;
            a aVarG = b10.g(i10);
            if (aVarG != null) {
                if (aVarG.equals(this)) {
                    a aVar = this.f82777d;
                    this.f82777d = null;
                    if (aVar != null) {
                        int iD = b10.d(i10);
                        Object[] objArr = b10.f3641c;
                        Object obj = objArr[iD];
                        b10.f3640b[iD] = i10;
                        objArr[iD] = aVar;
                        return;
                    }
                    E eG = C5571k.g(this.f82775b.f14367a);
                    if (eG.f66492h) {
                        d rectManager = p291o1.I.a(eG).getRectManager();
                        rectManager.getClass();
                        rectManager.f82750a.c(eG.f66480b, false);
                        return;
                    }
                    return;
                }
                int iD2 = b10.d(i10);
                Object[] objArr2 = b10.f3641c;
                Object obj2 = objArr2[iD2];
                b10.f3640b[iD2] = i10;
                objArr2[iD2] = aVarG;
                while (true) {
                    a aVar2 = aVarG.f82777d;
                    if (aVar2 == null) {
                        break;
                    }
                    if (aVar2 == this) {
                        aVarG.f82777d = this.f82777d;
                        this.f82777d = null;
                        return;
                    }
                    aVarG = aVar2;
                }
            }
            a aVar3 = fVar.f82768b;
            if (aVar3 == this) {
                fVar.f82768b = aVar3.f82777d;
                this.f82777d = null;
                return;
            }
            a aVar4 = aVar3 != null ? aVar3.f82777d : null;
            while (true) {
                a aVar5 = aVar3;
                aVar3 = aVar4;
                if (aVar3 == null) {
                    return;
                }
                if (aVar3 == this) {
                    if (aVar5 != null) {
                        aVar5.f82777d = aVar3.f82777d;
                    }
                    this.f82777d = null;
                    return;
                }
                aVar4 = aVar3.f82777d;
            }
        }
    }

    public f() {
        B b10 = C1104l.f3644a;
        this.f82767a = new B<>();
        this.f82769c = -1L;
        this.f82770d = 0L;
        this.f82771e = 0L;
    }

    public final void a(a aVar, long j10, long j11, float[] fArr, long j12) {
        long j13 = aVar.f82780g;
        if (j12 - j13 > 0 || j13 == Long.MIN_VALUE) {
            aVar.f82780g = j12;
            aVar.a(aVar.f82778e, aVar.f82779f, j10, j11, fArr);
        }
    }
}
