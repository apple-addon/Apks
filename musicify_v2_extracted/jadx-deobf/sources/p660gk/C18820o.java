package p660gk;

import ai.C8535l;
import ai.C8543t;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: gk.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18820o implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public final C8543t f60494a;

    public C18820o(InterfaceC21222a<? extends InterfaceC18177e> interfaceC21222a) {
        this.f60494a = C8535l.m11031b(interfaceC21222a);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC18177e m25074a() {
        return (InterfaceC18177e) this.f60494a.getValue();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        return m25074a().mo24196c(name);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return m25074a().mo24197d();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return m25074a().mo24198e(i10);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        return m25074a().mo24199f(i10);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        return m25074a().mo24200g(i10);
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return m25074a().getKind();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return m25074a().mo24201h();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        return m25074a().mo24202i(i10);
    }
}
