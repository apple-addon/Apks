package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f59265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f59266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59267c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f59268a = new a();
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f59267c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f59265a[i11];
            if (obj instanceof p088dk.e) {
                p088dk.e eVar = (p088dk.e) obj;
                if (!kotlin.jvm.internal.l.c(eVar.getKind(), dk.j.b.f56977a)) {
                    int i12 = this.f59266b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(eVar.e(i12));
                    }
                } else if (this.f59266b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f59266b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f59268a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    public final String toString() {
        return a();
    }
}
