package Sa;

/* JADX INFO: renamed from: Sa.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2149x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2148w f19320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19321b;

    public C2149x(EnumC2148w enumC2148w, String str) {
        this.f19320a = enumC2148w;
        this.f19321b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2149x)) {
            return false;
        }
        C2149x c2149x = (C2149x) obj;
        return this.f19320a == c2149x.f19320a && kotlin.jvm.internal.l.c(this.f19321b, c2149x.f19321b);
    }

    public final int hashCode() {
        return this.f19321b.hashCode() + (this.f19320a.hashCode() * 31);
    }

    public final String toString() {
        return "InternalDebugSelectionState(selection=" + this.f19320a + ", selected=" + this.f19321b + ")";
    }
}
