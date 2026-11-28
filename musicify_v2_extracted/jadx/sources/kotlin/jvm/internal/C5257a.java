package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5257a implements InterfaceC5265i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f62973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f62974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62977e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f62978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f62979g;

    public C5257a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f62973a = obj;
        this.f62974b = cls;
        this.f62975c = str;
        this.f62976d = str2;
        this.f62978f = i10;
        this.f62979g = i11 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5257a)) {
            return false;
        }
        C5257a c5257a = (C5257a) obj;
        return this.f62977e == c5257a.f62977e && this.f62978f == c5257a.f62978f && this.f62979g == c5257a.f62979g && l.c(this.f62973a, c5257a.f62973a) && this.f62974b.equals(c5257a.f62974b) && this.f62975c.equals(c5257a.f62975c) && this.f62976d.equals(c5257a.f62976d);
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public final int getArity() {
        return this.f62978f;
    }

    public final int hashCode() {
        Object obj = this.f62973a;
        return ((((J3.C.a(J3.C.a((this.f62974b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f62975c), 31, this.f62976d) + (this.f62977e ? 1231 : 1237)) * 31) + this.f62978f) * 31) + this.f62979g;
    }

    public final String toString() {
        return G.f62970a.i(this);
    }
}
