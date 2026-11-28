package p985z1;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: z1.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25671b0 extends AbstractC25667Z {

    /* JADX INFO: renamed from: a */
    public final String f88262a;

    public C25671b0(String str) {
        this.f88262a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C25671b0) {
            return C19981l.m26521c(this.f88262a, ((C25671b0) obj).f88262a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88262a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f88262a, ')');
    }
}
