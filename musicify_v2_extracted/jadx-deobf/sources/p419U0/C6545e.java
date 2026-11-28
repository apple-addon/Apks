package p419U0;

import p106Ei.C1118N;
import p118F9.C1361g;
import p118F9.C1362h;
import p134G4.C1516L;
import p150H.C1787a;

/* JADX INFO: renamed from: U0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6545e {

    /* JADX INFO: renamed from: a */
    public final float f22025a;

    /* JADX INFO: renamed from: b */
    public final float f22026b;

    /* JADX INFO: renamed from: c */
    public final float f22027c;

    /* JADX INFO: renamed from: d */
    public final float f22028d;

    /* JADX INFO: renamed from: e */
    public final long f22029e;

    /* JADX INFO: renamed from: f */
    public final long f22030f;

    /* JADX INFO: renamed from: g */
    public final long f22031g;

    /* JADX INFO: renamed from: h */
    public final long f22032h;

    static {
        C1118N.m1829b(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public C6545e(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f22025a = f10;
        this.f22026b = f11;
        this.f22027c = f12;
        this.f22028d = f13;
        this.f22029e = j10;
        this.f22030f = j11;
        this.f22031g = j12;
        this.f22032h = j13;
    }

    /* JADX INFO: renamed from: a */
    public final float m8830a() {
        return this.f22028d - this.f22026b;
    }

    /* JADX INFO: renamed from: b */
    public final float m8831b() {
        return this.f22027c - this.f22025a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6545e)) {
            return false;
        }
        C6545e c6545e = (C6545e) obj;
        return Float.compare(this.f22025a, c6545e.f22025a) == 0 && Float.compare(this.f22026b, c6545e.f22026b) == 0 && Float.compare(this.f22027c, c6545e.f22027c) == 0 && Float.compare(this.f22028d, c6545e.f22028d) == 0 && C6541a.m8806a(this.f22029e, c6545e.f22029e) && C6541a.m8806a(this.f22030f, c6545e.f22030f) && C6541a.m8806a(this.f22031g, c6545e.f22031g) && C6541a.m8806a(this.f22032h, c6545e.f22032h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f22032h) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1361g.m2290b(this.f22028d, C1361g.m2290b(this.f22027c, C1361g.m2290b(this.f22026b, Float.hashCode(this.f22025a) * 31, 31), 31), 31), 31, this.f22029e), 31, this.f22030f), 31, this.f22031g);
    }

    public final String toString() {
        String str = C1516L.m2617f(this.f22025a) + ", " + C1516L.m2617f(this.f22026b) + ", " + C1516L.m2617f(this.f22027c) + ", " + C1516L.m2617f(this.f22028d);
        long j10 = this.f22029e;
        long j11 = this.f22030f;
        boolean zM8806a = C6541a.m8806a(j10, j11);
        long j12 = this.f22031g;
        long j13 = this.f22032h;
        if (!zM8806a || !C6541a.m8806a(j11, j12) || !C6541a.m8806a(j12, j13)) {
            StringBuilder sbM3022h = C1787a.m3022h("RoundRect(rect=", str, ", topLeft=");
            sbM3022h.append((Object) C6541a.m8807b(j10));
            sbM3022h.append(", topRight=");
            sbM3022h.append((Object) C6541a.m8807b(j11));
            sbM3022h.append(", bottomRight=");
            sbM3022h.append((Object) C6541a.m8807b(j12));
            sbM3022h.append(", bottomLeft=");
            sbM3022h.append((Object) C6541a.m8807b(j13));
            sbM3022h.append(')');
            return sbM3022h.toString();
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            StringBuilder sbM3022h2 = C1787a.m3022h("RoundRect(rect=", str, ", radius=");
            sbM3022h2.append(C1516L.m2617f(Float.intBitsToFloat(i10)));
            sbM3022h2.append(')');
            return sbM3022h2.toString();
        }
        StringBuilder sbM3022h3 = C1787a.m3022h("RoundRect(rect=", str, ", x=");
        sbM3022h3.append(C1516L.m2617f(Float.intBitsToFloat(i10)));
        sbM3022h3.append(", y=");
        sbM3022h3.append(C1516L.m2617f(Float.intBitsToFloat(i11)));
        sbM3022h3.append(')');
        return sbM3022h3.toString();
    }
}
