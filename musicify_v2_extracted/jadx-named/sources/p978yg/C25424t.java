package p978yg;

import p003A3.C0051f;
import p195J3.C2501h;

/* JADX INFO: renamed from: yg.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25424t extends AbstractC25403F.e.d.a.c {

    /* JADX INFO: renamed from: a */
    public final String f87492a;

    /* JADX INFO: renamed from: b */
    public final int f87493b;

    /* JADX INFO: renamed from: c */
    public final int f87494c;

    /* JADX INFO: renamed from: d */
    public final boolean f87495d;

    /* JADX INFO: renamed from: yg.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.a.c.AbstractC26300a {

        /* JADX INFO: renamed from: a */
        public String f87496a;

        /* JADX INFO: renamed from: b */
        public int f87497b;

        /* JADX INFO: renamed from: c */
        public int f87498c;

        /* JADX INFO: renamed from: d */
        public boolean f87499d;

        /* JADX INFO: renamed from: e */
        public byte f87500e;

        /* JADX INFO: renamed from: a */
        public final C25424t m31566a() {
            String str;
            if (this.f87500e == 7 && (str = this.f87496a) != null) {
                return new C25424t(str, this.f87497b, this.f87498c, this.f87499d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f87496a == null) {
                sb2.append(" processName");
            }
            if ((this.f87500e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f87500e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f87500e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25424t(String str, int i10, int i11, boolean z10) {
        this.f87492a = str;
        this.f87493b = i10;
        this.f87494c = i11;
        this.f87495d = z10;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.c
    /* JADX INFO: renamed from: a */
    public final int mo31537a() {
        return this.f87494c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.c
    /* JADX INFO: renamed from: b */
    public final int mo31538b() {
        return this.f87493b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.c
    /* JADX INFO: renamed from: c */
    public final String mo31539c() {
        return this.f87492a;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.c
    /* JADX INFO: renamed from: d */
    public final boolean mo31540d() {
        return this.f87495d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.c)) {
            return false;
        }
        AbstractC25403F.e.d.a.c cVar = (AbstractC25403F.e.d.a.c) obj;
        return this.f87492a.equals(cVar.mo31539c()) && this.f87493b == cVar.mo31538b() && this.f87494c == cVar.mo31537a() && this.f87495d == cVar.mo31540d();
    }

    public final int hashCode() {
        return (this.f87495d ? 1231 : 1237) ^ ((((((this.f87492a.hashCode() ^ 1000003) * 1000003) ^ this.f87493b) * 1000003) ^ this.f87494c) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f87492a);
        sb2.append(", pid=");
        sb2.append(this.f87493b);
        sb2.append(", importance=");
        sb2.append(this.f87494c);
        sb2.append(", defaultProcess=");
        return C2501h.m3991b(sb2, this.f87495d, "}");
    }
}
