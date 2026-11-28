package Di;

import Ei.InterfaceC1072e;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends Dj.a.b<InterfaceC1072e, t.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F<t.a> f2963b;

    public v(String str, F<t.a> f10) {
        this.f2962a = str;
        this.f2963b = f10;
    }

    @Override // Dj.a.d
    public final Object a() {
        t.a aVar = this.f2963b.f62969a;
        return aVar == null ? t.a.NOT_CONSIDERED : aVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v6, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v7, types: [Di.t$a, T] */
    @Override // Dj.a.d
    public final boolean c(Object obj) {
        InterfaceC1072e javaClassDescriptor = (InterfaceC1072e) obj;
        kotlin.jvm.internal.l.g(javaClassDescriptor, "javaClassDescriptor");
        String strP = com.apple.android.music.library3.librarypin.p.p(javaClassDescriptor, this.f2962a);
        boolean zContains = y.f2967b.contains(strP);
        F<t.a> f10 = this.f2963b;
        if (zContains) {
            f10.f62969a = t.a.HIDDEN;
        } else if (y.f2969d.contains(strP)) {
            f10.f62969a = t.a.VISIBLE;
        } else if (y.f2968c.contains(strP)) {
            f10.f62969a = t.a.DEPRECATED_LIST_METHODS;
        } else if (y.f2966a.contains(strP)) {
            f10.f62969a = t.a.DROP;
        }
        return f10.f62969a == null;
    }
}
