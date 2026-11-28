package p750le;

import java.util.Objects;
import je.C19512b;
import ke.C19920a;
import ne.InterfaceC20848i;

/* JADX INFO: renamed from: le.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20327A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19512b f65977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20328B f65978b;

    public RunnableC20327A(C20328B c20328b, C19512b c19512b) {
        this.f65977a = c19512b;
        Objects.requireNonNull(c20328b);
        this.f65978b = c20328b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC20848i interfaceC20848i;
        C20328B c20328b = this.f65978b;
        C20385y c20385y = (C20385y) c20328b.f65984f.f66057k.get(c20328b.f65980b);
        if (c20385y == null) {
            return;
        }
        C19512b c19512b = this.f65977a;
        if (!c19512b.m25882a0()) {
            c20385y.m26857m(c19512b, null);
            return;
        }
        c20328b.f65983e = true;
        C19920a.f fVar = c20328b.f65979a;
        if (fVar.mo1503g()) {
            if (!c20328b.f65983e || (interfaceC20848i = c20328b.f65981c) == null) {
                return;
            }
            fVar.mo26394h(interfaceC20848i, c20328b.f65982d);
            return;
        }
        try {
            fVar.mo26394h(null, fVar.mo26395i());
        } catch (SecurityException unused) {
            fVar.mo26389a("Failed to get service from broker.");
            c20385y.m26857m(new C19512b(10, null, null), null);
        }
    }
}
