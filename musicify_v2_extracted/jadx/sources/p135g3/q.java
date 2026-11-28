package p135g3;

import X2.k;
import X2.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f58580a = s.a.f25535a;

    @Override // X2.k
    public final s a() {
        return this.f58580a;
    }

    @Override // X2.k
    public final k b() {
        q qVar = new q();
        qVar.f58580a = this.f58580a;
        return qVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f58580a = sVar;
    }

    public final String toString() {
        return "EmittableSpacer(modifier=" + this.f58580a + ')';
    }
}
