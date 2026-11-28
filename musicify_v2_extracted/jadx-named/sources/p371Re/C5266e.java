package p371Re;

import ai.C8541r;
import android.os.Looper;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import hk.C19007m;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p292Nj.C4054H;
import p395Si.C6208a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p822q0.C21780a;
import p822q0.C21786c;
import p822q0.C21789d;
import p903uj.AbstractC23607z;
import p903uj.C23570c0;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: Re.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5266e implements InterfaceC5193Q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m7718b(InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C21786c c21786c;
        if (abstractC18775c instanceof C21786c) {
            c21786c = (C21786c) abstractC18775c;
            int i10 = c21786c.f70803b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21786c.f70803b = i10 - Integer.MIN_VALUE;
            } else {
                c21786c = new C21786c(abstractC18775c);
            }
        } else {
            c21786c = new C21786c(abstractC18775c);
        }
        Object obj = c21786c.f70802a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21786c.f70803b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C21789d c21789d = new C21789d(interfaceC21222a, interfaceC21237p, null);
                c21786c.f70803b = 1;
                if (C4054H.m6146e(c21789d, c21786c) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (C21780a unused) {
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static final byte m7719c(char c10) {
        if (c10 < '~') {
            return C19007m.f60921b[c10];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: e */
    public static final String m7720e(byte b10) {
        if (b10 == 1) {
            return "quotation mark '\"'";
        }
        if (b10 == 2) {
            return "string escape sequence '\\'";
        }
        if (b10 == 4) {
            return "comma ','";
        }
        if (b10 == 5) {
            return "colon ':'";
        }
        if (b10 == 6) {
            return "start of the object '{'";
        }
        if (b10 == 7) {
            return "end of the object '}'";
        }
        if (b10 == 8) {
            return "start of the array '['";
        }
        if (b10 == 9) {
            return "end of the array ']'";
        }
        if (b10 == 10) {
            return "end of the input";
        }
        return b10 == 127 ? "invalid token" : "valid token";
    }

    /* JADX INFO: renamed from: f */
    public static int m7721f(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7722g() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20891E());
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC23572d0 mo7723d(InterfaceC1143g0 interfaceC1143g0, C6208a typeAttr, C23570c0 typeParameterUpperBoundEraser, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(typeAttr, "typeAttr");
        C19981l.m26525g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        return new C23576f0(abstractC23607z, EnumC23596p0.OUT_VARIANCE);
    }
}
