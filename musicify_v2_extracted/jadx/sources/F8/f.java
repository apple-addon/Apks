package F8;

import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<String> f4080a;

    public f(F<String> f10) {
        this.f4080a = f10;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    @Override // Dh.e
    public final void accept(Object obj) {
        com.apple.android.music.metrics.f.d it = (com.apple.android.music.metrics.f.d) obj;
        l.g(it, "it");
        ?? r10 = (T) it.a();
        F<String> f10 = this.f4080a;
        f10.f62969a = r10;
        if (r10.equals("UNKNOWN") || f10.f62969a.equals("IWLAN")) {
            f10.f62969a = "";
        } else if (f10.f62969a.equals("LTE")) {
            f10.f62969a = "4G";
        }
    }
}
