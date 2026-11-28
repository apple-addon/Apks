package p942x1;

import p089E1.C0953M;
import p108F.C1175B;
import p108F.C1217l;
import p212K.C2957I;
import p457W.C7318c;
import p786o1.AbstractC20995d0;
import p786o1.C20956E;
import p786o1.C20964I;
import p786o1.C20991b0;
import p786o1.C21008k;

/* JADX INFO: renamed from: x1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24856f {

    /* JADX INFO: renamed from: a */
    public final C1175B<a> f84615a;

    /* JADX INFO: renamed from: b */
    public a f84616b;

    /* JADX INFO: renamed from: c */
    public long f84617c;

    /* JADX INFO: renamed from: d */
    public long f84618d;

    /* JADX INFO: renamed from: e */
    public long f84619e;

    /* JADX INFO: renamed from: f */
    public long f84620f;

    /* JADX INFO: renamed from: g */
    public float[] f84621g;

    /* JADX INFO: renamed from: x1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final int f84622a;

        /* JADX INFO: renamed from: b */
        public final C7318c.a f84623b;

        /* JADX INFO: renamed from: c */
        public final C2957I f84624c;

        /* JADX INFO: renamed from: d */
        public a f84625d;

        /* JADX INFO: renamed from: e */
        public long f84626e;

        /* JADX INFO: renamed from: f */
        public long f84627f;

        /* JADX INFO: renamed from: g */
        public long f84628g = Long.MIN_VALUE;

        public a(int i10, C7318c.a aVar, C2957I c2957i) {
            this.f84622a = i10;
            this.f84623b = aVar;
            this.f84624c = c2957i;
        }

        /* JADX INFO: renamed from: a */
        public final void m30911a(long j10, long j11, long j12, long j13, float[] fArr) {
            C24855e c24855e;
            C24855e c24855e2;
            long j14 = C24856f.this.f84620f;
            C7318c.a aVar = this.f84623b;
            AbstractC20995d0 abstractC20995d0M27768e = C21008k.m27768e(aVar, 2);
            C20956E c20956eM27770g = C21008k.m27770g(aVar);
            if (c20956eM27770g.mo27015h()) {
                C20991b0 c20991b0 = c20956eM27770g.f68163i0;
                if (c20991b0.f68352d != abstractC20995d0M27768e) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32);
                    long j15 = abstractC20995d0M27768e.f66672c;
                    AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
                    abstractC20995d0.getClass();
                    long jM1678s = C0953M.m1678s(abstractC20995d0.mo26994H(abstractC20995d0M27768e, jFloatToRawIntBits));
                    c24855e = new C24855e(jM1678s, (4294967295L & ((long) (((int) (jM1678s & 4294967295L)) + ((int) (j15 & 4294967295L))))) | (((long) (((int) (jM1678s >> 32)) + ((int) (j15 >> 32)))) << 32), j12, j13, j14, fArr, aVar);
                } else {
                    c24855e = new C24855e(j10, j11, j12, j13, j14, fArr, aVar);
                }
                c24855e2 = c24855e;
            } else {
                c24855e2 = null;
            }
            if (c24855e2 == null) {
                return;
            }
            this.f84624c.invoke(c24855e2);
        }

        /* JADX INFO: renamed from: b */
        public final void m30912b() {
            C24856f c24856f = C24856f.this;
            C1175B<a> c1175b = c24856f.f84615a;
            int i10 = this.f84622a;
            a aVarM2000g = c1175b.m2000g(i10);
            if (aVarM2000g != null) {
                if (aVarM2000g.equals(this)) {
                    a aVar = this.f84625d;
                    this.f84625d = null;
                    if (aVar != null) {
                        int iM1997d = c1175b.m1997d(i10);
                        Object[] objArr = c1175b.f3651c;
                        Object obj = objArr[iM1997d];
                        c1175b.f3650b[iM1997d] = i10;
                        objArr[iM1997d] = aVar;
                        return;
                    }
                    C20956E c20956eM27770g = C21008k.m27770g(this.f84623b.f14549a);
                    if (c20956eM27770g.f68161h) {
                        C24854d rectManager = C20964I.m27619a(c20956eM27770g).getRectManager();
                        rectManager.getClass();
                        rectManager.f84598a.m30898c(c20956eM27770g.f68149b, false);
                        return;
                    }
                    return;
                }
                int iM1997d2 = c1175b.m1997d(i10);
                Object[] objArr2 = c1175b.f3651c;
                Object obj2 = objArr2[iM1997d2];
                c1175b.f3650b[iM1997d2] = i10;
                objArr2[iM1997d2] = aVarM2000g;
                while (true) {
                    a aVar2 = aVarM2000g.f84625d;
                    if (aVar2 == null) {
                        break;
                    }
                    if (aVar2 == this) {
                        aVarM2000g.f84625d = this.f84625d;
                        this.f84625d = null;
                        return;
                    }
                    aVarM2000g = aVar2;
                }
            }
            a aVar3 = c24856f.f84616b;
            if (aVar3 == this) {
                c24856f.f84616b = aVar3.f84625d;
                this.f84625d = null;
                return;
            }
            a aVar4 = aVar3 != null ? aVar3.f84625d : null;
            while (true) {
                a aVar5 = aVar3;
                aVar3 = aVar4;
                if (aVar3 == null) {
                    return;
                }
                if (aVar3 == this) {
                    if (aVar5 != null) {
                        aVar5.f84625d = aVar3.f84625d;
                    }
                    this.f84625d = null;
                    return;
                }
                aVar4 = aVar3.f84625d;
            }
        }
    }

    public C24856f() {
        C1175B c1175b = C1217l.f3654a;
        this.f84615a = new C1175B<>();
        this.f84617c = -1L;
        this.f84618d = 0L;
        this.f84619e = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m30910a(a aVar, long j10, long j11, float[] fArr, long j12) {
        long j13 = aVar.f84628g;
        if (j12 - j13 > 0 || j13 == Long.MIN_VALUE) {
            aVar.f84628g = j12;
            aVar.m30911a(aVar.f84626e, aVar.f84627f, j10, j11, fArr);
        }
    }
}
