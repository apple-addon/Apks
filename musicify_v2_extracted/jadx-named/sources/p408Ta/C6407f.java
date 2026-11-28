package p408Ta;

import kotlin.jvm.internal.C19981l;
import p170I.C2090Z;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2125l;

/* JADX INFO: renamed from: Ta.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6407f {

    /* JADX INFO: renamed from: a */
    public final String f21553a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6399b f21554b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6399b f21555c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6399b f21556d;

    /* JADX INFO: renamed from: e */
    public final C2098c<Float, C2134o> f21557e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2125l<Float> f21558f;

    public C6407f(String name, AbstractC6399b scale, AbstractC6399b translation, AbstractC6399b opacity, C2098c<Float, C2134o> c2098c, InterfaceC2125l<Float> interfaceC2125l) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(scale, "scale");
        C19981l.m26525g(translation, "translation");
        C19981l.m26525g(opacity, "opacity");
        this.f21553a = name;
        this.f21554b = scale;
        this.f21555c = translation;
        this.f21556d = opacity;
        this.f21557e = c2098c;
        this.f21558f = interfaceC2125l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6407f)) {
            return false;
        }
        C6407f c6407f = (C6407f) obj;
        return C19981l.m26521c(this.f21553a, c6407f.f21553a) && C19981l.m26521c(this.f21554b, c6407f.f21554b) && C19981l.m26521c(this.f21555c, c6407f.f21555c) && C19981l.m26521c(this.f21556d, c6407f.f21556d) && C19981l.m26521c(this.f21557e, c6407f.f21557e) && C19981l.m26521c(this.f21558f, c6407f.f21558f);
    }

    public final int hashCode() {
        int iHashCode = (this.f21556d.hashCode() + ((this.f21555c.hashCode() + ((this.f21554b.hashCode() + (this.f21553a.hashCode() * 31)) * 31)) * 31)) * 31;
        C2098c<Float, C2134o> c2098c = this.f21557e;
        int iHashCode2 = (iHashCode + (c2098c == null ? 0 : c2098c.hashCode())) * 31;
        InterfaceC2125l<Float> interfaceC2125l = this.f21558f;
        return iHashCode2 + (interfaceC2125l != null ? interfaceC2125l.hashCode() : 0);
    }

    public final String toString() {
        return "BubbleProperties(name=" + this.f21553a + ", scale=" + this.f21554b + ", translation=" + this.f21555c + ", opacity=" + this.f21556d + ", timeline=" + this.f21557e + ", timelineSpec=" + this.f21558f + ")";
    }

    public /* synthetic */ C6407f(String str, AbstractC6399b abstractC6399b, AbstractC6399b abstractC6399b2, AbstractC6399b.d dVar, C2098c c2098c, C2090Z c2090z, int i10) {
        this(str, (i10 & 2) != 0 ? new AbstractC6399b.b(1.0f) : abstractC6399b, (i10 & 4) != 0 ? new AbstractC6399b.b(0.0f) : abstractC6399b2, (i10 & 8) != 0 ? new AbstractC6399b.b(0.0f) : dVar, (i10 & 16) != 0 ? null : c2098c, (i10 & 32) != 0 ? null : c2090z);
    }
}
