package p804oj;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: oj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21248d implements InterfaceC21250f, InterfaceC21252h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1138e f69106a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1138e f69107b;

    public C21248d(InterfaceC1138e classDescriptor) {
        C19981l.m26525g(classDescriptor, "classDescriptor");
        this.f69106a = classDescriptor;
        this.f69107b = classDescriptor;
    }

    public final boolean equals(Object obj) {
        C21248d c21248d = obj instanceof C21248d ? (C21248d) obj : null;
        return C19981l.m26521c(this.f69106a, c21248d != null ? c21248d.f69106a : null);
    }

    @Override // p804oj.InterfaceC21250f
    public final AbstractC23607z getType() {
        AbstractC23547H abstractC23547HMo1865m = this.f69106a.mo1865m();
        C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
        return abstractC23547HMo1865m;
    }

    public final int hashCode() {
        return this.f69106a.hashCode();
    }

    @Override // p804oj.InterfaceC21252h
    /* JADX INFO: renamed from: r */
    public final InterfaceC1138e mo28023r() {
        return this.f69106a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        AbstractC23547H abstractC23547HMo1865m = this.f69106a.mo1865m();
        C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
        sb2.append(abstractC23547HMo1865m);
        sb2.append('}');
        return sb2.toString();
    }
}
