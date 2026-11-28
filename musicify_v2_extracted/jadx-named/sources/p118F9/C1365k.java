package p118F9;

import android.util.JsonReader;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import java.util.HashMap;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p371Re.C5259c4;
import p413Tf.InterfaceC6463e;
import p786o1.InterfaceC21000g;
import p984z0.C25528H1;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p987z3.C25703D;
import p987z3.C25743v;
import p999zg.C25914a;

/* JADX INFO: renamed from: F9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1365k implements InterfaceC0875g, C0549w.a, InterfaceC6463e, C25914a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4138a;

    public /* synthetic */ C1365k(int i10) {
        this.f4138a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static String m2298b(long j10, String str, StringBuilder sb2) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m2299c(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m2300d(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: e */
    public static void m2301e(int i10, InterfaceC25604n interfaceC25604n, InterfaceC21000g.a.b bVar, InterfaceC25604n interfaceC25604n2, InterfaceC21000g.a.C26255a c26255a) {
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(i10), bVar);
        C25528H1.m31691b(interfaceC25604n2, c26255a);
    }

    /* JADX INFO: renamed from: f */
    public static void m2302f(C5259c4 c5259c4) {
        c5259c4.mo7590k().mo7517g();
        c5259c4.m7697j0();
    }

    /* JADX INFO: renamed from: g */
    public static void m2303g(C25613q c25613q, boolean z10, boolean z11, boolean z12) {
        c25613q.m31917Y(z10);
        c25613q.m31917Y(z11);
        c25613q.m31917Y(z12);
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) {
        return C25914a.m32255a(jsonReader);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f4138a) {
            case 0:
                return new C10530b((AbstractC10525l) obj);
            default:
                C25743v c25743v = (C25743v) obj;
                return c25743v.f88916a + ": " + c25743v.f88917b;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1365k(InterfaceC2489b.a aVar, C25703D c25703d) {
        this.f4138a = 1;
    }
}
