package qk;

import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6719i f74497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C6719i f74498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C6719i f74499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C6719i f74500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C6719i f74501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C6719i f74502i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6719i f74503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6719i f74504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74505c;

    static {
        C6719i c6719i = C6719i.f82416d;
        f74497d = C6719i.a.c(":");
        f74498e = C6719i.a.c(":status");
        f74499f = C6719i.a.c(":method");
        f74500g = C6719i.a.c(":path");
        f74501h = C6719i.a.c(":scheme");
        f74502i = C6719i.a.c(":authority");
    }

    public c(C6719i name, C6719i value) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        this.f74503a = name;
        this.f74504b = value;
        this.f74505c = value.n() + name.n() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.l.c(this.f74503a, cVar.f74503a) && kotlin.jvm.internal.l.c(this.f74504b, cVar.f74504b);
    }

    public final int hashCode() {
        return this.f74504b.hashCode() + (this.f74503a.hashCode() * 31);
    }

    public final String toString() {
        return this.f74503a.A() + ": " + this.f74504b.A();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String name, String value) {
        this(C6719i.a.c(name), C6719i.a.c(value));
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        C6719i c6719i = C6719i.f82416d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(C6719i name, String value) {
        this(name, C6719i.a.c(value));
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        C6719i c6719i = C6719i.f82416d;
    }
}
