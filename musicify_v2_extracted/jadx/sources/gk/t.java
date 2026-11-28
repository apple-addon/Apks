package gk;

import hk.Y;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.e f58936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58937c;

    public t(Serializable body, boolean z10, p088dk.e eVar) {
        kotlin.jvm.internal.l.g(body, "body");
        this.f58935a = z10;
        this.f58936b = eVar;
        this.f58937c = body.toString();
        if (eVar != null && !eVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // gk.B
    public final String d() {
        return this.f58937c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.f58935a == tVar.f58935a && kotlin.jvm.internal.l.c(this.f58937c, tVar.f58937c);
    }

    @Override // gk.B
    public final boolean f() {
        return this.f58935a;
    }

    public final int hashCode() {
        return this.f58937c.hashCode() + (Boolean.hashCode(this.f58935a) * 31);
    }

    @Override // gk.B
    public final String toString() {
        boolean z10 = this.f58935a;
        String str = this.f58937c;
        if (!z10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        Y.a(str, sb2);
        return sb2.toString();
    }
}
