package p032Ba;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ba.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0326l0 {

    /* JADX INFO: renamed from: c */
    public static final C0326l0 f1142c = new C0326l0(new C0324k0(0), false);

    /* JADX INFO: renamed from: a */
    public final boolean f1143a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Integer> f1144b;

    public C0326l0(InterfaceC21222a interfaceC21222a, boolean z10) {
        this.f1143a = z10;
        this.f1144b = interfaceC21222a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0326l0)) {
            return false;
        }
        C0326l0 c0326l0 = (C0326l0) obj;
        return this.f1143a == c0326l0.f1143a && C19981l.m26521c(this.f1144b, c0326l0.f1144b);
    }

    public final int hashCode() {
        return this.f1144b.hashCode() + (Boolean.hashCode(this.f1143a) * 31);
    }

    public final String toString() {
        return "FloatingElementColorScheme(isDark=" + this.f1143a + ", calculatedBackgroundColor=" + this.f1144b + ")";
    }
}
