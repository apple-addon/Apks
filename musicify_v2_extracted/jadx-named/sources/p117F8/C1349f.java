package p117F8;

import com.apple.android.music.metrics.C13335f;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: F8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1349f<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<String> f4095a;

    public C1349f(C19964F<String> c19964f) {
        this.f4095a = c19964f;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        C13335f.d it = (C13335f.d) obj;
        C19981l.m26525g(it, "it");
        ?? r10 = (T) it.m16943a();
        C19964F<String> c19964f = this.f4095a;
        c19964f.f64587a = r10;
        if (r10.equals("UNKNOWN") || c19964f.f64587a.equals("IWLAN")) {
            c19964f.f64587a = "";
        } else if (c19964f.f64587a.equals("LTE")) {
            c19964f.f64587a = "4G";
        }
    }
}
