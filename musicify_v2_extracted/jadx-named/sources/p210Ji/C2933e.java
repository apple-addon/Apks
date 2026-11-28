package p210Ji;

import bi.AbstractC10068g;
import com.android.billingclient.api.C10476d;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C16971F5;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC16992I5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import dk.InterfaceC18177e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p174I3.C2212d;
import p292Nj.C4111l;
import p293O.EnumC4150D0;
import p371Re.InterfaceC5193Q;
import p437V.InterfaceC6942n;
import p452Ve.AbstractC7201k;
import p553ak.ExecutorC8558a;
import p569bk.C10092d;
import p868s6.C23045O;
import p868s6.C23049T;

/* JADX INFO: renamed from: Ji.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2933e implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9523a;

    public /* synthetic */ C2933e(int i10) {
        this.f9523a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final long m4756b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4757c(Object[] objArr, int i10, int i11, List list) {
        if (i11 == list.size()) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (C19981l.m26521c(objArr[i10 + i12], list.get(i12))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final String m4758d(Object[] objArr, int i10, int i11, AbstractC10068g abstractC10068g) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == abstractC10068g) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m4759e(AbstractC7201k abstractC7201k, AbstractC18775c abstractC18775c) throws Exception {
        if (!abstractC7201k.mo9674n()) {
            C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
            c4111l.m6245s();
            abstractC7201k.mo9663c(ExecutorC8558a.f29599a, new C2932d(c4111l));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        }
        Exception excMo9670j = abstractC7201k.mo9670j();
        if (excMo9670j != null) {
            throw excMo9670j;
        }
        if (!abstractC7201k.mo9673m()) {
            return abstractC7201k.mo9671k();
        }
        throw new CancellationException("Task " + abstractC7201k + " was cancelled normally.");
    }

    /* JADX INFO: renamed from: f */
    public static final int m4760f(InterfaceC6942n interfaceC6942n, EnumC4150D0 enumC4150D0) {
        return (int) (enumC4150D0 == EnumC4150D0.Vertical ? interfaceC6942n.mo9292d() & 4294967295L : interfaceC6942n.mo9292d() >> 32);
    }

    /* JADX INFO: renamed from: g */
    public static final void m4761g(Object[] objArr, int i10, int i11) {
        C19981l.m26525g(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m4762h(int i10, int i11, InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.mo24198e(i13));
            }
            i12 >>>= 1;
        }
        String serialName = descriptor.mo24201h();
        C19981l.m26525g(serialName, "serialName");
        throw new C10092d(arrayList, arrayList.size() == 1 ? C2212d.m3578e(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    /* JADX INFO: renamed from: i */
    public static final Class m4763i(ClassLoader classLoader, String fqName) {
        C19981l.m26525g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m4764j(EnumC17302A2 enumC17302A2, C10476d c10476d, C23049T c23049t, int i10, int i11) {
        int i12 = C23045O.f76990a;
        c23049t.m29377b(C23045O.m29370b(enumC17302A2, i10, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), i11);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f9523a) {
            case 3:
                return Boolean.valueOf(((InterfaceC16992I5) C16971F5.f54878b.get()).mo20837b());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20907U());
        }
    }
}
