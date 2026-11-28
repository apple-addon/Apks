package p231Ki;

import bi.C10085x;
import dj.C18164c;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p195J3.C2460I;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6859t;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ki.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3349D extends AbstractC3379x implements InterfaceC6859t {

    /* JADX INFO: renamed from: a */
    public final C18164c f11341a;

    public C3349D(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        this.f11341a = fqName;
    }

    @Override // p435Ui.InterfaceC6859t
    /* JADX INFO: renamed from: c */
    public final C18164c mo5229c() {
        return this.f11341a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3349D) {
            return C19981l.m26521c(this.f11341a, ((C3349D) obj).f11341a);
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6843d
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return C10085x.f36819a;
    }

    public final int hashCode() {
        return this.f11341a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C3349D.class, sb2, ": ");
        sb2.append(this.f11341a);
        return sb2.toString();
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return null;
    }

    @Override // p435Ui.InterfaceC6859t
    /* JADX INFO: renamed from: B */
    public final void mo5228B(InterfaceC21233l interfaceC21233l) {
    }
}
