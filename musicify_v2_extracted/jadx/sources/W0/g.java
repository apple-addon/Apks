package W0;

import J4.K0;
import J4.L0;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f24685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f24686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f24687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f24688d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final o f24689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o f24690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f24691g;

        public a(o oVar, o oVar2) {
            float[] fArrF;
            super(oVar2, oVar, oVar2, null);
            this.f24689e = oVar;
            this.f24690f = oVar2;
            q qVar = oVar2.f24705d;
            q qVar2 = oVar.f24705d;
            boolean zC = d.c(qVar2, qVar);
            float[] fArr = oVar.f24710i;
            float[] fArr2 = oVar2.f24711j;
            if (zC) {
                fArrF = d.f(fArr2, fArr);
            } else {
                float[] fArrA = qVar2.a();
                q qVar3 = oVar2.f24705d;
                float[] fArrA2 = qVar3.a();
                q qVar4 = j.f24694b;
                boolean zC2 = d.c(qVar2, qVar4);
                float[] fArr3 = W0.a.f24652b.f24653a;
                fArrF = d.f(d.c(qVar3, qVar4) ? fArr2 : d.e(d.f(d.b(fArr3, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), oVar2.f24710i)), zC2 ? fArr : d.f(d.b(fArr3, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr));
            }
            this.f24691g = fArrF;
        }

        @Override // W0.g
        public final long a(long j10) {
            float fH = C2558y.h(j10);
            float fG = C2558y.g(j10);
            float fE = C2558y.e(j10);
            float fD = C2558y.d(j10);
            L0 l10 = this.f24689e.f24716p;
            float fH2 = (float) l10.h(fH);
            float fH3 = (float) l10.h(fG);
            float fH4 = (float) l10.h(fE);
            float[] fArr = this.f24691g;
            float f10 = (fArr[6] * fH4) + (fArr[3] * fH3) + (fArr[0] * fH2);
            float f11 = (fArr[7] * fH4) + (fArr[4] * fH3) + (fArr[1] * fH2);
            float f12 = (fArr[8] * fH4) + (fArr[5] * fH3) + (fArr[2] * fH2);
            o oVar = this.f24690f;
            float fH5 = (float) oVar.f24713m.h(f10);
            K0 k10 = oVar.f24713m;
            return F3.m.b(fH5, (float) k10.h(f11), (float) k10.h(f12), fD, oVar);
        }
    }

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f24685a = cVar;
        this.f24686b = cVar2;
        this.f24687c = cVar3;
        this.f24688d = fArr;
    }

    public long a(long j10) {
        float fH = C2558y.h(j10);
        float fG = C2558y.g(j10);
        float fE = C2558y.e(j10);
        float fD = C2558y.d(j10);
        c cVar = this.f24686b;
        long jE = cVar.e(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fG2 = cVar.g(fH, fG, fE);
        float[] fArr = this.f24688d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fG2 *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        float f11 = fIntBitsToFloat2;
        return this.f24687c.h(f10, f11, fG2, fD, this.f24685a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i10) {
        float[] fArr;
        long j10 = cVar.f24660b;
        long j11 = b.f24654a;
        c cVarA = b.a(j10, j11) ? d.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f24660b, j11) ? d.a(cVar2) : cVar2;
        if (i10 == 3) {
            boolean zA = b.a(cVar.f24660b, j11);
            boolean zA2 = b.a(cVar2.f24660b, j11);
            if (!(zA && zA2) && (zA || zA2)) {
                cVar = zA ? cVar : cVar2;
                float[] fArrA = j.f24697e;
                q qVar = ((o) cVar).f24705d;
                float[] fArrA2 = zA ? qVar.a() : fArrA;
                fArrA = zA2 ? qVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
