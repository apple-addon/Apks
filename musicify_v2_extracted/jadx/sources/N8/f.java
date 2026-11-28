package N8;

import J3.B;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13261c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13263b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f13264c;

        public final f a() {
            return new f(this.f13264c, this.f13262a, this.f13263b);
        }
    }

    public f() {
        this(null, false, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13259a == fVar.f13259a && this.f13260b == fVar.f13260b && kotlin.jvm.internal.l.c(this.f13261c, fVar.f13261c);
    }

    public final int hashCode() {
        int iB = F9.j.b(Boolean.hashCode(this.f13259a) * 31, 31, this.f13260b);
        String str = this.f13261c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MetricPlayEntityCmd(isDeepLink=");
        sb2.append(this.f13259a);
        sb2.append(", shouldLogPlayMetricEventInsidePlayerHelper=");
        sb2.append(this.f13260b);
        sb2.append(", recommendationId=");
        return B.a(sb2, this.f13261c, ")");
    }

    public f(String str, boolean z10, boolean z11) {
        this.f13259a = z10;
        this.f13260b = z11;
        this.f13261c = str;
    }
}
