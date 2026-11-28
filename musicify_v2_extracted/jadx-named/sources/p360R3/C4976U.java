package p360R3;

import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.InterfaceC8180J;
import p987z3.C25701B;

/* JADX INFO: renamed from: R3.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4976U extends C25701B {

    /* JADX INFO: renamed from: c */
    public final AbstractC6765E<InterfaceC8180J> f16909c;

    public C4976U(String str, C6809l0 c6809l0) {
        super(str, null, false, 1);
        this.f16909c = AbstractC6765E.m9125y(c6809l0);
    }

    @Override // p987z3.C25701B, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        AbstractC6765E<InterfaceC8180J> abstractC6765E = this.f16909c;
        if (abstractC6765E.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + abstractC6765E;
    }
}
