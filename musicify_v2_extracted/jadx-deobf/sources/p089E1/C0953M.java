package p089E1;

import android.app.Dialog;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.fragment.NavHostFragment;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17061S5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17082V5;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p108F.C1201b;
import p129G.C1476a;
import p149Gj.C1710a;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p298O4.C4360Q;
import p298O4.C4390w;
import p371Re.InterfaceC5193Q;
import p377S.C5595h1;
import p649g1.C18621a;
import p660gk.C18818m;
import p660gk.C18831z;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p808p1.C21471o0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0953M implements InterfaceC5193Q, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3077a;

    public /* synthetic */ C0953M(int i10) {
        this.f3077a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final long m1661b(int i10) {
        long j10 = (((long) i10) << 32) | (((long) 0) & 4294967295L);
        int i11 = C18621a.f60011F;
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static final void m1662c(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n) {
        C5595h1 c5595h1 = C5595h1.f19020a;
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, interfaceC25604n);
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5595h1, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        interfaceC25604n.mo31831u();
    }

    /* JADX INFO: renamed from: d */
    public static final void m1663d(C1201b c1201b, int i10) {
        C19981l.m26525g(c1201b, "<this>");
        c1201b.f3594a = new int[i10];
        c1201b.f3595b = new Object[i10];
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1664e(InterfaceC25604n interfaceC25604n, int i10) {
        return ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getBoolean(i10);
    }

    /* JADX INFO: renamed from: f */
    public static final float m1665f(InterfaceC25604n interfaceC25604n, int i10) {
        return ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getDimension(i10) / ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).getDensity();
    }

    /* JADX INFO: renamed from: g */
    public static final C4390w m1666g(ComponentCallbacksC9028o componentCallbacksC9028o) {
        Dialog dialog;
        Window window;
        C19981l.m26525g(componentCallbacksC9028o, "<this>");
        for (ComponentCallbacksC9028o parentFragment = componentCallbacksC9028o; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostFragment) {
                return ((NavHostFragment) parentFragment).m13112d1();
            }
            ComponentCallbacksC9028o componentCallbacksC9028o2 = parentFragment.getParentFragmentManager().f31362y;
            if (componentCallbacksC9028o2 instanceof NavHostFragment) {
                return ((NavHostFragment) componentCallbacksC9028o2).m13112d1();
            }
        }
        View view = componentCallbacksC9028o.getView();
        if (view != null) {
            return C4360Q.m6690a(view);
        }
        View decorView = null;
        DialogFragment dialogFragment = componentCallbacksC9028o instanceof DialogFragment ? (DialogFragment) componentCallbacksC9028o : null;
        if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        if (decorView != null) {
            return C4360Q.m6690a(decorView);
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", componentCallbacksC9028o, " does not have a NavController set"));
    }

    /* JADX INFO: renamed from: h */
    public static final C25672c m1667h(C0952L c0952l) {
        C25672c c25672c = c0952l.f3074a;
        c25672c.getClass();
        long j10 = c0952l.f3075b;
        return c25672c.subSequence(C25664W.m31991g(j10), C25664W.m31990f(j10));
    }

    /* JADX INFO: renamed from: i */
    public static final C25672c m1668i(C0952L c0952l, int i10) {
        C25672c c25672c = c0952l.f3074a;
        long j10 = c0952l.f3075b;
        int iM31990f = C25664W.m31990f(j10);
        int iM31990f2 = C25664W.m31990f(j10);
        int length = iM31990f2 + i10;
        int i11 = (i10 ^ length) & (iM31990f2 ^ length);
        C25672c c25672c2 = c0952l.f3074a;
        if (i11 < 0) {
            length = c25672c2.f88265b.length();
        }
        return c25672c.subSequence(iM31990f, Math.min(length, c25672c2.f88265b.length()));
    }

    /* JADX INFO: renamed from: j */
    public static final C25672c m1669j(C0952L c0952l, int i10) {
        C25672c c25672c = c0952l.f3074a;
        long j10 = c0952l.f3075b;
        int iM31991g = C25664W.m31991g(j10);
        int i11 = iM31991g - i10;
        if (((iM31991g ^ i11) & (i10 ^ iM31991g)) < 0) {
            i11 = 0;
        }
        return c25672c.subSequence(Math.max(0, i11), C25664W.m31991g(j10));
    }

    /* JADX INFO: renamed from: k */
    public static final int m1670k(C1201b c1201b, Object obj, int i10) {
        C19981l.m26525g(c1201b, "<this>");
        int i11 = c1201b.f3596c;
        if (i11 == 0) {
            return -1;
        }
        try {
            int iM2526a = C1476a.m2526a(c1201b.f3596c, i10, c1201b.f3594a);
            if (iM2526a < 0 || C19981l.m26521c(obj, c1201b.f3595b[iM2526a])) {
                return iM2526a;
            }
            int i12 = iM2526a + 1;
            while (i12 < i11 && c1201b.f3594a[i12] == i10) {
                if (C19981l.m26521c(obj, c1201b.f3595b[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = iM2526a - 1; i13 >= 0 && c1201b.f3594a[i13] == i10; i13--) {
                if (C19981l.m26521c(obj, c1201b.f3595b[i13])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m1671l(Object obj) {
        if (Map.class.isInstance(obj)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("object argument must be a map.Object of class [");
        sb2.append(obj != null ? obj.getClass().getName() : "null");
        sb2.append("] must be an instance of ");
        sb2.append(Map.class);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: m */
    public static void m1672m(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m1673n(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final long m1674o(long j10, long j11) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) + ((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: p */
    public static final void m1675p(C18831z c18831z, String str, Boolean bool) {
        C19981l.m26525g(c18831z, "<this>");
        c18831z.m25080b(C18818m.m25059a(bool), str);
    }

    /* JADX INFO: renamed from: q */
    public static final void m1676q(C18831z c18831z, String key, String str) {
        C19981l.m26525g(c18831z, "<this>");
        C19981l.m26525g(key, "key");
        c18831z.m25080b(C18818m.m25061c(str), key);
    }

    /* JADX INFO: renamed from: r */
    public static final void m1677r(SparseArray sparseArray, SparseArray sparseArray2) {
        int size = sparseArray2.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.put(sparseArray2.keyAt(i10), sparseArray2.valueAt(i10));
        }
    }

    /* JADX INFO: renamed from: s */
    public static final long m1678s(long j10) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j10 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    /* JADX INFO: renamed from: t */
    public static final double m1679t(long j10) {
        return ((j10 >>> 11) * ((double) C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) + (j10 & 2047);
    }

    /* JADX INFO: renamed from: u */
    public static final String m1680u(int i10, long j10) {
        if (j10 >= 0) {
            C1710a.m2894h(i10);
            String string = Long.toString(j10, i10);
            C19981l.m26524f(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        C1710a.m2894h(i10);
        String string2 = Long.toString(j12, i10);
        C19981l.m26524f(string2, "toString(...)");
        C1710a.m2894h(i10);
        String string3 = Long.toString(j13, i10);
        C19981l.m26524f(string3, "toString(...)");
        return string2.concat(string3);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3077a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17082V5) C17061S5.f55041b.get()).mo21336b());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20902P());
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public /* bridge */ /* synthetic */ void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }
}
