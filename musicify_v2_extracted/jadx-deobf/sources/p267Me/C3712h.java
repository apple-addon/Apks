package p267Me;

import java.util.Objects;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7195e;

/* JADX INFO: renamed from: Me.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3712h extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f12615b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractRunnableC3709e f12616c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3718n f12617d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3712h(C3718n c3718n, C7202l c7202l, C7202l c7202l2, AbstractRunnableC3709e abstractRunnableC3709e) {
        super(c7202l);
        this.f12615b = c7202l2;
        this.f12616c = abstractRunnableC3709e;
        Objects.requireNonNull(c3718n);
        this.f12617d = c3718n;
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: b */
    public final void mo5196b() {
        final C3718n c3718n = this.f12617d;
        synchronized (c3718n.f12629f) {
            try {
                final C7202l c7202l = this.f12615b;
                c3718n.f12628e.add(c7202l);
                c7202l.f24506a.mo9662b(new InterfaceC7195e() { // from class: Me.g
                    @Override // p452Ve.InterfaceC7195e
                    /* JADX INFO: renamed from: b */
                    public final void mo388b(AbstractC7201k abstractC7201k) {
                        C3718n c3718n2 = c3718n;
                        C7202l c7202l2 = c7202l;
                        synchronized (c3718n2.f12629f) {
                            c3718n2.f12628e.remove(c7202l2);
                        }
                    }
                });
                if (c3718n.f12634k.getAndIncrement() > 0) {
                    c3718n.f12625b.m5730c("Already connected to the service.", new Object[0]);
                }
                C3718n.m5733b(c3718n, this.f12616c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
