package p170I;

import kotlin.jvm.internal.C19981l;
import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2148s1<V extends AbstractC2146s> {

    /* JADX INFO: renamed from: a */
    public final V f6921a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2043B f6922b;

    public C2148s1() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2148s1(AbstractC2146s abstractC2146s, InterfaceC2043B interfaceC2043B) {
        this.f6921a = abstractC2146s;
        this.f6922b = interfaceC2043B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2148s1)) {
            return false;
        }
        C2148s1 c2148s1 = (C2148s1) obj;
        return C19981l.m26521c(this.f6921a, c2148s1.f6921a) && C19981l.m26521c(this.f6922b, c2148s1.f6922b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.f6922b.hashCode() + (this.f6921a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f6921a + ", easing=" + this.f6922b + ", arcMode=ArcMode(value=0))";
    }
}
