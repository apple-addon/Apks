package fk;

import bi.C10085x;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p195J3.C2446B;
import p195J3.C2495e;

/* JADX INFO: renamed from: fk.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18530T implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public final String f59832a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18177e f59833b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18177e f59834c;

    public AbstractC18530T(String str, InterfaceC18177e interfaceC18177e, InterfaceC18177e interfaceC18177e2) {
        this.f59832a = str;
        this.f59833b = interfaceC18177e;
        this.f59834c = interfaceC18177e2;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        Integer numM2967q = C1731v.m2967q(name);
        if (numM2967q != null) {
            return numM2967q.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return 2;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC18530T)) {
            return false;
        }
        AbstractC18530T abstractC18530T = (AbstractC18530T) obj;
        return C19981l.m26521c(this.f59832a, abstractC18530T.f59832a) && C19981l.m26521c(this.f59833b, abstractC18530T.f59833b) && C19981l.m26521c(this.f59834c, abstractC18530T.f59834c);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        if (i10 >= 0) {
            return C10085x.f36819a;
        }
        throw new IllegalArgumentException(C2446B.m3847a(C2495e.m3981c(i10, "Illegal index ", ", "), this.f59832a, " expects only non-negative indices").toString());
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C2446B.m3847a(C2495e.m3981c(i10, "Illegal index ", ", "), this.f59832a, " expects only non-negative indices").toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f59833b;
        }
        if (i11 == 1) {
            return this.f59834c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return AbstractC18182j.c.f58490a;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f59832a;
    }

    public final int hashCode() {
        return this.f59834c.hashCode() + ((this.f59833b.hashCode() + (this.f59832a.hashCode() * 31)) * 31);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(C2446B.m3847a(C2495e.m3981c(i10, "Illegal index ", ", "), this.f59832a, " expects only non-negative indices").toString());
    }

    public final String toString() {
        return this.f59832a + '(' + this.f59833b + ", " + this.f59834c + ')';
    }
}
