package p089E1;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p131G1.C1483c;
import p170I.C2084W;

/* JADX INFO: renamed from: E1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0982q {

    /* JADX INFO: renamed from: g */
    public static final C0982q f3152g = new C0982q(false, 0, true, 1, 1, C1483c.f4557c);

    /* JADX INFO: renamed from: a */
    public final boolean f3153a;

    /* JADX INFO: renamed from: b */
    public final int f3154b;

    /* JADX INFO: renamed from: c */
    public final boolean f3155c;

    /* JADX INFO: renamed from: d */
    public final int f3156d;

    /* JADX INFO: renamed from: e */
    public final int f3157e;

    /* JADX INFO: renamed from: f */
    public final C1483c f3158f;

    public C0982q(boolean z10, int i10, boolean z11, int i11, int i12, C1483c c1483c) {
        this.f3153a = z10;
        this.f3154b = i10;
        this.f3155c = z11;
        this.f3156d = i11;
        this.f3157e = i12;
        this.f3158f = c1483c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0982q)) {
            return false;
        }
        C0982q c0982q = (C0982q) obj;
        if (this.f3153a != c0982q.f3153a) {
            return false;
        }
        if (this.f3154b != c0982q.f3154b || this.f3155c != c0982q.f3155c) {
            return false;
        }
        if (this.f3156d == c0982q.f3156d) {
            if (this.f3157e == c0982q.f3157e) {
                c0982q.getClass();
                return C19981l.m26521c(this.f3158f, c0982q.f3158f);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3158f.f4558a.hashCode() + C2084W.m3470a(this.f3157e, C2084W.m3470a(this.f3156d, C1364j.m2296b(C2084W.m3470a(this.f3154b, Boolean.hashCode(this.f3153a) * 31, 31), 31, this.f3155c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f3153a + ", capitalization=" + ((Object) C0985t.m1706a(this.f3154b)) + ", autoCorrect=" + this.f3155c + ", keyboardType=" + ((Object) C0986u.m1707a(this.f3156d)) + ", imeAction=" + ((Object) C0981p.m1698a(this.f3157e)) + ", platformImeOptions=null, hintLocales=" + this.f3158f + ')';
    }
}
