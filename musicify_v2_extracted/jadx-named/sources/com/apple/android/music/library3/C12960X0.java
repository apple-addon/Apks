package com.apple.android.music.library3;

import android.widget.EditText;
import androidx.datastore.preferences.protobuf.AbstractC8930h;
import bi.C10076o;
import bi.C10077p;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p293O.EnumC4150D0;
import p294O0.C4285n;
import p294O0.InterfaceC4280i;
import p371Re.InterfaceC5193Q;
import p375Ri.C5457V;
import p377S.C5567X0;
import p395Si.C6208a;
import p437V.InterfaceC6904E;
import p437V.InterfaceC6942n;
import p757m1.InterfaceC20547u;
import p903uj.EnumC23588l0;

/* JADX INFO: renamed from: com.apple.android.music.library3.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12960X0 implements InterfaceC5193Q, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f45766a = 0;

    /* JADX INFO: renamed from: b */
    public static final ArrayList m16701b(List list, int i10, Object obj) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        int i11 = 0;
        for (Object obj2 : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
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

    /* JADX INFO: renamed from: c */
    public static String m16702c(AbstractC8930h abstractC8930h) {
        StringBuilder sb2 = new StringBuilder(abstractC8930h.size());
        for (int i10 = 0; i10 < abstractC8930h.size(); i10++) {
            byte bMo11847d = abstractC8930h.mo11847d(i10);
            if (bMo11847d == 34) {
                sb2.append("\\\"");
            } else if (bMo11847d == 39) {
                sb2.append("\\'");
            } else if (bMo11847d != 92) {
                switch (bMo11847d) {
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
                        if (bMo11847d < 32 || bMo11847d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo11847d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo11847d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo11847d & 7) + 48));
                        } else {
                            sb2.append((char) bMo11847d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final C5567X0 m16703d(InterfaceC20547u interfaceC20547u) {
        Object objMo27064d = interfaceC20547u.mo27064d();
        if (objMo27064d instanceof C5567X0) {
            return (C5567X0) objMo27064d;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final float m16704e(C5567X0 c5567x0) {
        if (c5567x0 != null) {
            return c5567x0.f18942a;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m16705f(EditText editText) {
        return editText.getInputType() != 0;
    }

    /* JADX INFO: renamed from: h */
    public static C6208a m16706h(EnumC23588l0 enumC23588l0, boolean z10, C5457V c5457v, int i10) {
        boolean z11 = (i10 & 1) != 0 ? false : z10;
        boolean z12 = (i10 & 2) == 0;
        if ((i10 & 4) != 0) {
            c5457v = null;
        }
        C19981l.m26525g(enumC23588l0, "<this>");
        return new C6208a(enumC23588l0, z12, z11, c5457v != null ? C1477b.m2539m(c5457v) : null, 34);
    }

    /* JADX INFO: renamed from: i */
    public static final int m16707i(InterfaceC6904E interfaceC6904E) {
        boolean z10 = interfaceC6904E.mo9280a() == EnumC4150D0.Vertical;
        List<InterfaceC6942n> listMo9285h = interfaceC6904E.mo9285h();
        if (listMo9285h.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < listMo9285h.size()) {
            InterfaceC6942n interfaceC6942n = interfaceC6904E.mo9285h().get(i10);
            int iMo9293f = z10 ? interfaceC6942n.mo9293f() : interfaceC6942n.mo9294h();
            if (iMo9293f == -1) {
                i10++;
            } else {
                int iMax = 0;
                while (i10 < listMo9285h.size()) {
                    InterfaceC6942n interfaceC6942n2 = interfaceC6904E.mo9285h().get(i10);
                    if ((z10 ? interfaceC6942n2.mo9293f() : interfaceC6942n2.mo9294h()) != iMo9293f) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z10 ? listMo9285h.get(i10).mo9291a() & 4294967295L : listMo9285h.get(i10).mo9291a() >> 32));
                    i10++;
                }
                i11 += iMax;
                i12++;
            }
        }
        return interfaceC6904E.mo9288l() + (i11 / i12);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC4280i m16708j(InterfaceC4280i interfaceC4280i) {
        return interfaceC4280i.mo6436d1(new C4285n());
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m16709k(byte[]... bArr) {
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

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20919d());
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }
}
