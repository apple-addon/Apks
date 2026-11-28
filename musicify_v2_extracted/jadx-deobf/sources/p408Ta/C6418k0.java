package p408Ta;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ta.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6418k0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC6399b.d f21592a;

    public C6418k0(AbstractC6399b.d dVar) {
        this.f21592a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6418k0) && C19981l.m26521c(this.f21592a, ((C6418k0) obj).f21592a);
    }

    public final int hashCode() {
        return this.f21592a.hashCode();
    }

    public final String toString() {
        return "PostProcessProperties(opacity=" + this.f21592a + ")";
    }
}
