package p305Ob;

import android.os.Build;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p067D1.C0767v;
import p195J3.C2495e;

/* JADX INFO: renamed from: Ob.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4440b implements InterfaceC4441c {
    @Override // p305Ob.InterfaceC4441c
    /* JADX INFO: renamed from: a */
    public final String mo6758a(C20306a c20306a) {
        String strM3980a;
        c20306a.m26777b();
        c20306a.m26786l();
        c20306a.m26783h();
        String RELEASE = Build.VERSION.RELEASE;
        C19981l.m26524f(RELEASE, "RELEASE");
        if (RELEASE.length() > 0) {
            c20306a.m26783h();
            C19981l.m26524f(RELEASE, "RELEASE");
            strM3980a = "Music/7.0.3 Android/".concat(RELEASE);
        } else {
            strM3980a = "Music/7.0.3";
        }
        if (c20306a.m26778c().length() > 0) {
            strM3980a = C2495e.m3980a(strM3980a, " model/", c20306a.m26778c());
        }
        c20306a.m26785k();
        String str = strM3980a + " build/1626";
        int iM16343a = C0767v.m1394e().m26796h().f65952a.m16343a();
        if (iM16343a == 0) {
            return str;
        }
        return str + " (dt:" + iM16343a + ")";
    }
}
