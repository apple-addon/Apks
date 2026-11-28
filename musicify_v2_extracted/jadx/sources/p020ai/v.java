package p020ai;

import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class v implements Comparable<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f29122a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(v vVar) {
        return l.h(this.f29122a & 255, vVar.f29122a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f29122a == ((v) obj).f29122a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f29122a);
    }

    public final String toString() {
        return String.valueOf(this.f29122a & 255);
    }
}
