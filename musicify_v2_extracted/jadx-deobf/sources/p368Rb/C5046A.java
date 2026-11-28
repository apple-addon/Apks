package p368Rb;

import bi.C10086y;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Rb.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5046A {

    /* JADX INFO: renamed from: a */
    public final String f17179a;

    /* JADX INFO: renamed from: b */
    public final Map<String, List<String>> f17180b;

    public C5046A() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5046A)) {
            return false;
        }
        C5046A c5046a = (C5046A) obj;
        return C19981l.m26521c(this.f17179a, c5046a.f17179a) && C19981l.m26521c(this.f17180b, c5046a.f17180b);
    }

    public final int hashCode() {
        String str = this.f17179a;
        return this.f17180b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ShelfDisplay(key=" + this.f17179a + ", variants=" + this.f17180b + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5046A(String str, Map<String, ? extends List<String>> variants) {
        C19981l.m26525g(variants, "variants");
        this.f17179a = str;
        this.f17180b = variants;
    }

    public /* synthetic */ C5046A(String str, int i10) {
        this((i10 & 1) != 0 ? null : str, C10086y.f36820a);
    }
}
