package p084Di;

import com.apple.android.music.library3.librarypin.C13018p;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0904a;
import p106Ei.InterfaceC1138e;

/* JADX INFO: renamed from: Di.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0899v extends C0904a.b<InterfaceC1138e, C0897t.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f2965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<C0897t.a> f2966b;

    public C0899v(String str, C19964F<C0897t.a> c19964f) {
        this.f2965a = str;
        this.f2966b = c19964f;
    }

    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: a */
    public final Object mo1555a() {
        C0897t.a aVar = this.f2966b.f64587a;
        return aVar == null ? C0897t.a.NOT_CONSIDERED : aVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v6, types: [Di.t$a, T] */
    /* JADX WARN: Type inference failed for: r2v7, types: [Di.t$a, T] */
    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: c */
    public final boolean mo1556c(Object obj) {
        InterfaceC1138e javaClassDescriptor = (InterfaceC1138e) obj;
        C19981l.m26525g(javaClassDescriptor, "javaClassDescriptor");
        String strM16753p = C13018p.m16753p(javaClassDescriptor, this.f2965a);
        boolean zContains = C0902y.f2970b.contains(strM16753p);
        C19964F<C0897t.a> c19964f = this.f2966b;
        if (zContains) {
            c19964f.f64587a = C0897t.a.HIDDEN;
        } else if (C0902y.f2972d.contains(strM16753p)) {
            c19964f.f64587a = C0897t.a.VISIBLE;
        } else if (C0902y.f2971c.contains(strM16753p)) {
            c19964f.f64587a = C0897t.a.DEPRECATED_LIST_METHODS;
        } else if (C0902y.f2969a.contains(strM16753p)) {
            c19964f.f64587a = C0897t.a.DROP;
        }
        return c19964f.f64587a == null;
    }
}
