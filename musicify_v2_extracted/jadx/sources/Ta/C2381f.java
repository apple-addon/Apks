package Ta;

import I.C1231c;
import I.C1255o;
import I.InterfaceC1249l;

/* JADX INFO: renamed from: Ta.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2381f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2377b f21289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2377b f21290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2377b f21291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1231c<Float, C1255o> f21292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC1249l<Float> f21293f;

    public C2381f(String name, AbstractC2377b scale, AbstractC2377b translation, AbstractC2377b opacity, C1231c<Float, C1255o> c1231c, InterfaceC1249l<Float> interfaceC1249l) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(scale, "scale");
        kotlin.jvm.internal.l.g(translation, "translation");
        kotlin.jvm.internal.l.g(opacity, "opacity");
        this.f21288a = name;
        this.f21289b = scale;
        this.f21290c = translation;
        this.f21291d = opacity;
        this.f21292e = c1231c;
        this.f21293f = interfaceC1249l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2381f)) {
            return false;
        }
        C2381f c2381f = (C2381f) obj;
        return kotlin.jvm.internal.l.c(this.f21288a, c2381f.f21288a) && kotlin.jvm.internal.l.c(this.f21289b, c2381f.f21289b) && kotlin.jvm.internal.l.c(this.f21290c, c2381f.f21290c) && kotlin.jvm.internal.l.c(this.f21291d, c2381f.f21291d) && kotlin.jvm.internal.l.c(this.f21292e, c2381f.f21292e) && kotlin.jvm.internal.l.c(this.f21293f, c2381f.f21293f);
    }

    public final int hashCode() {
        int iHashCode = (this.f21291d.hashCode() + ((this.f21290c.hashCode() + ((this.f21289b.hashCode() + (this.f21288a.hashCode() * 31)) * 31)) * 31)) * 31;
        C1231c<Float, C1255o> c1231c = this.f21292e;
        int iHashCode2 = (iHashCode + (c1231c == null ? 0 : c1231c.hashCode())) * 31;
        InterfaceC1249l<Float> interfaceC1249l = this.f21293f;
        return iHashCode2 + (interfaceC1249l != null ? interfaceC1249l.hashCode() : 0);
    }

    public final String toString() {
        return "BubbleProperties(name=" + this.f21288a + ", scale=" + this.f21289b + ", translation=" + this.f21290c + ", opacity=" + this.f21291d + ", timeline=" + this.f21292e + ", timelineSpec=" + this.f21293f + ")";
    }

    public /* synthetic */ C2381f(String str, AbstractC2377b abstractC2377b, AbstractC2377b abstractC2377b2, AbstractC2377b.d dVar, C1231c c1231c, I.Z z10, int i10) {
        this(str, (i10 & 2) != 0 ? new AbstractC2377b.C0220b(1.0f) : abstractC2377b, (i10 & 4) != 0 ? new AbstractC2377b.C0220b(0.0f) : abstractC2377b2, (i10 & 8) != 0 ? new AbstractC2377b.C0220b(0.0f) : dVar, (i10 & 16) != 0 ? null : c1231c, (i10 & 32) != 0 ? null : z10);
    }
}
