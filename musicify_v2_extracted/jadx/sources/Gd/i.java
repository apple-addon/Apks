package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f5367a;

    public i(h hVar) {
        this.f5367a = hVar;
    }

    @Override // Gd.s
    public final r a() {
        return this.f5367a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        h hVar = this.f5367a;
        if (hVar == null) {
            return sVar.a() == null;
        }
        return hVar.equals(sVar.a());
    }

    public final int hashCode() {
        h hVar = this.f5367a;
        return (hVar == null ? 0 : hVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f5367a + "}";
    }
}
