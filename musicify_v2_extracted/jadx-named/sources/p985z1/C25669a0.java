package p985z1;

import ai.InterfaceC8527d;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: z1.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C25669a0 implements C25672c.a {

    /* JADX INFO: renamed from: a */
    public final String f88254a;

    public C25669a0(String str) {
        this.f88254a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C25669a0) {
            return C19981l.m26521c(this.f88254a, ((C25669a0) obj).f88254a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88254a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("UrlAnnotation(url="), this.f88254a, ')');
    }
}
