package fk;

import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p195J3.C2446B;

/* JADX INFO: renamed from: fk.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18550g0 implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public final String f59866a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18176d f59867b;

    public C18550g0(String str, AbstractC18176d kind) {
        C19981l.m26525g(kind, "kind");
        this.f59866a = str;
        this.f59867b = kind;
    }

    /* JADX INFO: renamed from: a */
    public final void m24725a() {
        throw new IllegalStateException(C2446B.m3847a(new StringBuilder("Primitive descriptor "), this.f59866a, " does not have elements"));
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        m24725a();
        throw null;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return 0;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        m24725a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18550g0)) {
            return false;
        }
        C18550g0 c18550g0 = (C18550g0) obj;
        if (C19981l.m26521c(this.f59866a, c18550g0.f59866a)) {
            if (C19981l.m26521c(this.f59867b, c18550g0.f59867b)) {
                return true;
            }
        }
        return false;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        m24725a();
        throw null;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        m24725a();
        throw null;
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return this.f59867b;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f59866a;
    }

    public final int hashCode() {
        return (this.f59867b.hashCode() * 31) + this.f59866a.hashCode();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        m24725a();
        throw null;
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("PrimitiveDescriptor("), this.f59866a, ')');
    }
}
