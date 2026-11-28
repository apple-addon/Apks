package p231Ki;

import dj.C18164c;
import dj.C18167f;
import java.lang.annotation.Annotation;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p195J3.C2460I;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6862w;
import p435Ui.InterfaceC6865z;

/* JADX INFO: renamed from: Ki.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3354I extends AbstractC3379x implements InterfaceC6865z {

    /* JADX INFO: renamed from: a */
    public final AbstractC3352G f11346a;

    /* JADX INFO: renamed from: b */
    public final Annotation[] f11347b;

    /* JADX INFO: renamed from: c */
    public final String f11348c;

    /* JADX INFO: renamed from: d */
    public final boolean f11349d;

    public C3354I(AbstractC3352G abstractC3352G, Annotation[] reflectAnnotations, String str, boolean z10) {
        C19981l.m26525g(reflectAnnotations, "reflectAnnotations");
        this.f11346a = abstractC3352G;
        this.f11347b = reflectAnnotations;
        this.f11348c = str;
        this.f11349d = z10;
    }

    @Override // p435Ui.InterfaceC6865z
    /* JADX INFO: renamed from: d */
    public final boolean mo5231d() {
        return this.f11349d;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection getAnnotations() {
        return C0236h.m490k(this.f11347b);
    }

    @Override // p435Ui.InterfaceC6865z
    public final C18167f getName() {
        String str = this.f11348c;
        if (str != null) {
            return C18167f.m24181n(str);
        }
        return null;
    }

    @Override // p435Ui.InterfaceC6865z
    public final InterfaceC6862w getType() {
        return this.f11346a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C3354I.class, sb2, ": ");
        sb2.append(this.f11349d ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(this.f11346a);
        return sb2.toString();
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return C0236h.m489j(this.f11347b, fqName);
    }
}
