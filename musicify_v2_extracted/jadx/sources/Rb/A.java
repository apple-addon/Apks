package Rb;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<String>> f16964b;

    public A() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return kotlin.jvm.internal.l.c(this.f16963a, a10.f16963a) && kotlin.jvm.internal.l.c(this.f16964b, a10.f16964b);
    }

    public final int hashCode() {
        String str = this.f16963a;
        return this.f16964b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ShelfDisplay(key=" + this.f16963a + ", variants=" + this.f16964b + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public A(String str, Map<String, ? extends List<String>> variants) {
        kotlin.jvm.internal.l.g(variants, "variants");
        this.f16963a = str;
        this.f16964b = variants;
    }

    public /* synthetic */ A(String str, int i10) {
        this((i10 & 1) != 0 ? null : str, p042bi.y.f36259a);
    }
}
