package p507z1;

import H.C1151a;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class a0 implements C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86336a;

    public a0(String str) {
        this.f86336a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return l.c(this.f86336a, ((a0) obj).f86336a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86336a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("UrlAnnotation(url="), this.f86336a, ')');
    }
}
