package Re;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class K0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ G0 f17444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f17445b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1956o c1956oI = this.f17444a.i();
        String str = this.f17445b;
        P pH0 = c1956oI.h0(str);
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put("package_name", str);
        map.put("gmp_version", 118003L);
        if (pH0 != null) {
            String strH = pH0.h();
            if (strH != null) {
                map.put("app_version", strH);
            }
            map.put("app_version_int", Long.valueOf(pH0.y()));
            map.put("dynamite_version", Long.valueOf(pH0.N()));
        }
        return map;
    }
}
