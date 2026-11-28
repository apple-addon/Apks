package p985z1;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p150H.C1787a;

/* JADX INFO: renamed from: z1.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25656N implements C25672c.a {

    /* JADX INFO: renamed from: a */
    public final String f88218a;

    public final boolean equals(Object obj) {
        if (obj instanceof C25656N) {
            return C19981l.m26521c(this.f88218a, ((C25656N) obj).f88218a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88218a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("StringAnnotation(value="), this.f88218a, ')');
    }
}
