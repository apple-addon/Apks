package p206Je;

import p118F9.C1364j;
import p997ze.C25890l;

/* JADX INFO: renamed from: Je.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2900k extends AbstractC2898i {

    /* JADX INFO: renamed from: a */
    public final C25890l f9467a;

    public C2900k(C25890l c25890l) {
        this.f9467a = c25890l;
    }

    @Override // p206Je.AbstractC2898i
    /* JADX INFO: renamed from: a */
    public final Object mo4730a() {
        return this.f9467a;
    }

    @Override // p206Je.AbstractC2898i
    /* JADX INFO: renamed from: b */
    public final boolean mo4731b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2900k) {
            return this.f9467a.equals(((C2900k) obj).f9467a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9467a.hashCode() + 1502476572;
    }

    public final String toString() {
        return C1364j.m2297c("Optional.of(", this.f9467a.toString(), ")");
    }
}
