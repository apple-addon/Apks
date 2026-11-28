package p420U1;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p499Y1.C7894g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6579x implements InterfaceC6571p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C6574s, Unit> f22110a;

    /* JADX INFO: renamed from: b */
    public final C6574s f22111b;

    public C6579x() {
        throw null;
    }

    public C6579x(InterfaceC21233l interfaceC21233l) {
        this.f22110a = interfaceC21233l;
        C6574s c6574s = new C6574s(null);
        interfaceC21233l.invoke(c6574s);
        this.f22111b = c6574s;
    }

    @Override // p420U1.InterfaceC6571p
    /* JADX INFO: renamed from: b */
    public void mo8876b(C6553G c6553g, List list) throws C7894g {
        this.f22111b.m8857a(c6553g);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6579x)) {
            return false;
        }
        return C19981l.m26521c(this.f22111b, ((C6579x) obj).f22111b);
    }

    public final int hashCode() {
        return this.f22111b.f22074a.hashCode();
    }
}
