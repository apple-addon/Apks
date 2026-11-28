package p395Si;

import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p903uj.AbstractC23547H;
import p903uj.EnumC23588l0;

/* JADX INFO: renamed from: Si.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6208a {

    /* JADX INFO: renamed from: a */
    public final Set f20916a;

    /* JADX INFO: renamed from: b */
    public final EnumC23588l0 f20917b;

    /* JADX INFO: renamed from: c */
    public final EnumC6209b f20918c;

    /* JADX INFO: renamed from: d */
    public final boolean f20919d;

    /* JADX INFO: renamed from: e */
    public final boolean f20920e;

    /* JADX INFO: renamed from: f */
    public final Set<InterfaceC1143g0> f20921f;

    /* JADX INFO: renamed from: g */
    public final AbstractC23547H f20922g;

    public /* synthetic */ C6208a(EnumC23588l0 enumC23588l0, boolean z10, boolean z11, Set set, int i10) {
        this(enumC23588l0, EnumC6209b.INFLEXIBLE, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, null);
    }

    /* JADX INFO: renamed from: a */
    public static C6208a m8480a(C6208a c6208a, EnumC6209b enumC6209b, boolean z10, Set set, AbstractC23547H abstractC23547H, int i10) {
        EnumC23588l0 howThisTypeIsUsed = c6208a.f20917b;
        if ((i10 & 2) != 0) {
            enumC6209b = c6208a.f20918c;
        }
        EnumC6209b flexibility = enumC6209b;
        if ((i10 & 4) != 0) {
            z10 = c6208a.f20919d;
        }
        boolean z11 = z10;
        boolean z12 = c6208a.f20920e;
        if ((i10 & 16) != 0) {
            set = c6208a.f20921f;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            abstractC23547H = c6208a.f20922g;
        }
        c6208a.getClass();
        C19981l.m26525g(howThisTypeIsUsed, "howThisTypeIsUsed");
        C19981l.m26525g(flexibility, "flexibility");
        return new C6208a(howThisTypeIsUsed, flexibility, z11, z12, set2, abstractC23547H);
    }

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC1143g0> m8481b() {
        return this.f20921f;
    }

    /* JADX INFO: renamed from: c */
    public final C6208a m8482c(EnumC6209b flexibility) {
        C19981l.m26525g(flexibility, "flexibility");
        return m8480a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6208a)) {
            return false;
        }
        C6208a c6208a = (C6208a) obj;
        return C19981l.m26521c(c6208a.f20922g, this.f20922g) && c6208a.f20917b == this.f20917b && c6208a.f20918c == this.f20918c && c6208a.f20919d == this.f20919d && c6208a.f20920e == this.f20920e;
    }

    public final int hashCode() {
        AbstractC23547H abstractC23547H = this.f20922g;
        int iHashCode = abstractC23547H != null ? abstractC23547H.hashCode() : 0;
        int iHashCode2 = this.f20917b.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f20918c.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i10 = (iHashCode3 * 31) + (this.f20919d ? 1 : 0) + iHashCode3;
        return (i10 * 31) + (this.f20920e ? 1 : 0) + i10;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f20917b + ", flexibility=" + this.f20918c + ", isRaw=" + this.f20919d + ", isForAnnotationParameter=" + this.f20920e + ", visitedTypeParameters=" + this.f20921f + ", defaultType=" + this.f20922g + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6208a(EnumC23588l0 howThisTypeIsUsed, EnumC6209b flexibility, boolean z10, boolean z11, Set<? extends InterfaceC1143g0> set, AbstractC23547H abstractC23547H) {
        C19981l.m26525g(howThisTypeIsUsed, "howThisTypeIsUsed");
        C19981l.m26525g(flexibility, "flexibility");
        C19981l.m26525g(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f20916a = set;
        this.f20917b = howThisTypeIsUsed;
        this.f20918c = flexibility;
        this.f20919d = z10;
        this.f20920e = z11;
        this.f20921f = set;
        this.f20922g = abstractC23547H;
    }
}
