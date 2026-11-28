package L4;

import C3.d0;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1088v;
import Hi.AbstractC1207f;
import Hi.AbstractC1211j;
import Hi.AbstractC1215n;
import Hi.C1216o;
import Hi.H;
import Hi.J;
import Hi.N;
import Hi.P;
import Hi.T;
import Hi.U;
import Hi.V;
import Hi.e0;
import android.content.res.Resources;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import p503yi.E;
import p503yi.L;
import p503yi.X;
import p503yi.Y;
import p503yi.Z;
import p503yi.h0;
import p509z3.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements m, Bd.a, InterfaceC1080m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11577a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11578b;

    public /* synthetic */ h() {
    }

    public static h s(h hVar, h hVar2) {
        HashMap map;
        HashMap map2;
        if (hVar == null || (map = (HashMap) hVar.f11578b) == null || map.isEmpty()) {
            return hVar2;
        }
        if (hVar2 == null || (map2 = (HashMap) hVar2.f11578b) == null || map2.isEmpty()) {
            return hVar;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : ((HashMap) hVar2.f11578b).values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : ((HashMap) hVar.f11578b).values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new h(map3);
    }

    @Override // Bd.a
    public Annotation a(Class cls) {
        HashMap map = (HashMap) this.f11578b;
        if (map == null) {
            return null;
        }
        return (Annotation) map.get(cls);
    }

    @Override // Ei.InterfaceC1080m
    public Object b(J j10, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object c(N n10, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object d(P p8, Object obj) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    @Override // L4.m
    public String e(p509z3.r rVar) {
        String strP;
        String string;
        String strD;
        int iH = A.h(rVar.f86915o);
        int i10 = rVar.f86885G;
        int i11 = rVar.w;
        int i12 = rVar.f86922v;
        if (iH == -1) {
            String str = null;
            String str2 = rVar.f86912k;
            if (str2 == null) {
                strD = null;
                break;
            }
            String[] strArrZ = d0.Z(str2);
            int length = strArrZ.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    strD = null;
                    break;
                }
                strD = A.d(strArrZ[i13]);
                if (strD != null && A.m(strD)) {
                    break;
                }
                i13++;
            }
            if (strD == null) {
                if (str2 != null) {
                    for (String str3 : d0.Z(str2)) {
                        String strD2 = A.d(str3);
                        if (strD2 != null && A.i(strD2)) {
                            str = strD2;
                            break;
                        }
                    }
                }
                if (str != null) {
                    iH = 1;
                } else if (i12 != -1 || i11 != -1) {
                    iH = 2;
                } else if (i10 == -1 && rVar.f86886H == -1) {
                    iH = -1;
                } else {
                    iH = 1;
                }
            } else {
                iH = 2;
            }
        }
        Resources resources = (Resources) this.f11578b;
        int i14 = rVar.f86911j;
        if (iH == 2) {
            strP = r(q(rVar), (i12 == -1 || i11 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i12), Integer.valueOf(i11)), i14 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
        } else if (iH == 1) {
            String strP2 = p(rVar);
            if (i10 == -1 || i10 < 1) {
                string = "";
            } else if (i10 == 1) {
                string = resources.getString(R.string.exo_track_mono);
            } else if (i10 == 2) {
                string = resources.getString(R.string.exo_track_stereo);
            } else if (i10 == 6 || i10 == 7) {
                string = resources.getString(R.string.exo_track_surround_5_point_1);
            } else {
                string = i10 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
            }
            strP = r(strP2, string, i14 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
        } else {
            strP = p(rVar);
        }
        if (!strP.isEmpty()) {
            return strP;
        }
        String str4 = rVar.f86905d;
        return (str4 == null || str4.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str4);
    }

    @Override // Ei.InterfaceC1080m
    public Object f(H h3, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object g(AbstractC1215n abstractC1215n, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object h(AbstractC1207f abstractC1207f, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object i(T descriptor, Object obj) {
        Unit data = (Unit) obj;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(data, "data");
        int i10 = (descriptor.f6437V != null ? 1 : 0) + (descriptor.f6438W != null ? 1 : 0);
        boolean z10 = descriptor.f6498f;
        E e10 = (E) this.f11578b;
        if (z10) {
            if (i10 == 0) {
                return new p503yi.J(e10, descriptor);
            }
            if (i10 == 1) {
                return new L(e10, descriptor);
            }
            if (i10 == 2) {
                return new p503yi.N(e10, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new X(e10, descriptor);
            }
            if (i10 == 1) {
                return new Y(e10, descriptor);
            }
            if (i10 == 2) {
                return new Z(e10, descriptor);
            }
        }
        throw new h0("Unsupported property: " + descriptor);
    }

    @Override // Ei.InterfaceC1080m
    public Object j(U u9, Object obj) {
        return k(u9, obj);
    }

    @Override // Ei.InterfaceC1080m
    public Object k(InterfaceC1088v interfaceC1088v, Object obj) {
        Unit data = (Unit) obj;
        kotlin.jvm.internal.l.g(data, "data");
        return new p503yi.H((E) this.f11578b, interfaceC1088v);
    }

    @Override // Ei.InterfaceC1080m
    public Object l(AbstractC1211j abstractC1211j, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object m(e0 e0Var, Object obj) {
        return null;
    }

    @Override // Ei.InterfaceC1080m
    public Object n(C1216o c1216o, Object obj) {
        return k(c1216o, obj);
    }

    @Override // Ei.InterfaceC1080m
    public Object o(V v9, Object obj) {
        return k(v9, obj);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public String p(p509z3.r rVar) {
        String displayName;
        String str = rVar.f86905d;
        if (TextUtils.isEmpty(str) || C.LANGUAGE_UNDETERMINED.equals(str)) {
            displayName = "";
        } else {
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            int i10 = d0.f1720a;
            Locale locale = Locale.getDefault(Locale.Category.DISPLAY);
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    displayName = displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strR = r(displayName, q(rVar));
        if (!TextUtils.isEmpty(strR)) {
            return strR;
        }
        String str2 = rVar.f86903b;
        return TextUtils.isEmpty(str2) ? "" : str2;
    }

    public String q(p509z3.r rVar) {
        int i10 = rVar.f86907f & 2;
        Resources resources = (Resources) this.f11578b;
        String string = i10 != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        int i11 = rVar.f86907f;
        if ((i11 & 4) != 0) {
            string = r(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i11 & 8) != 0) {
            string = r(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i11 & 1088) != 0 ? r(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public String r(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.f11578b).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // Bd.a
    public int size() {
        HashMap map = (HashMap) this.f11578b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        switch (this.f11577a) {
            case 1:
                HashMap map = (HashMap) this.f11578b;
                return map == null ? "[null]" : map.toString();
            default:
                return super.toString();
        }
    }

    public h(E container) {
        kotlin.jvm.internal.l.g(container, "container");
        this.f11578b = container;
    }

    public h(HashMap map) {
        this.f11578b = map;
    }

    public h(Resources resources) {
        resources.getClass();
        this.f11578b = resources;
    }
}
