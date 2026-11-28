package E1;

import F.C1094b;
import Gj.C1149a;
import O4.C1812w;
import S.C2068h1;
import android.app.Dialog;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.fragment.NavHostFragment;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.S5;
import com.google.android.gms.internal.measurement.V5;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Re.Q, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3074a;

    public /* synthetic */ M(int i10) {
        this.f3074a = i10;
    }

    public static final long b(int i10) {
        long j10 = (((long) i10) << 32) | (((long) 0) & 4294967295L);
        int i11 = p133g1.a.f58460F;
        return j10;
    }

    public static final void c(O0.i iVar, InterfaceC6988n interfaceC6988n) {
        C2068h1 c2068h1 = C2068h1.f18779a;
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        O0.i iVarC = O0.h.c(iVar, interfaceC6988n);
        J0 j0Q = interfaceC6988n.q();
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2068h1, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        interfaceC6988n.u();
    }

    public static final void d(C1094b c1094b, int i10) {
        kotlin.jvm.internal.l.g(c1094b, "<this>");
        c1094b.f3584a = new int[i10];
        c1094b.f3585b = new Object[i10];
    }

    public static final boolean e(InterfaceC6988n interfaceC6988n, int i10) {
        return ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getBoolean(i10);
    }

    public static final float f(InterfaceC6988n interfaceC6988n, int i10) {
        return ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getDimension(i10) / ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).getDensity();
    }

    public static final C1812w g(ComponentCallbacksC2867o componentCallbacksC2867o) {
        Dialog dialog;
        Window window;
        kotlin.jvm.internal.l.g(componentCallbacksC2867o, "<this>");
        for (ComponentCallbacksC2867o parentFragment = componentCallbacksC2867o; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostFragment) {
                return ((NavHostFragment) parentFragment).d1();
            }
            ComponentCallbacksC2867o componentCallbacksC2867o2 = parentFragment.getParentFragmentManager().f30903y;
            if (componentCallbacksC2867o2 instanceof NavHostFragment) {
                return ((NavHostFragment) componentCallbacksC2867o2).d1();
            }
        }
        View view = componentCallbacksC2867o.getView();
        if (view != null) {
            return O4.Q.a(view);
        }
        View decorView = null;
        DialogFragment dialogFragment = componentCallbacksC2867o instanceof DialogFragment ? (DialogFragment) componentCallbacksC2867o : null;
        if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        if (decorView != null) {
            return O4.Q.a(decorView);
        }
        throw new IllegalStateException(A.b.d("Fragment ", componentCallbacksC2867o, " does not have a NavController set"));
    }

    public static final C7015c h(L l) {
        C7015c c7015c = l.f3071a;
        c7015c.getClass();
        long j10 = l.f3072b;
        return c7015c.subSequence(p507z1.W.g(j10), p507z1.W.f(j10));
    }

    public static final C7015c i(L l, int i10) {
        C7015c c7015c = l.f3071a;
        long j10 = l.f3072b;
        int iF = p507z1.W.f(j10);
        int iF2 = p507z1.W.f(j10);
        int length = iF2 + i10;
        int i11 = (i10 ^ length) & (iF2 ^ length);
        C7015c c7015c2 = l.f3071a;
        if (i11 < 0) {
            length = c7015c2.f86347b.length();
        }
        return c7015c.subSequence(iF, Math.min(length, c7015c2.f86347b.length()));
    }

    public static final C7015c j(L l, int i10) {
        C7015c c7015c = l.f3071a;
        long j10 = l.f3072b;
        int iG = p507z1.W.g(j10);
        int i11 = iG - i10;
        if (((iG ^ i11) & (i10 ^ iG)) < 0) {
            i11 = 0;
        }
        return c7015c.subSequence(Math.max(0, i11), p507z1.W.g(j10));
    }

    public static final int k(C1094b c1094b, Object obj, int i10) {
        kotlin.jvm.internal.l.g(c1094b, "<this>");
        int i11 = c1094b.f3586c;
        if (i11 == 0) {
            return -1;
        }
        try {
            int iA = G.a.a(c1094b.f3586c, i10, c1094b.f3584a);
            if (iA < 0 || kotlin.jvm.internal.l.c(obj, c1094b.f3585b[iA])) {
                return iA;
            }
            int i12 = iA + 1;
            while (i12 < i11 && c1094b.f3584a[i12] == i10) {
                if (kotlin.jvm.internal.l.c(obj, c1094b.f3585b[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = iA - 1; i13 >= 0 && c1094b.f3584a[i13] == i10; i13--) {
                if (kotlin.jvm.internal.l.c(obj, c1094b.f3585b[i13])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static void l(Object obj) {
        if (Map.class.isInstance(obj)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("object argument must be a map.Object of class [");
        sb2.append(obj != null ? obj.getClass().getName() : "null");
        sb2.append("] must be an instance of ");
        sb2.append(Map.class);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static void m(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void n(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final long o(long j10, long j11) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) + ((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)))) & 4294967295L);
    }

    public static final void p(gk.z zVar, String str, Boolean bool) {
        kotlin.jvm.internal.l.g(zVar, "<this>");
        zVar.b(gk.m.a(bool), str);
    }

    public static final void q(gk.z zVar, String key, String str) {
        kotlin.jvm.internal.l.g(zVar, "<this>");
        kotlin.jvm.internal.l.g(key, "key");
        zVar.b(gk.m.c(str), key);
    }

    public static final void r(SparseArray sparseArray, SparseArray sparseArray2) {
        int size = sparseArray2.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.put(sparseArray2.keyAt(i10), sparseArray2.valueAt(i10));
        }
    }

    public static final long s(long j10) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j10 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final double t(long j10) {
        return ((j10 >>> 11) * ((double) com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) + (j10 & 2047);
    }

    public static final String u(int i10, long j10) {
        if (j10 >= 0) {
            C1149a.h(i10);
            String string = Long.toString(j10, i10);
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        C1149a.h(i10);
        String string2 = Long.toString(j12, i10);
        kotlin.jvm.internal.l.f(string2, "toString(...)");
        C1149a.h(i10);
        String string3 = Long.toString(j13, i10);
        kotlin.jvm.internal.l.f(string3, "toString(...)");
        return string2.concat(string3);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f3074a) {
            case 3:
                return Boolean.valueOf(((V5) S5.f53598b.get()).b());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).P());
        }
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }
}
