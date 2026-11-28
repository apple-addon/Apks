package p000A;

import android.os.Bundle;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import java.util.HashMap;
import p047C3.C0549w;
import p089E1.C0964Y;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0965Z;
import p195J3.InterfaceC2489b;
import p413Tf.InterfaceC6463e;
import p458W0.C7370e;
import p458W0.InterfaceC7374i;
import p985z1.C25672c;
import p987z3.C25744w;

/* JADX INFO: renamed from: A.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0002c implements InterfaceC0965Z, C0549w.a, InterfaceC7374i, AbstractC10469w.b, InterfaceC6463e {
    /* JADX INFO: renamed from: c */
    public static int m9c(int i10, String str) {
        return String.valueOf(str).length() + i10;
    }

    /* JADX INFO: renamed from: d */
    public static String m10d(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: e */
    public static void m11e(HashMap map, String str, Integer num, int i10, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i10));
    }

    @Override // p089E1.InterfaceC0965Z
    /* JADX INFO: renamed from: a */
    public C0964Y mo12a(C25672c c25672c) {
        return new C0964Y(c25672c, InterfaceC0942B.a.f3052a);
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C25744w.j jVar = (C25744w.j) obj;
        jVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable(C25744w.j.f89040h, jVar.f89047a);
        String str = jVar.f89048b;
        if (str != null) {
            bundle.putString(C25744w.j.f89041i, str);
        }
        String str2 = jVar.f89049c;
        if (str2 != null) {
            bundle.putString(C25744w.j.f89042j, str2);
        }
        int i10 = jVar.f89050d;
        if (i10 != 0) {
            bundle.putInt(C25744w.j.f89043k, i10);
        }
        int i11 = jVar.f89051e;
        if (i11 != 0) {
            bundle.putInt(C25744w.j.f89044l, i11);
        }
        String str3 = jVar.f89052f;
        if (str3 != null) {
            bundle.putString(C25744w.j.f89045m, str3);
        }
        String str4 = jVar.f89053g;
        if (str4 != null) {
            bundle.putString(C25744w.j.f89046n, str4);
        }
        return bundle;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryUpsellEpoxyController.buildModels$lambda$1$lambda$0(i10, i11, i12);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9826b(C7370e.f24986c, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
