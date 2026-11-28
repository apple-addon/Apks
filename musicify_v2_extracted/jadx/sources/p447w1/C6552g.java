package p447w1;

import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: renamed from: w1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6552g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<Boolean> f80138b;

    public C6552g(String str, a<Boolean> aVar) {
        this.f80137a = str;
        this.f80138b = aVar;
    }

    public final String a() {
        return this.f80137a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6552g)) {
            return false;
        }
        C6552g c6552g = (C6552g) obj;
        return l.c(this.f80137a, c6552g.f80137a) && this.f80138b == c6552g.f80138b;
    }

    public final int hashCode() {
        return this.f80138b.hashCode() + (this.f80137a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f80137a + ", action=" + this.f80138b + ')';
    }
}
