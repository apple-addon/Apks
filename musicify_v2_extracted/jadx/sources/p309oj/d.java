package p309oj;

import Ei.InterfaceC1072e;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements f, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1072e f67428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1072e f67429b;

    public d(InterfaceC1072e classDescriptor) {
        l.g(classDescriptor, "classDescriptor");
        this.f67428a = classDescriptor;
        this.f67429b = classDescriptor;
    }

    public final boolean equals(Object obj) {
        d dVar = obj instanceof d ? (d) obj : null;
        return l.c(this.f67428a, dVar != null ? dVar.f67428a : null);
    }

    @Override // p309oj.f
    public final AbstractC6333z getType() {
        H hM = this.f67428a.m();
        l.f(hM, "getDefaultType(...)");
        return hM;
    }

    public final int hashCode() {
        return this.f67428a.hashCode();
    }

    @Override // p309oj.h
    public final InterfaceC1072e r() {
        return this.f67428a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        H hM = this.f67428a.m();
        l.f(hM, "getDefaultType(...)");
        sb2.append(hM);
        sb2.append('}');
        return sb2.toString();
    }
}
