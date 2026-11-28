package p315P0;

import ai.C8537n;
import android.graphics.Matrix;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p149Gj.C1708A;
import p371Re.InterfaceC5193Q;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23550K;
import p903uj.C23603v;
import p903uj.InterfaceC23592n0;
import p912v7.C23684I;
import p943x2.InterfaceC24874S;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: P0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4569o implements InterfaceC5193Q, InterfaceC24874S {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15464a;

    public /* synthetic */ C4569o(int i10) {
        this.f15464a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static final C4560f m6864e(String str) {
        return new C4560f(C1477b.m2539m(str));
    }

    /* JADX INFO: renamed from: f */
    public static void m6865f(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6866g(Object obj) {
        m6867h(obj, "Argument must not be null");
    }

    /* JADX INFO: renamed from: h */
    public static void m6867h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String[] m6868i(InterfaceC4568n interfaceC4568n) {
        C19981l.m26523e(interfaceC4568n, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((C4560f) interfaceC4568n).f15453b.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static final AbstractC23607z m6869j(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        if (abstractC23607z instanceof InterfaceC23592n0) {
            return ((InterfaceC23592n0) abstractC23607z).mo29877t();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final int m6870k(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m6871l(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "<this>");
        String id2 = mediaEntity.getId();
        if (id2 != null && id2.length() != 0) {
            String title = mediaEntity.getTitle();
            if (title != null && !C1708A.m2860Q(title)) {
                return true;
            }
            Attributes attributes = mediaEntity.getAttributes();
            String handle = attributes != null ? attributes.getHandle() : null;
            if (handle != null && !C1708A.m2860Q(handle)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC23594o0 m6872m(AbstractC23594o0 abstractC23594o0, AbstractC23607z origin) {
        C19981l.m26525g(abstractC23594o0, "<this>");
        C19981l.m26525g(origin, "origin");
        return m6875p(abstractC23594o0, m6869j(origin));
    }

    /* JADX INFO: renamed from: n */
    public static final void m6873n(Matrix matrix, float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[12];
        float f20 = fArr[13];
        float f21 = fArr[15];
        fArr[0] = f10;
        fArr[1] = f14;
        fArr[2] = f19;
        fArr[3] = f11;
        fArr[4] = f15;
        fArr[5] = f20;
        fArr[6] = f13;
        fArr[7] = f17;
        fArr[8] = f21;
        matrix.setValues(fArr);
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
        fArr[8] = f18;
    }

    /* JADX INFO: renamed from: o */
    public static final C25665X m6874o(C23684I c23684i, boolean z10, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-730867196);
        C25665X c25665xM31994a = C25665X.m31994a((z10 ? c23684i.f79210a : c23684i.f79211b).m24823d(interfaceC25604n), 0L, 0L, null, null, 0L, null, c23684i.f79212c, 0L, null, null, 0, 16678911);
        interfaceC25604n.mo31804J();
        return c25665xM31994a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final AbstractC23594o0 m6875p(AbstractC23594o0 abstractC23594o0, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23594o0, "<this>");
        if (abstractC23594o0 instanceof InterfaceC23592n0) {
            return m6875p(((InterfaceC23592n0) abstractC23594o0).getOrigin(), abstractC23607z);
        }
        if (abstractC23607z == null || abstractC23607z.equals(abstractC23594o0)) {
            return abstractC23594o0;
        }
        if (abstractC23594o0 instanceof AbstractC23547H) {
            return new C23550K((AbstractC23547H) abstractC23594o0, abstractC23607z);
        }
        if (abstractC23594o0 instanceof AbstractC23601t) {
            return new C23603v((AbstractC23601t) abstractC23594o0, abstractC23607z);
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: q */
    public static String m6876q(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            String str2 = strArr[i10];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i10];
            }
        }
        return null;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f15464a) {
            case 1:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21014b());
            default:
                return Integer.valueOf((int) ((InterfaceC17242r5) C17249s5.f55324b.get()).mo21672c());
        }
    }

    @Override // p943x2.InterfaceC24874S
    /* JADX INFO: renamed from: c */
    public void mo6877c() {
    }

    @Override // p943x2.InterfaceC24874S
    /* JADX INFO: renamed from: d */
    public void mo6878d() {
    }
}
