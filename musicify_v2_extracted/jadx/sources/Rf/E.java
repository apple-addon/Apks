package Rf;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f18250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.o f18251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2018d f18252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C2018d c2018d, Ve.l lVar, Ve.l lVar2, Mf.o oVar) {
        super(lVar);
        this.f18250b = lVar2;
        this.f18251c = oVar;
        Objects.requireNonNull(c2018d);
        this.f18252d = c2018d;
    }

    @Override // Rf.C
    public final void b() {
        C2018d c2018d = this.f18252d;
        synchronized (c2018d.f18264f) {
            try {
                Ve.l lVar = this.f18250b;
                c2018d.f18263e.add(lVar);
                lVar.f24187a.b(new E8.h(c2018d, lVar));
                if (c2018d.l.getAndIncrement() > 0) {
                    c2018d.f18260b.b("Already connected to the service.", new Object[0]);
                }
                C2018d.b(c2018d, this.f18251c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
