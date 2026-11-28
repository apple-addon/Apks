package p312p1;

import android.content.res.Resources;
import com.apple.android.music.R;
import java.util.Collection;
import java.util.List;
import p020ai.n;
import p042bi.v;
import p291o1.E;
import p308oi.l;
import p425ui.j;
import p447w1.C;
import p447w1.C6556k;
import p447w1.C6557l;
import p447w1.C6562q;
import p447w1.D;
import p447w1.K;
import p447w1.r;
import p447w1.y;
import p507z1.C7015c;

/* JADX INFO: renamed from: p1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5687v {

    /* JADX INFO: renamed from: p1.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68043a;

        static {
            int[] iArr = new int[p487y1.a.values().length];
            try {
                iArr[p487y1.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p487y1.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p487y1.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f68043a = iArr;
        }
    }

    public static final boolean a(y yVar) {
        return !yVar.k().f80178a.b(D.f80074i);
    }

    public static final boolean b(y yVar, Resources resources) {
        List list = (List) r.a(yVar.f80189d, D.f80066a);
        return !C.c(yVar) && (yVar.f80189d.f80180c || (yVar.o() && ((list != null ? (String) v.d0(list) : null) != null || f(yVar) != null || e(yVar, resources) != null || d(yVar))));
    }

    public static final E c(E e10, l<? super E, Boolean> lVar) {
        for (E eH = e10.H(); eH != null; eH = eH.H()) {
            if (lVar.invoke(eH).booleanValue()) {
                return eH;
            }
        }
        return null;
    }

    public static final boolean d(y yVar) {
        p487y1.a aVar = (p487y1.a) r.a(yVar.f80189d, D.f80059J);
        K<C6557l> k10 = D.f80088y;
        C6562q c6562q = yVar.f80189d;
        C6557l c6557l = (C6557l) r.a(c6562q, k10);
        boolean z10 = aVar != null;
        if (((Boolean) r.a(c6562q, D.f80058I)) == null || (c6557l != null && c6557l.f80145a == 4)) {
            return z10;
        }
        return true;
    }

    public static final String e(y yVar, Resources resources) {
        Collection collection;
        CharSequence charSequence;
        int iH;
        Object objA = r.a(yVar.f80189d, D.f80067b);
        K<p487y1.a> k10 = D.f80059J;
        C6562q c6562q = yVar.f80189d;
        p487y1.a aVar = (p487y1.a) r.a(c6562q, k10);
        C6557l c6557l = (C6557l) r.a(c6562q, D.f80088y);
        if (aVar != null) {
            int i10 = a.f68043a[aVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new n();
                    }
                    if (objA == null) {
                        objA = resources.getString(R.string.indeterminate);
                    }
                } else if (c6557l != null && c6557l.f80145a == 2 && objA == null) {
                    objA = resources.getString(R.string.state_off);
                }
            } else if (c6557l != null && c6557l.f80145a == 2 && objA == null) {
                objA = resources.getString(R.string.state_on);
            }
        }
        Boolean bool = (Boolean) r.a(c6562q, D.f80058I);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((c6557l == null || c6557l.f80145a != 4) && objA == null) {
                objA = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        C6556k c6556k = (C6556k) r.a(c6562q, D.f80068c);
        if (c6556k != null) {
            if (c6556k != C6556k.f80141d) {
                if (objA == null) {
                    p425ui.a aVar2 = c6556k.f80143b;
                    float fFloatValue = Float.valueOf(aVar2.f76975b).floatValue();
                    float f10 = aVar2.f76974a;
                    float fFloatValue2 = fFloatValue - Float.valueOf(f10).floatValue() == 0.0f ? 0.0f : (c6556k.f80142a - Float.valueOf(f10).floatValue()) / (Float.valueOf(aVar2.f76975b).floatValue() - Float.valueOf(f10).floatValue());
                    if (fFloatValue2 < 0.0f) {
                        fFloatValue2 = 0.0f;
                    }
                    if (fFloatValue2 > 1.0f) {
                        fFloatValue2 = 1.0f;
                    }
                    if (fFloatValue2 == 0.0f) {
                        iH = 0;
                    } else {
                        iH = fFloatValue2 == 1.0f ? 100 : j.h(Math.round(fFloatValue2 * 100), 1, 99);
                    }
                    objA = resources.getString(R.string.template_percent, Integer.valueOf(iH));
                }
            } else if (objA == null) {
                objA = resources.getString(R.string.in_progress);
            }
        }
        K<C7015c> k11 = D.f80055F;
        if (c6562q.f80178a.b(k11)) {
            C6562q c6562qK = new y(yVar.f80186a, true, yVar.f80188c, c6562q).k();
            Collection collection2 = (Collection) r.a(c6562qK, D.f80066a);
            objA = ((collection2 == null || collection2.isEmpty()) && ((collection = (Collection) r.a(c6562qK, D.f80051B)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) r.a(c6562qK, k11)) == null || charSequence.length() == 0)) ? resources.getString(R.string.state_empty) : null;
        }
        return (String) objA;
    }

    public static final C7015c f(y yVar) {
        C6562q c6562q = yVar.f80189d;
        K<List<String>> k10 = D.f80066a;
        C7015c c7015c = (C7015c) r.a(c6562q, D.f80055F);
        List list = (List) r.a(yVar.f80189d, D.f80051B);
        return c7015c == null ? list != null ? (C7015c) v.d0(list) : null : c7015c;
    }
}
