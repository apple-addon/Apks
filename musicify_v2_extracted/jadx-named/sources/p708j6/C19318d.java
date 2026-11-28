package p708j6;

import kotlin.jvm.internal.C19981l;
import p483X5.C7672k;

/* JADX INFO: renamed from: j6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19318d implements InterfaceC19322h {

    /* JADX INFO: renamed from: a */
    public final C19321g f61793a;

    public C19318d(C19321g c19321g) {
        this.f61793a = c19321g;
    }

    @Override // p708j6.InterfaceC19322h
    /* JADX INFO: renamed from: a */
    public final Object mo10388a(C7672k c7672k) {
        return this.f61793a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19318d) {
            return C19981l.m26521c(this.f61793a, ((C19318d) obj).f61793a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61793a.hashCode();
    }
}
