package p233L;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: L.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3405a {

    /* JADX INFO: renamed from: b */
    public static final C3405a f11433b = new C3405a("text/*");

    /* JADX INFO: renamed from: c */
    public static final C3405a f11434c = new C3405a("*/*");

    /* JADX INFO: renamed from: a */
    public final String f11435a;

    public C3405a(String str) {
        this.f11435a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3405a)) {
            return false;
        }
        return C19981l.m26521c(this.f11435a, ((C3405a) obj).f11435a);
    }

    public final int hashCode() {
        return this.f11435a.hashCode();
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("MediaType(representation='"), this.f11435a, "')");
    }
}
