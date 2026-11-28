package p978yg;

import p003A3.C0051f;
import p195J3.C2501h;

/* JADX INFO: renamed from: yg.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25430z extends AbstractC25403F.e.AbstractC26303e {

    /* JADX INFO: renamed from: a */
    public final int f87527a;

    /* JADX INFO: renamed from: b */
    public final String f87528b;

    /* JADX INFO: renamed from: c */
    public final String f87529c;

    /* JADX INFO: renamed from: d */
    public final boolean f87530d;

    /* JADX INFO: renamed from: yg.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.AbstractC26303e.a {

        /* JADX INFO: renamed from: a */
        public int f87531a;

        /* JADX INFO: renamed from: b */
        public String f87532b;

        /* JADX INFO: renamed from: c */
        public String f87533c;

        /* JADX INFO: renamed from: d */
        public boolean f87534d;

        /* JADX INFO: renamed from: e */
        public byte f87535e;

        /* JADX INFO: renamed from: a */
        public final C25430z m31569a() {
            String str;
            String str2;
            if (this.f87535e == 3 && (str = this.f87532b) != null && (str2 = this.f87533c) != null) {
                return new C25430z(str, str2, this.f87531a, this.f87534d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f87535e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f87532b == null) {
                sb2.append(" version");
            }
            if (this.f87533c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f87535e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25430z(String str, String str2, int i10, boolean z10) {
        this.f87527a = i10;
        this.f87528b = str;
        this.f87529c = str2;
        this.f87530d = z10;
    }

    @Override // p978yg.AbstractC25403F.e.AbstractC26303e
    /* JADX INFO: renamed from: a */
    public final String mo31555a() {
        return this.f87529c;
    }

    @Override // p978yg.AbstractC25403F.e.AbstractC26303e
    /* JADX INFO: renamed from: b */
    public final int mo31556b() {
        return this.f87527a;
    }

    @Override // p978yg.AbstractC25403F.e.AbstractC26303e
    /* JADX INFO: renamed from: c */
    public final String mo31557c() {
        return this.f87528b;
    }

    @Override // p978yg.AbstractC25403F.e.AbstractC26303e
    /* JADX INFO: renamed from: d */
    public final boolean mo31558d() {
        return this.f87530d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.AbstractC26303e)) {
            return false;
        }
        AbstractC25403F.e.AbstractC26303e abstractC26303e = (AbstractC25403F.e.AbstractC26303e) obj;
        return this.f87527a == abstractC26303e.mo31556b() && this.f87528b.equals(abstractC26303e.mo31557c()) && this.f87529c.equals(abstractC26303e.mo31555a()) && this.f87530d == abstractC26303e.mo31558d();
    }

    public final int hashCode() {
        return (this.f87530d ? 1231 : 1237) ^ ((((((this.f87527a ^ 1000003) * 1000003) ^ this.f87528b.hashCode()) * 1000003) ^ this.f87529c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f87527a);
        sb2.append(", version=");
        sb2.append(this.f87528b);
        sb2.append(", buildVersion=");
        sb2.append(this.f87529c);
        sb2.append(", jailbroken=");
        return C2501h.m3991b(sb2, this.f87530d, "}");
    }
}
