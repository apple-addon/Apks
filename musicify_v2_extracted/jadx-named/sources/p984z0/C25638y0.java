package p984z0;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: z0.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25638y0 {

    /* JADX INFO: renamed from: a */
    public final String f88132a;

    public C25638y0(String str) {
        this.f88132a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C25638y0) && C19981l.m26521c(this.f88132a, ((C25638y0) obj).f88132a);
    }

    public final int hashCode() {
        return this.f88132a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("OpaqueKey(key="), this.f88132a, ')');
    }
}
