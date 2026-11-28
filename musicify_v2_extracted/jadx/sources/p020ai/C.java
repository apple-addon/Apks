package p020ai;

import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class C implements Comparable<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f29093a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C c10) {
        return l.h(this.f29093a & 65535, c10.f29093a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f29093a == ((C) obj).f29093a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f29093a);
    }

    public final String toString() {
        return String.valueOf(this.f29093a & 65535);
    }
}
