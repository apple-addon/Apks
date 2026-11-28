package p458W0;

/* JADX INFO: renamed from: W0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7369d {
    /* JADX INFO: renamed from: a */
    public static AbstractC7368c m9818a(AbstractC7368c abstractC7368c) {
        C7382q c7382q = C7375j.f25018b;
        AbstractC7366a.a aVar = AbstractC7366a.f24974b;
        if (C7367b.m9808a(abstractC7368c.f24982b, C7367b.f24976a)) {
            C7380o c7380o = (C7380o) abstractC7368c;
            C7382q c7382q2 = c7380o.f25029d;
            if (!m9820c(c7382q2, c7382q)) {
                float[] fArrM9823f = m9823f(m9819b(aVar.f24975a, c7382q2.m9831a(), c7382q.m9831a()), c7380o.f25034i);
                return new C7380o(c7380o.f24981a, c7380o.f25033h, c7382q, fArrM9823f, c7380o.f25036k, c7380o.f25039n, c7380o.f25030e, c7380o.f25031f, c7380o.f25032g, -1);
            }
        }
        return abstractC7368c;
    }

    /* JADX INFO: renamed from: b */
    public static final float[] m9819b(float[] fArr, float[] fArr2, float[] fArr3) {
        m9824g(fArr, fArr2);
        m9824g(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrM9822e = m9822e(fArr);
        float f10 = fArr4[0];
        float f11 = fArr[0] * f10;
        float f12 = fArr4[1];
        float f13 = fArr[1] * f12;
        float f14 = fArr4[2];
        return m9823f(fArrM9822e, new float[]{f11, f13, fArr[2] * f14, fArr[3] * f10, fArr[4] * f12, fArr[5] * f14, f10 * fArr[6], f12 * fArr[7], f14 * fArr[8]});
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9820c(C7382q c7382q, C7382q c7382q2) {
        if (c7382q == c7382q2) {
            return true;
        }
        return Math.abs(c7382q.f25052a - c7382q2.f25052a) < 0.001f && Math.abs(c7382q.f25053b - c7382q2.f25053b) < 0.001f;
    }

    /* JADX INFO: renamed from: d */
    public static final C7372g m9821d(AbstractC7368c abstractC7368c, AbstractC7368c abstractC7368c2) {
        if (abstractC7368c == abstractC7368c2) {
            return new C7371f(abstractC7368c, abstractC7368c, 1);
        }
        long j10 = C7367b.f24976a;
        return (C7367b.m9808a(abstractC7368c.f24982b, j10) && C7367b.m9808a(abstractC7368c2.f24982b, j10)) ? new C7372g.a((C7380o) abstractC7368c, (C7380o) abstractC7368c2) : new C7372g(abstractC7368c, abstractC7368c2, 0);
    }

    /* JADX INFO: renamed from: e */
    public static final float[] m9822e(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[3];
        float f12 = fArr[6];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[7];
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[8];
        float f19 = (f14 * f18) - (f15 * f17);
        float f20 = (f15 * f16) - (f13 * f18);
        float f21 = (f13 * f17) - (f14 * f16);
        float f22 = (f12 * f21) + (f11 * f20) + (f10 * f19);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f19 / f22;
        fArr2[1] = f20 / f22;
        fArr2[2] = f21 / f22;
        fArr2[3] = ((f12 * f17) - (f11 * f18)) / f22;
        fArr2[4] = ((f18 * f10) - (f12 * f16)) / f22;
        fArr2[5] = ((f16 * f11) - (f17 * f10)) / f22;
        fArr2[6] = ((f11 * f15) - (f12 * f14)) / f22;
        fArr2[7] = ((f12 * f13) - (f15 * f10)) / f22;
        fArr2[8] = ((f10 * f14) - (f11 * f13)) / f22;
        return fArr2;
    }

    /* JADX INFO: renamed from: f */
    public static final float[] m9823f(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f10 = fArr[0] * fArr2[0];
        float f11 = fArr[3];
        float f12 = fArr2[1];
        float f13 = fArr[6];
        float f14 = fArr2[2];
        fArr3[0] = (f13 * f14) + (f11 * f12) + f10;
        float f15 = fArr[1];
        float f16 = fArr2[0];
        float f17 = fArr[4];
        float f18 = fArr[7];
        float f19 = f18 * f14;
        fArr3[1] = f19 + (f12 * f17) + (f15 * f16);
        float f20 = fArr[2] * f16;
        float f21 = fArr[5];
        float f22 = (fArr2[1] * f21) + f20;
        float f23 = fArr[8];
        fArr3[2] = (f14 * f23) + f22;
        float f24 = fArr[0];
        float f25 = fArr2[3] * f24;
        float f26 = fArr2[4];
        float f27 = (f11 * f26) + f25;
        float f28 = fArr2[5];
        fArr3[3] = (f13 * f28) + f27;
        float f29 = fArr[1];
        float f30 = fArr2[3];
        float f31 = f17 * f26;
        fArr3[4] = (f18 * f28) + f31 + (f29 * f30);
        float f32 = fArr[2];
        float f33 = f28 * f23;
        fArr3[5] = f33 + (f21 * fArr2[4]) + (f30 * f32);
        float f34 = f24 * fArr2[6];
        float f35 = fArr[3];
        float f36 = fArr2[7];
        float f37 = (f35 * f36) + f34;
        float f38 = fArr2[8];
        fArr3[6] = (f13 * f38) + f37;
        float f39 = fArr2[6];
        float f40 = f18 * f38;
        fArr3[7] = f40 + (fArr[4] * f36) + (f29 * f39);
        float f41 = f23 * f38;
        fArr3[8] = f41 + (fArr[5] * fArr2[7]) + (f32 * f39);
        return fArr3;
    }

    /* JADX INFO: renamed from: g */
    public static final float[] m9824g(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        fArr2[0] = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        fArr2[1] = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        fArr2[2] = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        return fArr2;
    }
}
