package p660gk;

import dk.InterfaceC18177e;
import hk.C18991Y;
import java.io.Serializable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: gk.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18825t extends AbstractC18803B {

    /* JADX INFO: renamed from: a */
    public final boolean f60495a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18177e f60496b;

    /* JADX INFO: renamed from: c */
    public final String f60497c;

    public C18825t(Serializable body, boolean z10, InterfaceC18177e interfaceC18177e) {
        C19981l.m26525g(body, "body");
        this.f60495a = z10;
        this.f60496b = interfaceC18177e;
        this.f60497c = body.toString();
        if (interfaceC18177e != null && !interfaceC18177e.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // p660gk.AbstractC18803B
    /* JADX INFO: renamed from: d */
    public final String mo25048d() {
        return this.f60497c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18825t.class != obj.getClass()) {
            return false;
        }
        C18825t c18825t = (C18825t) obj;
        return this.f60495a == c18825t.f60495a && C19981l.m26521c(this.f60497c, c18825t.f60497c);
    }

    @Override // p660gk.AbstractC18803B
    /* JADX INFO: renamed from: f */
    public final boolean mo25049f() {
        return this.f60495a;
    }

    public final int hashCode() {
        return this.f60497c.hashCode() + (Boolean.hashCode(this.f60495a) * 31);
    }

    @Override // p660gk.AbstractC18803B
    public final String toString() {
        boolean z10 = this.f60495a;
        String str = this.f60497c;
        if (!z10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        C18991Y.m25202a(str, sb2);
        return sb2.toString();
    }
}
