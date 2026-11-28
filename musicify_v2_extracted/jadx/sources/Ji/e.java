package Ji;

import I3.C1283d;
import Nj.C1709l;
import O.D0;
import Re.Q;
import V.InterfaceC2523n;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.F2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3143g;
import p377s6.O;
import p377s6.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9411a;

    public /* synthetic */ e(int i10) {
        this.f9411a = i10;
    }

    public static final long b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final boolean c(Object[] objArr, int i10, int i11, List list) {
        if (i11 == list.size()) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (l.c(objArr[i10 + i12], list.get(i12))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final String d(Object[] objArr, int i10, int i11, AbstractC3143g abstractC3143g) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == abstractC3143g) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static final Object e(Ve.k kVar, p150gi.c cVar) throws Exception {
        if (!kVar.n()) {
            C1709l c1709l = new C1709l(1, W.c(cVar));
            c1709l.s();
            kVar.c(p022ak.a.f29183a, new d(c1709l));
            Object objR = c1709l.r();
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return objR;
        }
        Exception excJ = kVar.j();
        if (excJ != null) {
            throw excJ;
        }
        if (!kVar.m()) {
            return kVar.k();
        }
        throw new CancellationException("Task " + kVar + " was cancelled normally.");
    }

    public static final int f(InterfaceC2523n interfaceC2523n, D0 d10) {
        return (int) (d10 == D0.Vertical ? interfaceC2523n.d() & 4294967295L : interfaceC2523n.d() >> 32);
    }

    public static final void g(Object[] objArr, int i10, int i11) {
        l.g(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static final void h(int i10, int i11, p088dk.e descriptor) {
        l.g(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.e(i13));
            }
            i12 >>>= 1;
        }
        String serialName = descriptor.h();
        l.g(serialName, "serialName");
        throw new p044bk.d(arrayList, arrayList.size() == 1 ? C1283d.e(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    public static final Class i(ClassLoader classLoader, String fqName) {
        l.g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void j(A2 a10, com.android.billingclient.api.d dVar, T t9, int i10, int i11) {
        int i12 = O.f75262a;
        t9.b(O.b(a10, i10, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED), i11);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f9411a) {
            case 3:
                return Boolean.valueOf(((I5) F5.f53437b.get()).b());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).U());
        }
    }
}
