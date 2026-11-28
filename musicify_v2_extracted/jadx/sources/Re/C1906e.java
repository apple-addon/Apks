package Re;

import android.os.Looper;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import hk.C5031m;
import kotlin.Unit;
import p331q0.C5747a;
import p331q0.C5751c;
import p331q0.C5753d;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Re.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1906e implements Q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(p308oi.a aVar, p308oi.p pVar, p150gi.c cVar) {
        C5751c c5751c;
        if (cVar instanceof C5751c) {
            c5751c = (C5751c) cVar;
            int i10 = c5751c.f69105b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5751c.f69105b = i10 - Integer.MIN_VALUE;
            } else {
                c5751c = new C5751c(cVar);
            }
        } else {
            c5751c = new C5751c(cVar);
        }
        Object obj = c5751c.f69104a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5751c.f69105b;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                C5753d c5753d = new C5753d(aVar, pVar, null);
                c5751c.f69105b = 1;
                if (Nj.H.e(c5753d, c5751c) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (C5747a unused) {
        }
        return Unit.f62964a;
    }

    public static final byte c(char c10) {
        if (c10 < '~') {
            return C5031m.f59359b[c10];
        }
        return (byte) 0;
    }

    public static final String e(byte b10) {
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

    public static int f(int i10) {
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

    public static boolean g() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).E());
    }

    public p426uj.d0 d(Ei.g0 g0Var, Si.a typeAttr, p426uj.c0 typeParameterUpperBoundEraser, AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(typeAttr, "typeAttr");
        kotlin.jvm.internal.l.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        return new p426uj.f0(abstractC6333z, p426uj.p0.OUT_VARIANCE);
    }
}
