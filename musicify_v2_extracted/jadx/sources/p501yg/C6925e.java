package p501yg;

import J3.B;

/* JADX INFO: renamed from: yg.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6925e extends F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85479b;

    public C6925e(String str, String str2) {
        this.f85478a = str;
        this.f85479b = str2;
    }

    @Override // yg.F.c
    public final String a() {
        return this.f85478a;
    }

    @Override // yg.F.c
    public final String b() {
        return this.f85479b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.c)) {
            return false;
        }
        F.c cVar = (F.c) obj;
        return this.f85478a.equals(cVar.a()) && this.f85479b.equals(cVar.b());
    }

    public final int hashCode() {
        return this.f85479b.hashCode() ^ ((this.f85478a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f85478a);
        sb2.append(", value=");
        return B.a(sb2, this.f85479b, "}");
    }
}
