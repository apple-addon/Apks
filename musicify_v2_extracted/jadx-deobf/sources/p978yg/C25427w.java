package p978yg;

import p003A3.C0051f;
import p118F9.C1365k;

/* JADX INFO: renamed from: yg.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25427w extends AbstractC25403F.e.d.AbstractC26302e {

    /* JADX INFO: renamed from: a */
    public final C25428x f87515a;

    /* JADX INFO: renamed from: b */
    public final String f87516b;

    /* JADX INFO: renamed from: c */
    public final String f87517c;

    /* JADX INFO: renamed from: d */
    public final long f87518d;

    /* JADX INFO: renamed from: yg.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.AbstractC26302e.a {

        /* JADX INFO: renamed from: a */
        public C25428x f87519a;

        /* JADX INFO: renamed from: b */
        public String f87520b;

        /* JADX INFO: renamed from: c */
        public String f87521c;

        /* JADX INFO: renamed from: d */
        public long f87522d;

        /* JADX INFO: renamed from: e */
        public byte f87523e;

        /* JADX INFO: renamed from: a */
        public final C25427w m31568a() {
            C25428x c25428x;
            String str;
            String str2;
            if (this.f87523e == 1 && (c25428x = this.f87519a) != null && (str = this.f87520b) != null && (str2 = this.f87521c) != null) {
                return new C25427w(c25428x, str, str2, this.f87522d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f87519a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f87520b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f87521c == null) {
                sb2.append(" parameterValue");
            }
            if ((this.f87523e & 1) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25427w(C25428x c25428x, String str, String str2, long j10) {
        this.f87515a = c25428x;
        this.f87516b = str;
        this.f87517c = str2;
        this.f87518d = j10;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e
    /* JADX INFO: renamed from: a */
    public final String mo31548a() {
        return this.f87516b;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e
    /* JADX INFO: renamed from: b */
    public final String mo31549b() {
        return this.f87517c;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e
    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.AbstractC26302e.b mo31550c() {
        return this.f87515a;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e
    /* JADX INFO: renamed from: d */
    public final long mo31551d() {
        return this.f87518d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.AbstractC26302e)) {
            return false;
        }
        AbstractC25403F.e.d.AbstractC26302e abstractC26302e = (AbstractC25403F.e.d.AbstractC26302e) obj;
        return this.f87515a.equals(abstractC26302e.mo31550c()) && this.f87516b.equals(abstractC26302e.mo31548a()) && this.f87517c.equals(abstractC26302e.mo31549b()) && this.f87518d == abstractC26302e.mo31551d();
    }

    public final int hashCode() {
        int iHashCode = (((((this.f87515a.hashCode() ^ 1000003) * 1000003) ^ this.f87516b.hashCode()) * 1000003) ^ this.f87517c.hashCode()) * 1000003;
        long j10 = this.f87518d;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f87515a);
        sb2.append(", parameterKey=");
        sb2.append(this.f87516b);
        sb2.append(", parameterValue=");
        sb2.append(this.f87517c);
        sb2.append(", templateVersion=");
        return C1365k.m2298b(this.f87518d, "}", sb2);
    }
}
