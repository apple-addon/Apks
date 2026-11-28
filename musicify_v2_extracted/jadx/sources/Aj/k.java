package Aj;

import Ei.InterfaceC1088v;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.f f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gj.n f519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection<p087dj.f> f520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<InterfaceC1088v, String> f521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f[] f522e;

    public k() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(p087dj.f fVar, Gj.n nVar, Collection<p087dj.f> collection, p308oi.l<? super InterfaceC1088v, String> lVar, f... fVarArr) {
        this.f518a = fVar;
        this.f519b = nVar;
        this.f520c = collection;
        this.f521d = lVar;
        this.f522e = fVarArr;
    }

    public /* synthetic */ k(p087dj.f fVar, f[] fVarArr) {
        this(fVar, fVarArr, h.f515a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(p087dj.f name, f[] fVarArr, p308oi.l<? super InterfaceC1088v, String> lVar) {
        this(name, null, null, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.l.g(name, "name");
    }

    public /* synthetic */ k(Set set, f[] fVarArr) {
        this(set, fVarArr, j.f517a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Collection<p087dj.f> nameList, f[] fVarArr, p308oi.l<? super InterfaceC1088v, String> lVar) {
        this(null, null, nameList, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.l.g(nameList, "nameList");
    }
}
