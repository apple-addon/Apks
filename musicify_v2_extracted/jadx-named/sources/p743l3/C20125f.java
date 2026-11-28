package p743l3;

import kotlin.jvm.internal.C19981l;
import p295O1.C4302p;
import p759m3.InterfaceC20569a;

/* JADX INFO: renamed from: l3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20125f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20569a f65041a;

    /* JADX INFO: renamed from: b */
    public final C4302p f65042b;

    /* JADX INFO: renamed from: c */
    public final C20121b f65043c;

    /* JADX INFO: renamed from: d */
    public final C20122c f65044d;

    public C20125f(InterfaceC20569a interfaceC20569a, C4302p c4302p, C20121b c20121b, C20122c c20122c, int i10) {
        c4302p = (i10 & 2) != 0 ? null : c4302p;
        c20121b = (i10 & 4) != 0 ? null : c20121b;
        c20122c = (i10 & 16) != 0 ? null : c20122c;
        this.f65041a = interfaceC20569a;
        this.f65042b = c4302p;
        this.f65043c = c20121b;
        this.f65044d = c20122c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20125f)) {
            return false;
        }
        C20125f c20125f = (C20125f) obj;
        if (!C19981l.m26521c(this.f65041a, c20125f.f65041a) || !C19981l.m26521c(this.f65042b, c20125f.f65042b) || !C19981l.m26521c(this.f65043c, c20125f.f65043c)) {
            return false;
        }
        c20125f.getClass();
        c20125f.getClass();
        if (!C19981l.m26521c(this.f65044d, c20125f.f65044d)) {
            return false;
        }
        c20125f.getClass();
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f65041a.hashCode() * 31;
        C4302p c4302p = this.f65042b;
        int iHashCode2 = (iHashCode + (c4302p != null ? Long.hashCode(c4302p.f14593a) : 0)) * 31;
        C20121b c20121b = this.f65043c;
        int iHashCode3 = (iHashCode2 + (c20121b != null ? Integer.hashCode(c20121b.f65032a) : 0)) * 29791;
        C20122c c20122c = this.f65044d;
        return (iHashCode3 + (c20122c != null ? Integer.hashCode(c20122c.f65033a) : 0)) * 31;
    }

    public final String toString() {
        return "TextStyle(color=" + this.f65041a + ", fontSize=" + this.f65042b + ", fontWeight=" + this.f65043c + ", fontStyle=null, textDecoration=null, textAlign=" + this.f65044d + ", fontFamily=null)";
    }
}
