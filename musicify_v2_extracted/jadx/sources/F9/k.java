package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import Re.c4;
import android.util.JsonReader;
import java.util.HashMap;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p509z3.C7058v;
import p509z3.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.g, C1004w.a, Tf.e, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4123a;

    public /* synthetic */ k(int i10) {
        this.f4123a = i10;
    }

    public static String b(long j10, String str, StringBuilder sb2) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String c(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static void d(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static void e(int i10, InterfaceC6988n interfaceC6988n, InterfaceC5563g.a.b bVar, InterfaceC6988n interfaceC6988n2, InterfaceC5563g.a.C0784a c0784a) {
        H1.a(interfaceC6988n, Integer.valueOf(i10), bVar);
        H1.b(interfaceC6988n2, c0784a);
    }

    public static void f(c4 c4Var) {
        c4Var.k().g();
        c4Var.j0();
    }

    public static void g(C6994q c6994q, boolean z10, boolean z11, boolean z12) {
        c6994q.Y(z10);
        c6994q.Y(z11);
        c6994q.Y(z12);
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) {
        return p521zg.a.a(jsonReader);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f4123a) {
            case 0:
                return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
            default:
                C7058v c7058v = (C7058v) obj;
                return c7058v.f86981a + ": " + c7058v.f86982b;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ k(InterfaceC1328b.a aVar, D d10) {
        this.f4123a = 1;
    }
}
