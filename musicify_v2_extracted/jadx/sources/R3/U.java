package R3;

import Uf.l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U extends p509z3.B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.E<Z3.J> f16699c;

    public U(String str, l0 l0Var) {
        super(str, null, false, 1);
        this.f16699c = Uf.E.y(l0Var);
    }

    @Override // p509z3.B, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        Uf.E<Z3.J> e10 = this.f16699c;
        if (e10.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + e10;
    }
}
