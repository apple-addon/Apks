package D1;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f2530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2533e;

    public x(f fVar, p pVar, int i10, int i11, Object obj) {
        this.f2529a = fVar;
        this.f2530b = pVar;
        this.f2531c = i10;
        this.f2532d = i11;
        this.f2533e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.l.c(this.f2529a, xVar.f2529a) && kotlin.jvm.internal.l.c(this.f2530b, xVar.f2530b) && this.f2531c == xVar.f2531c && this.f2532d == xVar.f2532d && kotlin.jvm.internal.l.c(this.f2533e, xVar.f2533e);
    }

    public final int hashCode() {
        f fVar = this.f2529a;
        int iA = W.a(this.f2532d, W.a(this.f2531c, (((fVar == null ? 0 : fVar.hashCode()) * 31) + this.f2530b.f2521a) * 31, 31), 31);
        Object obj = this.f2533e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f2529a);
        sb2.append(", fontWeight=");
        sb2.append(this.f2530b);
        sb2.append(", fontStyle=");
        String str2 = "Invalid";
        int i10 = this.f2531c;
        if (i10 == 0) {
            str = "Normal";
        } else {
            str = i10 == 1 ? "Italic" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", fontSynthesis=");
        int i11 = this.f2532d;
        if (i11 == 0) {
            str2 = "None";
        } else if (i11 == 1) {
            str2 = "Weight";
        } else if (i11 == 2) {
            str2 = "Style";
        } else if (i11 == 65535) {
            str2 = "All";
        }
        sb2.append((Object) str2);
        sb2.append(", resourceLoaderCacheKey=");
        sb2.append(this.f2533e);
        sb2.append(')');
        return sb2.toString();
    }
}
