package p035Bd;

import p798od.AbstractC21189g;

/* JADX INFO: renamed from: Bd.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0372u {

    /* JADX INFO: renamed from: a */
    public final int f1267a;

    /* JADX INFO: renamed from: b */
    public final Class<?> f1268b;

    /* JADX INFO: renamed from: c */
    public final AbstractC21189g f1269c;

    /* JADX INFO: renamed from: d */
    public final boolean f1270d;

    public C0372u() {
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != C0372u.class) {
            return false;
        }
        C0372u c0372u = (C0372u) obj;
        if (c0372u.f1270d != this.f1270d) {
            return false;
        }
        Class<?> cls = this.f1268b;
        if (cls != null) {
            return c0372u.f1268b == cls;
        }
        return this.f1269c.equals(c0372u.f1269c);
    }

    public final int hashCode() {
        return this.f1267a;
    }

    public final String toString() {
        boolean z10 = this.f1270d;
        Class<?> cls = this.f1268b;
        if (cls != null) {
            return "{class: " + cls.getName() + ", typed? " + z10 + "}";
        }
        return "{type: " + this.f1269c + ", typed? " + z10 + "}";
    }

    public C0372u(Class<?> cls, boolean z10) {
        this.f1268b = cls;
        this.f1269c = null;
        this.f1270d = z10;
        this.f1267a = z10 ? cls.getName().hashCode() + 1 : cls.getName().hashCode();
    }

    public C0372u(AbstractC21189g abstractC21189g) {
        this.f1269c = abstractC21189g;
        this.f1268b = null;
        this.f1270d = false;
        this.f1267a = abstractC21189g.f69048c - 1;
    }
}
