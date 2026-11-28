package p458W0;

import p112F3.C1255m;
import p196J4.C2590K0;
import p196J4.C2595L0;
import p438V0.C7017y;

/* JADX INFO: renamed from: W0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7372g {

    /* JADX INFO: renamed from: a */
    public final AbstractC7368c f25009a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7368c f25010b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7368c f25011c;

    /* JADX INFO: renamed from: d */
    public final float[] f25012d;

    /* JADX INFO: renamed from: W0.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C7372g {

        /* JADX INFO: renamed from: e */
        public final C7380o f25013e;

        /* JADX INFO: renamed from: f */
        public final C7380o f25014f;

        /* JADX INFO: renamed from: g */
        public final float[] f25015g;

        public a(C7380o c7380o, C7380o c7380o2) {
            float[] fArrM9823f;
            super(c7380o2, c7380o, c7380o2, null);
            this.f25013e = c7380o;
            this.f25014f = c7380o2;
            C7382q c7382q = c7380o2.f25029d;
            C7382q c7382q2 = c7380o.f25029d;
            boolean zM9820c = C7369d.m9820c(c7382q2, c7382q);
            float[] fArr = c7380o.f25034i;
            float[] fArr2 = c7380o2.f25035j;
            if (zM9820c) {
                fArrM9823f = C7369d.m9823f(fArr2, fArr);
            } else {
                float[] fArrM9831a = c7382q2.m9831a();
                C7382q c7382q3 = c7380o2.f25029d;
                float[] fArrM9831a2 = c7382q3.m9831a();
                C7382q c7382q4 = C7375j.f25018b;
                boolean zM9820c2 = C7369d.m9820c(c7382q2, c7382q4);
                float[] fArr3 = AbstractC7366a.f24974b.f24975a;
                fArrM9823f = C7369d.m9823f(C7369d.m9820c(c7382q3, c7382q4) ? fArr2 : C7369d.m9822e(C7369d.m9823f(C7369d.m9819b(fArr3, fArrM9831a2, new float[]{0.964212f, 1.0f, 0.825188f}), c7380o2.f25034i)), zM9820c2 ? fArr : C7369d.m9823f(C7369d.m9819b(fArr3, fArrM9831a, new float[]{0.964212f, 1.0f, 0.825188f}), fArr));
            }
            this.f25015g = fArrM9823f;
        }

        @Override // p458W0.C7372g
        /* JADX INFO: renamed from: a */
        public final long mo9829a(long j10) {
            float fM9475h = C7017y.m9475h(j10);
            float fM9474g = C7017y.m9474g(j10);
            float fM9472e = C7017y.m9472e(j10);
            float fM9471d = C7017y.m9471d(j10);
            C2595L0 c2595l0 = this.f25013e.f25041p;
            float fMo8h = (float) c2595l0.mo8h(fM9475h);
            float fMo8h2 = (float) c2595l0.mo8h(fM9474g);
            float fMo8h3 = (float) c2595l0.mo8h(fM9472e);
            float[] fArr = this.f25015g;
            float f10 = (fArr[6] * fMo8h3) + (fArr[3] * fMo8h2) + (fArr[0] * fMo8h);
            float f11 = (fArr[7] * fMo8h3) + (fArr[4] * fMo8h2) + (fArr[1] * fMo8h);
            float f12 = (fArr[8] * fMo8h3) + (fArr[5] * fMo8h2) + (fArr[2] * fMo8h);
            C7380o c7380o = this.f25014f;
            float fMo8h4 = (float) c7380o.f25038m.mo8h(f10);
            C2590K0 c2590k0 = c7380o.f25038m;
            return C1255m.m2188b(fMo8h4, (float) c2590k0.mo8h(f11), (float) c2590k0.mo8h(f12), fM9471d, c7380o);
        }
    }

    public C7372g(AbstractC7368c abstractC7368c, AbstractC7368c abstractC7368c2, AbstractC7368c abstractC7368c3, float[] fArr) {
        this.f25009a = abstractC7368c;
        this.f25010b = abstractC7368c2;
        this.f25011c = abstractC7368c3;
        this.f25012d = fArr;
    }

    /* JADX INFO: renamed from: a */
    public long mo9829a(long j10) {
        float fM9475h = C7017y.m9475h(j10);
        float fM9474g = C7017y.m9474g(j10);
        float fM9472e = C7017y.m9472e(j10);
        float fM9471d = C7017y.m9471d(j10);
        AbstractC7368c abstractC7368c = this.f25010b;
        long jMo9814e = abstractC7368c.mo9814e(fM9475h, fM9474g, fM9472e);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo9814e >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo9814e & 4294967295L));
        float fMo9816g = abstractC7368c.mo9816g(fM9475h, fM9474g, fM9472e);
        float[] fArr = this.f25012d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo9816g *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        float f11 = fIntBitsToFloat2;
        return this.f25011c.mo9817h(f10, f11, fMo9816g, fM9471d, this.f25009a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C7372g(AbstractC7368c abstractC7368c, AbstractC7368c abstractC7368c2, int i10) {
        float[] fArr;
        long j10 = abstractC7368c.f24982b;
        long j11 = C7367b.f24976a;
        AbstractC7368c abstractC7368cM9818a = C7367b.m9808a(j10, j11) ? C7369d.m9818a(abstractC7368c) : abstractC7368c;
        AbstractC7368c abstractC7368cM9818a2 = C7367b.m9808a(abstractC7368c2.f24982b, j11) ? C7369d.m9818a(abstractC7368c2) : abstractC7368c2;
        if (i10 == 3) {
            boolean zM9808a = C7367b.m9808a(abstractC7368c.f24982b, j11);
            boolean zM9808a2 = C7367b.m9808a(abstractC7368c2.f24982b, j11);
            if (!(zM9808a && zM9808a2) && (zM9808a || zM9808a2)) {
                abstractC7368c = zM9808a ? abstractC7368c : abstractC7368c2;
                float[] fArrM9831a = C7375j.f25021e;
                C7382q c7382q = ((C7380o) abstractC7368c).f25029d;
                float[] fArrM9831a2 = zM9808a ? c7382q.m9831a() : fArrM9831a;
                fArrM9831a = zM9808a2 ? c7382q.m9831a() : fArrM9831a;
                fArr = new float[]{fArrM9831a2[0] / fArrM9831a[0], fArrM9831a2[1] / fArrM9831a[1], fArrM9831a2[2] / fArrM9831a[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(abstractC7368c2, abstractC7368cM9818a, abstractC7368cM9818a2, fArr);
    }
}
