package A;

import C3.C1004w;
import E1.B;
import E1.Y;
import E1.Z;
import J3.InterfaceC1328b;
import W0.i;
import android.os.Bundle;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import java.util.HashMap;
import p507z1.C7015c;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Z, C1004w.a, i, AbstractC3245w.b, Tf.e {
    public static int c(int i10, String str) {
        return String.valueOf(str).length() + i10;
    }

    public static String d(String str, String str2) {
        return str + str2;
    }

    public static void e(HashMap map, String str, Integer num, int i10, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i10));
    }

    @Override // E1.Z
    public Y a(C7015c c7015c) {
        return new Y(c7015c, B.a.f3049a);
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        C7059w.j jVar = (C7059w.j) obj;
        jVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable(C7059w.j.f87100h, jVar.f87106a);
        String str = jVar.f87107b;
        if (str != null) {
            bundle.putString(C7059w.j.f87101i, str);
        }
        String str2 = jVar.f87108c;
        if (str2 != null) {
            bundle.putString(C7059w.j.f87102j, str2);
        }
        int i10 = jVar.f87109d;
        if (i10 != 0) {
            bundle.putInt(C7059w.j.f87103k, i10);
        }
        int i11 = jVar.f87110e;
        if (i11 != 0) {
            bundle.putInt(C7059w.j.l, i11);
        }
        String str3 = jVar.f87111f;
        if (str3 != null) {
            bundle.putString(C7059w.j.f87104m, str3);
        }
        String str4 = jVar.f87112g;
        if (str4 != null) {
            bundle.putString(C7059w.j.f87105n, str4);
        }
        return bundle;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryUpsellEpoxyController.buildModels$lambda$1$lambda$0(i10, i11, i12);
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.b(W0.e.f24664c, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
