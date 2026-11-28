package com.apple.android.music.library3;

import V.InterfaceC2523n;
import android.widget.EditText;
import androidx.datastore.preferences.protobuf.AbstractC2835h;
import com.airbnb.epoxy.AbstractC3245w;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.List;
import p252m1.InterfaceC5472u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements Re.Q, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f44536a = 0;

    public static final ArrayList b(List list, int i10, Object obj) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        int i11 = 0;
        for (Object obj2 : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            if (i11 == i10) {
                obj2 = obj;
            }
            arrayList.add(obj2);
            i11 = i12;
        }
        return arrayList;
    }

    public static String c(AbstractC2835h abstractC2835h) {
        StringBuilder sb2 = new StringBuilder(abstractC2835h.size());
        for (int i10 = 0; i10 < abstractC2835h.size(); i10++) {
            byte bD = abstractC2835h.d(i10);
            if (bD == 34) {
                sb2.append("\\\"");
            } else if (bD == 39) {
                sb2.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bD >>> 6) & 3) + 48));
                            sb2.append((char) (((bD >>> 3) & 7) + 48));
                            sb2.append((char) ((bD & 7) + 48));
                        } else {
                            sb2.append((char) bD);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static final S.X0 d(InterfaceC5472u interfaceC5472u) {
        Object objD = interfaceC5472u.d();
        if (objD instanceof S.X0) {
            return (S.X0) objD;
        }
        return null;
    }

    public static final float e(S.X0 x10) {
        if (x10 != null) {
            return x10.f18701a;
        }
        return 0.0f;
    }

    public static boolean f(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static Si.a h(p426uj.l0 l0Var, boolean z10, Ri.V v9, int i10) {
        boolean z11 = (i10 & 1) != 0 ? false : z10;
        boolean z12 = (i10 & 2) == 0;
        if ((i10 & 4) != 0) {
            v9 = null;
        }
        kotlin.jvm.internal.l.g(l0Var, "<this>");
        return new Si.a(l0Var, z12, z11, v9 != null ? G.b.m(v9) : null, 34);
    }

    public static final int i(V.E e10) {
        boolean z10 = e10.a() == O.D0.Vertical;
        List<InterfaceC2523n> listH = e10.h();
        if (listH.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < listH.size()) {
            InterfaceC2523n interfaceC2523n = e10.h().get(i10);
            int iF = z10 ? interfaceC2523n.f() : interfaceC2523n.h();
            if (iF == -1) {
                i10++;
            } else {
                int iMax = 0;
                while (i10 < listH.size()) {
                    InterfaceC2523n interfaceC2523n2 = e10.h().get(i10);
                    if ((z10 ? interfaceC2523n2.f() : interfaceC2523n2.h()) != iF) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z10 ? listH.get(i10).a() & 4294967295L : listH.get(i10).a() >> 32));
                    i10++;
                }
                i11 += iMax;
                i12++;
            }
        }
        return e10.l() + (i11 / i12);
    }

    public static final O0.i j(O0.i iVar) {
        return iVar.d1(new O0.n());
    }

    public static byte[] k(byte[]... bArr) {
        int i10 = 0;
        int length = 0;
        while (true) {
            if (i10 >= bArr.length) {
                break;
            }
            length += bArr[i10].length;
            i10++;
        }
        byte[] bArr2 = new byte[length];
        int i11 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i11, length2);
            i11 += length2;
        }
        return bArr2;
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).d());
    }

    @Override // com.airbnb.epoxy.i0
    public /* bridge */ /* synthetic */ void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }
}
