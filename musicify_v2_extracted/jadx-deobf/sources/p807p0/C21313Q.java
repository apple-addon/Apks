package p807p0;

import p118F9.C1362h;
import p179I8.C2316a;
import p419U0.C6543c;
import p558b0.EnumC9597F0;

/* JADX INFO: renamed from: p0.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21313Q {

    /* JADX INFO: renamed from: a */
    public final EnumC9597F0 f69230a;

    /* JADX INFO: renamed from: b */
    public final long f69231b;

    /* JADX INFO: renamed from: c */
    public final EnumC21312P f69232c;

    /* JADX INFO: renamed from: d */
    public final boolean f69233d;

    public C21313Q(EnumC9597F0 enumC9597F0, long j10, EnumC21312P enumC21312P, boolean z10) {
        this.f69230a = enumC9597F0;
        this.f69231b = j10;
        this.f69232c = enumC21312P;
        this.f69233d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21313Q)) {
            return false;
        }
        C21313Q c21313q = (C21313Q) obj;
        return this.f69230a == c21313q.f69230a && C6543c.m8812b(this.f69231b, c21313q.f69231b) && this.f69232c == c21313q.f69232c && this.f69233d == c21313q.f69233d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69233d) + ((this.f69232c.hashCode() + C1362h.m2292b(this.f69230a.hashCode() * 31, 31, this.f69231b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f69230a);
        sb2.append(", position=");
        sb2.append((Object) C6543c.m8818h(this.f69231b));
        sb2.append(", anchor=");
        sb2.append(this.f69232c);
        sb2.append(", visible=");
        return C2316a.m3648a(sb2, this.f69233d, ')');
    }
}
