package p501yg;

import A3.f;
import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends F.e.d.AbstractC0906e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f85614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85617d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.AbstractC0906e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public x f85618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f85620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85622e;

        public final w a() {
            x xVar;
            String str;
            String str2;
            if (this.f85622e == 1 && (xVar = this.f85618a) != null && (str = this.f85619b) != null && (str2 = this.f85620c) != null) {
                return new w(xVar, str, str2, this.f85621d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f85618a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f85619b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f85620c == null) {
                sb2.append(" parameterValue");
            }
            if ((this.f85622e & 1) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public w(x xVar, String str, String str2, long j10) {
        this.f85614a = xVar;
        this.f85615b = str;
        this.f85616c = str2;
        this.f85617d = j10;
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final String a() {
        return this.f85615b;
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final String b() {
        return this.f85616c;
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final F.e.d.AbstractC0906e.b c() {
        return this.f85614a;
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final long d() {
        return this.f85617d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.AbstractC0906e)) {
            return false;
        }
        F.e.d.AbstractC0906e abstractC0906e = (F.e.d.AbstractC0906e) obj;
        return this.f85614a.equals(abstractC0906e.c()) && this.f85615b.equals(abstractC0906e.a()) && this.f85616c.equals(abstractC0906e.b()) && this.f85617d == abstractC0906e.d();
    }

    public final int hashCode() {
        int iHashCode = (((((this.f85614a.hashCode() ^ 1000003) * 1000003) ^ this.f85615b.hashCode()) * 1000003) ^ this.f85616c.hashCode()) * 1000003;
        long j10 = this.f85617d;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f85614a);
        sb2.append(", parameterKey=");
        sb2.append(this.f85615b);
        sb2.append(", parameterValue=");
        sb2.append(this.f85616c);
        sb2.append(", templateVersion=");
        return k.b(this.f85617d, "}", sb2);
    }
}
