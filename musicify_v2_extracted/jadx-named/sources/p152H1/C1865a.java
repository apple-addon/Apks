package p152H1;

import android.database.SQLException;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.DragEvent;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import fi.EnumC18475a;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p214K1.C3077i;
import p279N5.C3874b0;
import p292Nj.C4073Q0;
import p292Nj.C4079U;
import p292Nj.C4129u;
import p292Nj.C4138y0;
import p357R0.C4912d;
import p365R8.C5043b;
import p365R8.EnumC5042a;
import p371Re.InterfaceC5193Q;
import p436Uj.C6894u;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p781nh.InterfaceC20876a;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21237p;
import p985z1.C25688s;
import p985z1.C25690u;

/* JADX INFO: renamed from: H1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1865a implements InterfaceC5193Q, InterfaceC20876a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6018a;

    public /* synthetic */ C1865a(int i10) {
        this.f6018a = i10;
    }

    /* JADX INFO: renamed from: g */
    public static void m3091g(float f10, float[] fArr) {
        if (f10 <= 0.5f) {
            fArr[0] = 1.0f - (f10 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f10 * 2.0f) - 1.0f;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m3092h(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            C19971b c19971bM1378s = C0748c.m1378s(fileArrListFiles);
            while (c19971bM1378s.hasNext()) {
                File file2 = (File) c19971bM1378s.next();
                C19981l.m26522d(file2);
                if (!m3092h(file2)) {
                    break;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: i */
    public static final void m3093i(C25688s c25688s, InterfaceC7016x interfaceC7016x, AbstractC7014v abstractC7014v, float f10, C6989e0 c6989e0, C3077i c3077i, AbstractC7569f abstractC7569f) {
        ArrayList arrayList = c25688s.f88322h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C25690u c25690u = (C25690u) arrayList.get(i10);
            c25690u.f88328a.m32011l(interfaceC7016x, abstractC7014v, f10, c6989e0, c3077i, abstractC7569f);
            interfaceC7016x.mo9406a(0.0f, c25690u.f88328a.m32003d());
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m3094j(String sql, InterfaceC21050a interfaceC21050a) {
        C19981l.m26525g(interfaceC21050a, "<this>");
        C19981l.m26525g(sql, "sql");
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0(sql);
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            interfaceC21052cMo24558J0.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final long m3095k(C4912d c4912d) {
        DragEvent dragEvent = c4912d.f16491a;
        float x10 = dragEvent.getX();
        float y10 = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
    }

    /* JADX INFO: renamed from: l */
    public static final Object m3096l(C6894u c6894u, boolean z10, C6894u c6894u2, InterfaceC21237p interfaceC21237p) {
        Object c4129u;
        Object objM6293n0;
        try {
            if (interfaceC21237p == null) {
                c4129u = C12957W.m16700e(interfaceC21237p, c6894u2, c6894u);
            } else {
                C19968J.m26506d(2, interfaceC21237p);
                c4129u = interfaceC21237p.invoke(c6894u2, c6894u);
            }
        } catch (C4079U e10) {
            Throwable th2 = e10.f13762a;
            c6894u.m6292m0(new C4129u(th2, false));
            throw th2;
        } catch (Throwable th3) {
            c4129u = new C4129u(th3, false);
        }
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (c4129u == enumC18475a || (objM6293n0 = c6894u.m6293n0(c4129u)) == C4138y0.f13854b) {
            return enumC18475a;
        }
        c6894u.mo6187C0();
        if (!(objM6293n0 instanceof C4129u)) {
            return C4138y0.m6305a(objM6293n0);
        }
        if (!z10) {
            Throwable th4 = ((C4129u) objM6293n0).f13836a;
            if ((th4 instanceof C4073Q0) && ((C4073Q0) th4).f13755a == c6894u) {
                if (c4129u instanceof C4129u) {
                    throw ((C4129u) c4129u).f13836a;
                }
                return c4129u;
            }
        }
        throw ((C4129u) objM6293n0).f13836a;
    }

    /* JADX INFO: renamed from: m */
    public static final void m3097m(EnumC5042a error, String str) {
        C19981l.m26525g(error, "error");
        throw new C5043b(error, str, null, null, 12);
    }

    /* JADX INFO: renamed from: n */
    public static void m3098n(int i10) {
        if (i10 != 0) {
            throw new C5043b(EnumC5042a.Failed, null, Integer.valueOf(i10), null, 8);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m3099o(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }

    /* JADX INFO: renamed from: p */
    public static final void m3100p() {
        throw new UnsupportedOperationException();
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f6018a) {
            case 4:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21742n());
            default:
                return Double.valueOf(((InterfaceC17242r5) C17249s5.f55324b.get()).mo21670a());
        }
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: f */
    public boolean mo3105f(Canvas canvas) {
        return true;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: c */
    public InterfaceC20876a mo3102c() {
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    public void destroy() {
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: e */
    public void mo3104e() {
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: b */
    public InterfaceC20876a mo3101b(boolean z10) {
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: d */
    public InterfaceC20876a mo3103d(Drawable drawable) {
        return this;
    }
}
