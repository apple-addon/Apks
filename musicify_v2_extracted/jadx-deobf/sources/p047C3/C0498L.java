package p047C3;

import p112F3.C1255m;

/* JADX INFO: renamed from: C3.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0498L {

    /* JADX INFO: renamed from: c */
    public static final C0498L f1634c = new C0498L(-1, -1);

    /* JADX INFO: renamed from: a */
    public final int f1635a;

    /* JADX INFO: renamed from: b */
    public final int f1636b;

    static {
        new C0498L(0, 0);
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C0498L(int i10, int i11) {
        C1255m.m2200n((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f1635a = i10;
        this.f1636b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0498L) {
            C0498L c0498l = (C0498L) obj;
            if (this.f1635a == c0498l.f1635a && this.f1636b == c0498l.f1636b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f1635a;
        int i11 = i10 << 16;
        return this.f1636b ^ ((i10 >>> 16) | i11);
    }

    public final String toString() {
        return this.f1635a + "x" + this.f1636b;
    }
}
