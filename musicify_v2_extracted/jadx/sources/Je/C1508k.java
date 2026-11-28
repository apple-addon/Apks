package Je;

import p519ze.C7096l;

/* JADX INFO: renamed from: Je.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1508k extends AbstractC1506i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7096l f9355a;

    public C1508k(C7096l c7096l) {
        this.f9355a = c7096l;
    }

    @Override // Je.AbstractC1506i
    public final Object a() {
        return this.f9355a;
    }

    @Override // Je.AbstractC1506i
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1508k) {
            return this.f9355a.equals(((C1508k) obj).f9355a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9355a.hashCode() + 1502476572;
    }

    public final String toString() {
        return F9.j.c("Optional.of(", this.f9355a.toString(), ")");
    }
}
