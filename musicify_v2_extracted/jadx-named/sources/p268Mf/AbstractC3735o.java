package p268Mf;

import java.util.Objects;
import p372Rf.AbstractRunnableC5397C;
import p372Rf.C5406e;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3735o extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3736p f12663b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3735o(C3736p c3736p, C7202l c7202l) {
        super(c7202l);
        Objects.requireNonNull(c3736p);
        this.f12663b = c3736p;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: a */
    public final void mo5750a(Exception exc) {
        if (!(exc instanceof C5406e)) {
            super.mo5750a(exc);
        } else if (C3736p.m5753c(this.f12663b)) {
            super.mo5750a(new C3721a(-2, exc));
        } else {
            super.mo5750a(new C3721a(-9, exc));
        }
    }
}
