package p372Rf;

import java.util.Objects;
import p096E8.C1037h;
import p268Mf.AbstractC3735o;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Rf.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5399E extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f18486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC3735o f18487c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5405d f18488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5399E(C5405d c5405d, C7202l c7202l, C7202l c7202l2, AbstractC3735o abstractC3735o) {
        super(c7202l);
        this.f18486b = c7202l2;
        this.f18487c = abstractC3735o;
        Objects.requireNonNull(c5405d);
        this.f18488d = c5405d;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        C5405d c5405d = this.f18488d;
        synchronized (c5405d.f18500f) {
            try {
                C7202l c7202l = this.f18486b;
                c5405d.f18499e.add(c7202l);
                c7202l.f24506a.mo9662b(new C1037h(c5405d, c7202l));
                if (c5405d.f18506l.getAndIncrement() > 0) {
                    c5405d.f18496b.m8026b("Already connected to the service.", new Object[0]);
                }
                C5405d.m8028b(c5405d, this.f18487c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
