package p316P1;

import kotlin.Unit;
import p108F.C1204c0;
import p108F.C1206d0;
import p129G.C1476a;
import p295O1.C4295i;

/* JADX INFO: renamed from: P1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4574b {

    /* JADX INFO: renamed from: a */
    public static final float[] f15467a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b */
    public static volatile C1204c0<InterfaceC4573a> f15468b = new C1204c0<>(0);

    /* JADX INFO: renamed from: c */
    public static final Object[] f15469c;

    static {
        Object[] objArr = new Object[0];
        f15469c = objArr;
        synchronized (objArr) {
            f15468b.m2106g((int) 115.0f, new C4575c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f15468b.m2106g((int) 130.0f, new C4575c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f15468b.m2106g((int) 150.0f, new C4575c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f15468b.m2106g((int) 180.0f, new C4575c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f15468b.m2106g((int) 200.0f, new C4575c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.f64582a;
        }
        if ((f15468b.m2105f(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        C4295i.m6480b("You should only apply non-linear scaling to font scales > 1");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4573a m6882a(float f10) {
        float fM2105f;
        InterfaceC4573a interfaceC4573aM2108i;
        if (f10 < 1.03f) {
            return null;
        }
        int i10 = (int) (f10 * 100.0f);
        InterfaceC4573a interfaceC4573aM2104e = f15468b.m2104e(i10);
        if (interfaceC4573aM2104e != null) {
            return interfaceC4573aM2104e;
        }
        C1204c0<InterfaceC4573a> c1204c0 = f15468b;
        if (c1204c0.f3605a) {
            C1206d0.m2109a(c1204c0);
        }
        int iM2526a = C1476a.m2526a(c1204c0.f3608d, i10, c1204c0.f3606b);
        if (iM2526a >= 0) {
            return f15468b.m2108i(iM2526a);
        }
        int i11 = -(iM2526a + 1);
        int i12 = i11 - 1;
        if (i11 >= f15468b.m2107h()) {
            C4575c c4575c = new C4575c(new float[]{1.0f}, new float[]{f10});
            m6883b(f10, c4575c);
            return c4575c;
        }
        float[] fArr = f15467a;
        if (i12 < 0) {
            interfaceC4573aM2108i = new C4575c(fArr, fArr);
            fM2105f = 1.0f;
        } else {
            fM2105f = f15468b.m2105f(i12) / 100.0f;
            interfaceC4573aM2108i = f15468b.m2108i(i12);
        }
        float fM2105f2 = f15468b.m2105f(i11) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, fM2105f == fM2105f2 ? 0.0f : (f10 - fM2105f) / (fM2105f2 - fM2105f))) * 1.0f) + 0.0f;
        InterfaceC4573a interfaceC4573aM2108i2 = f15468b.m2108i(i11);
        float[] fArr2 = new float[9];
        for (int i13 = 0; i13 < 9; i13++) {
            float f11 = fArr[i13];
            float fMo6497b = interfaceC4573aM2108i.mo6497b(f11);
            fArr2[i13] = ((interfaceC4573aM2108i2.mo6497b(f11) - fMo6497b) * fMax) + fMo6497b;
        }
        C4575c c4575c2 = new C4575c(fArr, fArr2);
        m6883b(f10, c4575c2);
        return c4575c2;
    }

    /* JADX INFO: renamed from: b */
    public static void m6883b(float f10, C4575c c4575c) {
        synchronized (f15469c) {
            C1204c0<InterfaceC4573a> c1204c0Clone = f15468b.clone();
            c1204c0Clone.m2106g((int) (f10 * 100.0f), c4575c);
            f15468b = c1204c0Clone;
            Unit unit = Unit.f64582a;
        }
    }
}
