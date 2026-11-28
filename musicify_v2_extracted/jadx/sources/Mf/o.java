package Mf;

import Rf.C;
import Rf.C2019e;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f12510b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Ve.l lVar) {
        super(lVar);
        Objects.requireNonNull(pVar);
        this.f12510b = pVar;
    }

    @Override // Rf.C
    public final void a(Exception exc) {
        if (!(exc instanceof C2019e)) {
            super.a(exc);
        } else if (p.c(this.f12510b)) {
            super.a(new a(-2, exc));
        } else {
            super.a(new a(-9, exc));
        }
    }
}
