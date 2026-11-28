package p506z0;

import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z0.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7010y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86217a;

    public C7010y0(String str) {
        this.f86217a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7010y0) && l.c(this.f86217a, ((C7010y0) obj).f86217a);
    }

    public final int hashCode() {
        return this.f86217a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("OpaqueKey(key="), this.f86217a, ')');
    }
}
