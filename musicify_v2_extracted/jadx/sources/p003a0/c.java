package p003a0;

import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28632a;

    public c(float f10) {
        this.f28632a = f10;
    }

    @Override // p003a0.b
    public final float a(long j10, O1.c cVar) {
        return cVar.A1(this.f28632a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && f.e(this.f28632a, ((c) obj).f28632a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f28632a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f28632a + ".dp)";
    }
}
