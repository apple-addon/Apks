package p067D1;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;

/* JADX INFO: renamed from: D1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0769x {

    /* JADX INFO: renamed from: a */
    public final AbstractC0751f f2528a;

    /* JADX INFO: renamed from: b */
    public final C0761p f2529b;

    /* JADX INFO: renamed from: c */
    public final int f2530c;

    /* JADX INFO: renamed from: d */
    public final int f2531d;

    /* JADX INFO: renamed from: e */
    public final Object f2532e;

    public C0769x(AbstractC0751f abstractC0751f, C0761p c0761p, int i10, int i11, Object obj) {
        this.f2528a = abstractC0751f;
        this.f2529b = c0761p;
        this.f2530c = i10;
        this.f2531d = i11;
        this.f2532e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0769x)) {
            return false;
        }
        C0769x c0769x = (C0769x) obj;
        return C19981l.m26521c(this.f2528a, c0769x.f2528a) && C19981l.m26521c(this.f2529b, c0769x.f2529b) && this.f2530c == c0769x.f2530c && this.f2531d == c0769x.f2531d && C19981l.m26521c(this.f2532e, c0769x.f2532e);
    }

    public final int hashCode() {
        AbstractC0751f abstractC0751f = this.f2528a;
        int iM3470a = C2084W.m3470a(this.f2531d, C2084W.m3470a(this.f2530c, (((abstractC0751f == null ? 0 : abstractC0751f.hashCode()) * 31) + this.f2529b.f2520a) * 31, 31), 31);
        Object obj = this.f2532e;
        return iM3470a + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f2528a);
        sb2.append(", fontWeight=");
        sb2.append(this.f2529b);
        sb2.append(", fontStyle=");
        String str2 = "Invalid";
        int i10 = this.f2530c;
        if (i10 == 0) {
            str = "Normal";
        } else {
            str = i10 == 1 ? "Italic" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", fontSynthesis=");
        int i11 = this.f2531d;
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
        sb2.append(this.f2532e);
        sb2.append(')');
        return sb2.toString();
    }
}
