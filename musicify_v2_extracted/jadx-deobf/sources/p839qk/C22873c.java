package p839qk;

import kotlin.jvm.internal.C19981l;
import p939wk.C24745i;

/* JADX INFO: renamed from: qk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22873c {

    /* JADX INFO: renamed from: d */
    public static final C24745i f76213d;

    /* JADX INFO: renamed from: e */
    public static final C24745i f76214e;

    /* JADX INFO: renamed from: f */
    public static final C24745i f76215f;

    /* JADX INFO: renamed from: g */
    public static final C24745i f76216g;

    /* JADX INFO: renamed from: h */
    public static final C24745i f76217h;

    /* JADX INFO: renamed from: i */
    public static final C24745i f76218i;

    /* JADX INFO: renamed from: a */
    public final C24745i f76219a;

    /* JADX INFO: renamed from: b */
    public final C24745i f76220b;

    /* JADX INFO: renamed from: c */
    public final int f76221c;

    static {
        C24745i c24745i = C24745i.f84261d;
        f76213d = C24745i.a.m30820c(":");
        f76214e = C24745i.a.m30820c(":status");
        f76215f = C24745i.a.m30820c(":method");
        f76216g = C24745i.a.m30820c(":path");
        f76217h = C24745i.a.m30820c(":scheme");
        f76218i = C24745i.a.m30820c(":authority");
    }

    public C22873c(C24745i name, C24745i value) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        this.f76219a = name;
        this.f76220b = value;
        this.f76221c = value.mo30760n() + name.mo30760n() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22873c)) {
            return false;
        }
        C22873c c22873c = (C22873c) obj;
        return C19981l.m26521c(this.f76219a, c22873c.f76219a) && C19981l.m26521c(this.f76220b, c22873c.f76220b);
    }

    public final int hashCode() {
        return this.f76220b.hashCode() + (this.f76219a.hashCode() * 31);
    }

    public final String toString() {
        return this.f76219a.m30816A() + ": " + this.f76220b.m30816A();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22873c(String name, String value) {
        this(C24745i.a.m30820c(name), C24745i.a.m30820c(value));
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        C24745i c24745i = C24745i.f84261d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22873c(C24745i name, String value) {
        this(name, C24745i.a.m30820c(value));
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        C24745i c24745i = C24745i.f84261d;
    }
}
