package fk;

import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18533W implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public static final C18533W f59837a = new C18533W();

    /* JADX INFO: renamed from: b */
    public static final AbstractC18182j.d f59838b = AbstractC18182j.d.f58491a;

    /* JADX INFO: renamed from: c */
    public static final String f59839c = "kotlin.Nothing";

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return 0;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return f59838b;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return f59839c;
    }

    public final int hashCode() {
        return (f59838b.hashCode() * 31) + f59839c.hashCode();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
