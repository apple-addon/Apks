package fk;

import bi.C10085x;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p195J3.C2495e;

/* JADX INFO: renamed from: fk.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18526O implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18177e f59826a;

    public AbstractC18526O(InterfaceC18177e interfaceC18177e) {
        this.f59826a = interfaceC18177e;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        Integer numM2967q = C1731v.m2967q(name);
        if (numM2967q != null) {
            return numM2967q.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return 1;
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
        if (!(obj instanceof AbstractC18526O)) {
            return false;
        }
        AbstractC18526O abstractC18526O = (AbstractC18526O) obj;
        return C19981l.m26521c(this.f59826a, abstractC18526O.f59826a) && C19981l.m26521c(mo24201h(), abstractC18526O.mo24201h());
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        if (i10 >= 0) {
            return C10085x.f36819a;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Illegal index ", ", ");
        sbM3981c.append(mo24201h());
        sbM3981c.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM3981c.toString().toString());
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        if (i10 >= 0) {
            return this.f59826a;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Illegal index ", ", ");
        sbM3981c.append(mo24201h());
        sbM3981c.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM3981c.toString().toString());
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return AbstractC18182j.b.f58489a;
    }

    public final int hashCode() {
        return mo24201h().hashCode() + (this.f59826a.hashCode() * 31);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Illegal index ", ", ");
        sbM3981c.append(mo24201h());
        sbM3981c.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM3981c.toString().toString());
    }

    public final String toString() {
        return mo24201h() + '(' + this.f59826a + ')';
    }
}
