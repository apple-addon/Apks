package p282N8;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: renamed from: N8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3934f implements Serializable {

    /* JADX INFO: renamed from: a */
    public final boolean f13428a;

    /* JADX INFO: renamed from: b */
    public final boolean f13429b;

    /* JADX INFO: renamed from: c */
    public final String f13430c;

    /* JADX INFO: renamed from: N8.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f13431a;

        /* JADX INFO: renamed from: b */
        public boolean f13432b = true;

        /* JADX INFO: renamed from: c */
        public String f13433c;

        /* JADX INFO: renamed from: a */
        public final C3934f m6042a() {
            return new C3934f(this.f13433c, this.f13431a, this.f13432b);
        }
    }

    public C3934f() {
        this(null, false, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3934f)) {
            return false;
        }
        C3934f c3934f = (C3934f) obj;
        return this.f13428a == c3934f.f13428a && this.f13429b == c3934f.f13429b && C19981l.m26521c(this.f13430c, c3934f.f13430c);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(Boolean.hashCode(this.f13428a) * 31, 31, this.f13429b);
        String str = this.f13430c;
        return iM2296b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MetricPlayEntityCmd(isDeepLink=");
        sb2.append(this.f13428a);
        sb2.append(", shouldLogPlayMetricEventInsidePlayerHelper=");
        sb2.append(this.f13429b);
        sb2.append(", recommendationId=");
        return C2446B.m3847a(sb2, this.f13430c, ")");
    }

    public C3934f(String str, boolean z10, boolean z11) {
        this.f13428a = z10;
        this.f13429b = z11;
        this.f13430c = str;
    }
}
