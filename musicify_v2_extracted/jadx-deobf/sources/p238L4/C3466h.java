package p238L4;

import android.content.res.Resources;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.InterfaceC0352a;
import p047C3.C0519d0;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1168v;
import p168Hi.AbstractC1986J;
import p168Hi.AbstractC1992P;
import p168Hi.AbstractC2012f;
import p168Hi.AbstractC2018j;
import p168Hi.AbstractC2022n;
import p168Hi.C1984H;
import p168Hi.C1990N;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p168Hi.C2011e0;
import p168Hi.C2023o;
import p980yi.AbstractC25437E;
import p980yi.C25440H;
import p980yi.C25442J;
import p980yi.C25444L;
import p980yi.C25446N;
import p980yi.C25455X;
import p980yi.C25456Y;
import p980yi.C25457Z;
import p980yi.C25473h0;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: L4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C3466h implements InterfaceC3471m, InterfaceC0352a, InterfaceC1154m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11709a = 1;

    /* JADX INFO: renamed from: b */
    public Object f11710b;

    public /* synthetic */ C3466h() {
    }

    /* JADX INFO: renamed from: s */
    public static C3466h m5391s(C3466h c3466h, C3466h c3466h2) {
        HashMap map;
        HashMap map2;
        if (c3466h == null || (map = (HashMap) c3466h.f11710b) == null || map.isEmpty()) {
            return c3466h2;
        }
        if (c3466h2 == null || (map2 = (HashMap) c3466h2.f11710b) == null || map2.isEmpty()) {
            return c3466h;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : ((HashMap) c3466h2.f11710b).values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : ((HashMap) c3466h.f11710b).values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new C3466h(map3);
    }

    @Override // p035Bd.InterfaceC0352a
    /* JADX INFO: renamed from: a */
    public Annotation mo557a(Class cls) {
        HashMap map = (HashMap) this.f11710b;
        if (map == null) {
            return null;
        }
        return (Annotation) map.get(cls);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: b */
    public Object mo1891b(AbstractC1986J abstractC1986J, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: c */
    public Object mo1892c(C1990N c1990n, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: d */
    public Object mo1893d(AbstractC1992P abstractC1992P, Object obj) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    @Override // p238L4.InterfaceC3471m
    /* JADX INFO: renamed from: e */
    public String mo5392e(C25739r c25739r) {
        String strM5393p;
        String string;
        String strM32059d;
        int iM32063h = C25700A.m32063h(c25739r.f88847o);
        int i10 = c25739r.f88816G;
        int i11 = c25739r.f88855w;
        int i12 = c25739r.f88854v;
        if (iM32063h == -1) {
            String str = null;
            String str2 = c25739r.f88843k;
            if (str2 == null) {
                strM32059d = null;
                break;
            }
            String[] strArrM981Z = C0519d0.m981Z(str2);
            int length = strArrM981Z.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    strM32059d = null;
                    break;
                }
                strM32059d = C25700A.m32059d(strArrM981Z[i13]);
                if (strM32059d != null && C25700A.m32068m(strM32059d)) {
                    break;
                }
                i13++;
            }
            if (strM32059d == null) {
                if (str2 != null) {
                    for (String str3 : C0519d0.m981Z(str2)) {
                        String strM32059d2 = C25700A.m32059d(str3);
                        if (strM32059d2 != null && C25700A.m32064i(strM32059d2)) {
                            str = strM32059d2;
                            break;
                        }
                    }
                }
                if (str != null) {
                    iM32063h = 1;
                } else if (i12 != -1 || i11 != -1) {
                    iM32063h = 2;
                } else if (i10 == -1 && c25739r.f88817H == -1) {
                    iM32063h = -1;
                } else {
                    iM32063h = 1;
                }
            } else {
                iM32063h = 2;
            }
        }
        Resources resources = (Resources) this.f11710b;
        int i14 = c25739r.f88842j;
        if (iM32063h == 2) {
            strM5393p = m5395r(m5394q(c25739r), (i12 == -1 || i11 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i12), Integer.valueOf(i11)), i14 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
        } else if (iM32063h == 1) {
            String strM5393p2 = m5393p(c25739r);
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
            strM5393p = m5395r(strM5393p2, string, i14 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
        } else {
            strM5393p = m5393p(c25739r);
        }
        if (!strM5393p.isEmpty()) {
            return strM5393p;
        }
        String str4 = c25739r.f88836d;
        return (str4 == null || str4.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str4);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: f */
    public Object mo1894f(C1984H c1984h, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: g */
    public Object mo1895g(AbstractC2022n abstractC2022n, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: h */
    public Object mo1896h(AbstractC2012f abstractC2012f, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: i */
    public Object mo1897i(C1995T descriptor, Object obj) {
        Unit data = (Unit) obj;
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(data, "data");
        int i10 = (descriptor.f6497V != null ? 1 : 0) + (descriptor.f6498W != null ? 1 : 0);
        boolean z10 = descriptor.f6561f;
        AbstractC25437E abstractC25437E = (AbstractC25437E) this.f11710b;
        if (z10) {
            if (i10 == 0) {
                return new C25442J(abstractC25437E, descriptor);
            }
            if (i10 == 1) {
                return new C25444L(abstractC25437E, descriptor);
            }
            if (i10 == 2) {
                return new C25446N(abstractC25437E, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new C25455X(abstractC25437E, descriptor);
            }
            if (i10 == 1) {
                return new C25456Y(abstractC25437E, descriptor);
            }
            if (i10 == 2) {
                return new C25457Z(abstractC25437E, descriptor);
            }
        }
        throw new C25473h0("Unsupported property: " + descriptor);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: j */
    public Object mo1898j(C1996U c1996u, Object obj) {
        return mo1899k(c1996u, obj);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: k */
    public Object mo1899k(InterfaceC1168v interfaceC1168v, Object obj) {
        Unit data = (Unit) obj;
        C19981l.m26525g(data, "data");
        return new C25440H((AbstractC25437E) this.f11710b, interfaceC1168v);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: l */
    public Object mo1900l(AbstractC2018j abstractC2018j, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: m */
    public Object mo1901m(C2011e0 c2011e0, Object obj) {
        return null;
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: n */
    public Object mo1902n(C2023o c2023o, Object obj) {
        return mo1899k(c2023o, obj);
    }

    @Override // p106Ei.InterfaceC1154m
    /* JADX INFO: renamed from: o */
    public Object mo1903o(C1997V c1997v, Object obj) {
        return mo1899k(c1997v, obj);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    /* JADX INFO: renamed from: p */
    public String m5393p(C25739r c25739r) {
        String displayName;
        String str = c25739r.f88836d;
        if (TextUtils.isEmpty(str) || C16311C.LANGUAGE_UNDETERMINED.equals(str)) {
            displayName = "";
        } else {
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            int i10 = C0519d0.f1713a;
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
        String strM5395r = m5395r(displayName, m5394q(c25739r));
        if (!TextUtils.isEmpty(strM5395r)) {
            return strM5395r;
        }
        String str2 = c25739r.f88834b;
        return TextUtils.isEmpty(str2) ? "" : str2;
    }

    /* JADX INFO: renamed from: q */
    public String m5394q(C25739r c25739r) {
        int i10 = c25739r.f88838f & 2;
        Resources resources = (Resources) this.f11710b;
        String string = i10 != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        int i11 = c25739r.f88838f;
        if ((i11 & 4) != 0) {
            string = m5395r(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i11 & 8) != 0) {
            string = m5395r(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i11 & 1088) != 0 ? m5395r(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    /* JADX INFO: renamed from: r */
    public String m5395r(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.f11710b).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // p035Bd.InterfaceC0352a
    public int size() {
        HashMap map = (HashMap) this.f11710b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        switch (this.f11709a) {
            case 1:
                HashMap map = (HashMap) this.f11710b;
                return map == null ? "[null]" : map.toString();
            default:
                return super.toString();
        }
    }

    public C3466h(AbstractC25437E container) {
        C19981l.m26525g(container, "container");
        this.f11710b = container;
    }

    public C3466h(HashMap map) {
        this.f11710b = map;
    }

    public C3466h(Resources resources) {
        resources.getClass();
        this.f11710b = resources;
    }
}
