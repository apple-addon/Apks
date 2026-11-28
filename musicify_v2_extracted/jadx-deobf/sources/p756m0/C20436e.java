package p756m0;

import p118F9.C1361g;
import p118F9.C1362h;
import p179I8.C2316a;
import p214K1.EnumC3075g;
import p419U0.C6543c;

/* JADX INFO: renamed from: m0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20436e {

    /* JADX INFO: renamed from: f */
    public static final C20436e f66342f = new C20436e(false, 9205357640488583168L, 0.0f, EnumC3075g.Ltr, false);

    /* JADX INFO: renamed from: a */
    public final boolean f66343a;

    /* JADX INFO: renamed from: b */
    public final long f66344b;

    /* JADX INFO: renamed from: c */
    public final float f66345c;

    /* JADX INFO: renamed from: d */
    public final EnumC3075g f66346d;

    /* JADX INFO: renamed from: e */
    public final boolean f66347e;

    public C20436e(boolean z10, long j10, float f10, EnumC3075g enumC3075g, boolean z11) {
        this.f66343a = z10;
        this.f66344b = j10;
        this.f66345c = f10;
        this.f66346d = enumC3075g;
        this.f66347e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20436e)) {
            return false;
        }
        C20436e c20436e = (C20436e) obj;
        return this.f66343a == c20436e.f66343a && C6543c.m8812b(this.f66344b, c20436e.f66344b) && Float.compare(this.f66345c, c20436e.f66345c) == 0 && this.f66346d == c20436e.f66346d && this.f66347e == c20436e.f66347e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66347e) + ((this.f66346d.hashCode() + C1361g.m2290b(this.f66345c, C1362h.m2292b(Boolean.hashCode(this.f66343a) * 31, 31, this.f66344b), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextFieldHandleState(visible=");
        sb2.append(this.f66343a);
        sb2.append(", position=");
        sb2.append((Object) C6543c.m8818h(this.f66344b));
        sb2.append(", lineHeight=");
        sb2.append(this.f66345c);
        sb2.append(", direction=");
        sb2.append(this.f66346d);
        sb2.append(", handlesCrossed=");
        return C2316a.m3648a(sb2, this.f66347e, ')');
    }
}
