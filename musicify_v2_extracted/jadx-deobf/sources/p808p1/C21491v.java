package p808p1;

import ai.C8537n;
import android.content.res.Resources;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.Collection;
import java.util.List;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p902ui.C23530a;
import p902ui.C23539j;
import p921w1.C24244C;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24270k;
import p921w1.C24271l;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.C24284y;
import p964y1.EnumC25271a;
import p985z1.C25672c;

/* JADX INFO: renamed from: p1.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21491v {

    /* JADX INFO: renamed from: p1.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69730a;

        static {
            int[] iArr = new int[EnumC25271a.values().length];
            try {
                iArr[EnumC25271a.f86678On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25271a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25271a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69730a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m28197a(C24284y c24284y) {
        return !c24284y.m30504k().f82005a.m2070b(C24245D.f81897i);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m28198b(C24284y c24284y, Resources resources) {
        List list = (List) C24277r.m30491a(c24284y.f82016d, C24245D.f81889a);
        return !C24244C.m30459c(c24284y) && (c24284y.f82016d.f82007c || (c24284y.m30508o() && ((list != null ? (String) C10083v.m14448d0(list) : null) != null || m28202f(c24284y) != null || m28201e(c24284y, resources) != null || m28200d(c24284y))));
    }

    /* JADX INFO: renamed from: c */
    public static final C20956E m28199c(C20956E c20956e, InterfaceC21233l<? super C20956E, Boolean> interfaceC21233l) {
        for (C20956E c20956eM27563H = c20956e.m27563H(); c20956eM27563H != null; c20956eM27563H = c20956eM27563H.m27563H()) {
            if (interfaceC21233l.invoke(c20956eM27563H).booleanValue()) {
                return c20956eM27563H;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m28200d(C24284y c24284y) {
        EnumC25271a enumC25271a = (EnumC25271a) C24277r.m30491a(c24284y.f82016d, C24245D.f81882J);
        C24252K<C24271l> c24252k = C24245D.f81913y;
        C24276q c24276q = c24284y.f82016d;
        C24271l c24271l = (C24271l) C24277r.m30491a(c24276q, c24252k);
        boolean z10 = enumC25271a != null;
        if (((Boolean) C24277r.m30491a(c24276q, C24245D.f81881I)) == null || (c24271l != null && c24271l.f81970a == 4)) {
            return z10;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final String m28201e(C24284y c24284y, Resources resources) {
        Collection collection;
        CharSequence charSequence;
        int iM29860h;
        Object objM30491a = C24277r.m30491a(c24284y.f82016d, C24245D.f81890b);
        C24252K<EnumC25271a> c24252k = C24245D.f81882J;
        C24276q c24276q = c24284y.f82016d;
        EnumC25271a enumC25271a = (EnumC25271a) C24277r.m30491a(c24276q, c24252k);
        C24271l c24271l = (C24271l) C24277r.m30491a(c24276q, C24245D.f81913y);
        if (enumC25271a != null) {
            int i10 = a.f69730a[enumC25271a.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    if (objM30491a == null) {
                        objM30491a = resources.getString(R.string.indeterminate);
                    }
                } else if (c24271l != null && c24271l.f81970a == 2 && objM30491a == null) {
                    objM30491a = resources.getString(R.string.state_off);
                }
            } else if (c24271l != null && c24271l.f81970a == 2 && objM30491a == null) {
                objM30491a = resources.getString(R.string.state_on);
            }
        }
        Boolean bool = (Boolean) C24277r.m30491a(c24276q, C24245D.f81881I);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((c24271l == null || c24271l.f81970a != 4) && objM30491a == null) {
                objM30491a = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        C24270k c24270k = (C24270k) C24277r.m30491a(c24276q, C24245D.f81891c);
        if (c24270k != null) {
            if (c24270k != C24270k.f81966d) {
                if (objM30491a == null) {
                    C23530a c23530a = c24270k.f81968b;
                    float fFloatValue = Float.valueOf(c23530a.f78731b).floatValue();
                    float f10 = c23530a.f78730a;
                    float fFloatValue2 = fFloatValue - Float.valueOf(f10).floatValue() == 0.0f ? 0.0f : (c24270k.f81967a - Float.valueOf(f10).floatValue()) / (Float.valueOf(c23530a.f78731b).floatValue() - Float.valueOf(f10).floatValue());
                    if (fFloatValue2 < 0.0f) {
                        fFloatValue2 = 0.0f;
                    }
                    if (fFloatValue2 > 1.0f) {
                        fFloatValue2 = 1.0f;
                    }
                    if (fFloatValue2 == 0.0f) {
                        iM29860h = 0;
                    } else {
                        iM29860h = fFloatValue2 == 1.0f ? 100 : C23539j.m29860h(Math.round(fFloatValue2 * 100), 1, 99);
                    }
                    objM30491a = resources.getString(R.string.template_percent, Integer.valueOf(iM29860h));
                }
            } else if (objM30491a == null) {
                objM30491a = resources.getString(R.string.in_progress);
            }
        }
        C24252K<C25672c> c24252k2 = C24245D.f81878F;
        if (c24276q.f82005a.m2070b(c24252k2)) {
            C24276q c24276qM30504k = new C24284y(c24284y.f82013a, true, c24284y.f82015c, c24276q).m30504k();
            Collection collection2 = (Collection) C24277r.m30491a(c24276qM30504k, C24245D.f81889a);
            objM30491a = ((collection2 == null || collection2.isEmpty()) && ((collection = (Collection) C24277r.m30491a(c24276qM30504k, C24245D.f81874B)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) C24277r.m30491a(c24276qM30504k, c24252k2)) == null || charSequence.length() == 0)) ? resources.getString(R.string.state_empty) : null;
        }
        return (String) objM30491a;
    }

    /* JADX INFO: renamed from: f */
    public static final C25672c m28202f(C24284y c24284y) {
        C24276q c24276q = c24284y.f82016d;
        C24252K<List<String>> c24252k = C24245D.f81889a;
        C25672c c25672c = (C25672c) C24277r.m30491a(c24276q, C24245D.f81878F);
        List list = (List) C24277r.m30491a(c24284y.f82016d, C24245D.f81874B);
        return c25672c == null ? list != null ? (C25672c) C10083v.m14448d0(list) : null : c25672c;
    }
}
