package p501yg;

import A3.f;
import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends F.e.AbstractC0907e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85629d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.AbstractC0907e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f85632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f85633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85634e;

        public final z a() {
            String str;
            String str2;
            if (this.f85634e == 3 && (str = this.f85631b) != null && (str2 = this.f85632c) != null) {
                return new z(str, str2, this.f85630a, this.f85633d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f85634e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f85631b == null) {
                sb2.append(" version");
            }
            if (this.f85632c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f85634e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public z(String str, String str2, int i10, boolean z10) {
        this.f85626a = i10;
        this.f85627b = str;
        this.f85628c = str2;
        this.f85629d = z10;
    }

    @Override // yg.F.e.AbstractC0907e
    public final String a() {
        return this.f85628c;
    }

    @Override // yg.F.e.AbstractC0907e
    public final int b() {
        return this.f85626a;
    }

    @Override // yg.F.e.AbstractC0907e
    public final String c() {
        return this.f85627b;
    }

    @Override // yg.F.e.AbstractC0907e
    public final boolean d() {
        return this.f85629d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.AbstractC0907e)) {
            return false;
        }
        F.e.AbstractC0907e abstractC0907e = (F.e.AbstractC0907e) obj;
        return this.f85626a == abstractC0907e.b() && this.f85627b.equals(abstractC0907e.c()) && this.f85628c.equals(abstractC0907e.a()) && this.f85629d == abstractC0907e.d();
    }

    public final int hashCode() {
        return (this.f85629d ? 1231 : 1237) ^ ((((((this.f85626a ^ 1000003) * 1000003) ^ this.f85627b.hashCode()) * 1000003) ^ this.f85628c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f85626a);
        sb2.append(", version=");
        sb2.append(this.f85627b);
        sb2.append(", buildVersion=");
        sb2.append(this.f85628c);
        sb2.append(", jailbroken=");
        return C1340h.b(sb2, this.f85629d, "}");
    }
}
