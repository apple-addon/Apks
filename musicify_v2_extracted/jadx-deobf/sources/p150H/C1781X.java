package p150H;

import kotlin.jvm.internal.C19981l;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4274c;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1781X {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4274c f5753a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C4298l, C4298l> f5754b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2049E<C4298l> f5755c;

    public C1781X(InterfaceC2049E interfaceC2049E, InterfaceC4274c interfaceC4274c, InterfaceC21233l interfaceC21233l) {
        this.f5753a = interfaceC4274c;
        this.f5754b = interfaceC21233l;
        this.f5755c = interfaceC2049E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1781X)) {
            return false;
        }
        C1781X c1781x = (C1781X) obj;
        return C19981l.m26521c(this.f5753a, c1781x.f5753a) && C19981l.m26521c(this.f5754b, c1781x.f5754b) && C19981l.m26521c(this.f5755c, c1781x.f5755c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f5755c.hashCode() + ((this.f5754b.hashCode() + (this.f5753a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f5753a + ", size=" + this.f5754b + ", animationSpec=" + this.f5755c + ", clip=true)";
    }
}
