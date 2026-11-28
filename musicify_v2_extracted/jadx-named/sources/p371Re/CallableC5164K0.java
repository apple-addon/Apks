package p371Re;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC5164K0 implements Callable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5144G0 f17668a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ String f17669b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C5326o c5326oM7605i = this.f17668a.m7605i();
        String str = this.f17669b;
        C5188P c5188pM7837h0 = c5326oM7605i.m7837h0(str);
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put("package_name", str);
        map.put("gmp_version", 118003L);
        if (c5188pM7837h0 != null) {
            String strM7558h = c5188pM7837h0.m7558h();
            if (strM7558h != null) {
                map.put("app_version", strM7558h);
            }
            map.put("app_version_int", Long.valueOf(c5188pM7837h0.m7575y()));
            map.put("dynamite_version", Long.valueOf(c5188pM7837h0.m7543N()));
        }
        return map;
    }
}
