package Me;

import Ve.InterfaceC2602e;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f12464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f12465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, Ve.l lVar, Ve.l lVar2, e eVar) {
        super(lVar);
        this.f12463b = lVar2;
        this.f12464c = eVar;
        Objects.requireNonNull(nVar);
        this.f12465d = nVar;
    }

    @Override // Me.e
    public final void b() {
        final n nVar = this.f12465d;
        synchronized (nVar.f12477f) {
            try {
                final Ve.l lVar = this.f12463b;
                nVar.f12476e.add(lVar);
                lVar.f24187a.b(new InterfaceC2602e() { // from class: Me.g
                    @Override // Ve.InterfaceC2602e
                    public final void b(Ve.k kVar) {
                        n nVar2 = nVar;
                        Ve.l lVar2 = lVar;
                        synchronized (nVar2.f12477f) {
                            nVar2.f12476e.remove(lVar2);
                        }
                    }
                });
                if (nVar.f12482k.getAndIncrement() > 0) {
                    nVar.f12473b.c("Already connected to the service.", new Object[0]);
                }
                n.b(nVar, this.f12464c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
