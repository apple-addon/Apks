package p268mh;

import A6.m;
import I.W;
import V0.AbstractC2555v;
import V0.C2551q;
import V0.C2558y;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f65619d = new z(C2558y.f23311i, 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f65620e = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2555v f65623c;

    public z(long j10, int i10, AbstractC2555v abstractC2555v) {
        this.f65621a = j10;
        this.f65622b = i10;
        this.f65623c = abstractC2555v;
    }

    public final boolean a() {
        return (this.f65621a == 16 && this.f65623c == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return C2558y.c(this.f65621a, zVar.f65621a) && this.f65622b == zVar.f65622b && l.c(this.f65623c, zVar.f65623c);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        int iA = W.a(this.f65622b, Long.hashCode(this.f65621a) * 31, 31);
        AbstractC2555v abstractC2555v = this.f65623c;
        return iA + (abstractC2555v == null ? 0 : abstractC2555v.hashCode());
    }

    public final String toString() {
        StringBuilder sbB = m.b("HazeTint(color=", C2558y.i(this.f65621a), ", blendMode=", C2551q.b(this.f65622b), ", brush=");
        sbB.append(this.f65623c);
        sbB.append(")");
        return sbB.toString();
    }

    public z(long j10) {
        this(j10, f65620e, null);
    }
}
