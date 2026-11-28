package p448Va;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p408Ta.C6407f;
import p408Ta.C6418k0;
import p408Ta.C6425o;

/* JADX INFO: renamed from: Va.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7059a {

    /* JADX INFO: renamed from: a */
    public final C6425o f23853a;

    /* JADX INFO: renamed from: b */
    public final C6418k0 f23854b;

    /* JADX INFO: renamed from: c */
    public final List<C6407f> f23855c;

    public C7059a(C6425o c6425o, C6418k0 c6418k0, List<C6407f> list) {
        this.f23853a = c6425o;
        this.f23854b = c6418k0;
        this.f23855c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7059a)) {
            return false;
        }
        C7059a c7059a = (C7059a) obj;
        return C19981l.m26521c(this.f23853a, c7059a.f23853a) && C19981l.m26521c(this.f23854b, c7059a.f23854b) && C19981l.m26521c(this.f23855c, c7059a.f23855c);
    }

    public final int hashCode() {
        return this.f23855c.hashCode() + ((this.f23854b.f21592a.hashCode() + (this.f23853a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InputBubbleProperties(haloProperties=" + this.f23853a + ", postProcessProperties=" + this.f23854b + ", colorBlobs=" + this.f23855c + ")";
    }
}
