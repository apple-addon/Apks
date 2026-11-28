package p501yg;

import A3.f;
import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends F.e.d.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85594d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.a.c.AbstractC0904a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f85595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f85596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f85598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85599e;

        public final t a() {
            String str;
            if (this.f85599e == 7 && (str = this.f85595a) != null) {
                return new t(str, this.f85596b, this.f85597c, this.f85598d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f85595a == null) {
                sb2.append(" processName");
            }
            if ((this.f85599e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f85599e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f85599e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public t(String str, int i10, int i11, boolean z10) {
        this.f85591a = str;
        this.f85592b = i10;
        this.f85593c = i11;
        this.f85594d = z10;
    }

    @Override // yg.F.e.d.a.c
    public final int a() {
        return this.f85593c;
    }

    @Override // yg.F.e.d.a.c
    public final int b() {
        return this.f85592b;
    }

    @Override // yg.F.e.d.a.c
    public final String c() {
        return this.f85591a;
    }

    @Override // yg.F.e.d.a.c
    public final boolean d() {
        return this.f85594d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.c)) {
            return false;
        }
        F.e.d.a.c cVar = (F.e.d.a.c) obj;
        return this.f85591a.equals(cVar.c()) && this.f85592b == cVar.b() && this.f85593c == cVar.a() && this.f85594d == cVar.d();
    }

    public final int hashCode() {
        return (this.f85594d ? 1231 : 1237) ^ ((((((this.f85591a.hashCode() ^ 1000003) * 1000003) ^ this.f85592b) * 1000003) ^ this.f85593c) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f85591a);
        sb2.append(", pid=");
        sb2.append(this.f85592b);
        sb2.append(", importance=");
        sb2.append(this.f85593c);
        sb2.append(", defaultProcess=");
        return C1340h.b(sb2, this.f85594d, "}");
    }
}
