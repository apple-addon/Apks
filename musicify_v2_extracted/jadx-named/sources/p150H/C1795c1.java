package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p170I.InterfaceC2049E;
import p295O1.C4296j;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1795c1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC19983n f5825a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2049E<C4296j> f5826b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1795c1(InterfaceC21233l<? super C4298l, C4296j> interfaceC21233l, InterfaceC2049E<C4296j> interfaceC2049E) {
        this.f5825a = (AbstractC19983n) interfaceC21233l;
        this.f5826b = interfaceC2049E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1795c1)) {
            return false;
        }
        C1795c1 c1795c1 = (C1795c1) obj;
        return this.f5825a.equals(c1795c1.f5825a) && this.f5826b.equals(c1795c1.f5826b);
    }

    public final int hashCode() {
        return this.f5826b.hashCode() + (this.f5825a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f5825a + ", animationSpec=" + this.f5826b + ')';
    }
}
