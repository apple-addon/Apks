package kotlin.jvm.internal;

import java.io.Serializable;
import p195J3.C2448C;

/* JADX INFO: renamed from: kotlin.jvm.internal.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19970a implements InterfaceC19978i, Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f64591a;

    /* JADX INFO: renamed from: b */
    public final Class f64592b;

    /* JADX INFO: renamed from: c */
    public final String f64593c;

    /* JADX INFO: renamed from: d */
    public final String f64594d;

    /* JADX INFO: renamed from: e */
    public final boolean f64595e = false;

    /* JADX INFO: renamed from: f */
    public final int f64596f;

    /* JADX INFO: renamed from: g */
    public final int f64597g;

    public C19970a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f64591a = obj;
        this.f64592b = cls;
        this.f64593c = str;
        this.f64594d = str2;
        this.f64596f = i10;
        this.f64597g = i11 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19970a)) {
            return false;
        }
        C19970a c19970a = (C19970a) obj;
        return this.f64595e == c19970a.f64595e && this.f64596f == c19970a.f64596f && this.f64597g == c19970a.f64597g && C19981l.m26521c(this.f64591a, c19970a.f64591a) && this.f64592b.equals(c19970a.f64592b) && this.f64593c.equals(c19970a.f64593c) && this.f64594d.equals(c19970a.f64594d);
    }

    @Override // kotlin.jvm.internal.InterfaceC19978i
    public final int getArity() {
        return this.f64596f;
    }

    public final int hashCode() {
        Object obj = this.f64591a;
        return ((((C2448C.m3853a(C2448C.m3853a((this.f64592b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f64593c), 31, this.f64594d) + (this.f64595e ? 1231 : 1237)) * 31) + this.f64596f) * 31) + this.f64597g;
    }

    public final String toString() {
        return C19965G.f64588a.mo26501i(this);
    }
}
