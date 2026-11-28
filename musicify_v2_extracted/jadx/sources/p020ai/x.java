package p020ai;

import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class x implements Comparable<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29126a;

    public /* synthetic */ x(int i10) {
        this.f29126a = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(x xVar) {
        return l.h(this.f29126a ^ Integer.MIN_VALUE, xVar.f29126a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f29126a == ((x) obj).f29126a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29126a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f29126a) & 4294967295L);
    }
}
