package p231Ki;

import dj.C18163b;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6852m;

/* JADX INFO: renamed from: Ki.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3380y extends AbstractC3363h implements InterfaceC6852m {

    /* JADX INFO: renamed from: b */
    public final Enum<?> f11391b;

    public C3380y(C18167f c18167f, Enum<?> r10) {
        super(c18167f);
        this.f11391b = r10;
    }

    @Override // p435Ui.InterfaceC6852m
    /* JADX INFO: renamed from: c */
    public final C18163b mo5264c() {
        Class<?> enclosingClass = this.f11391b.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        C19981l.m26522d(enclosingClass);
        return C3361f.m5235a(enclosingClass);
    }

    @Override // p435Ui.InterfaceC6852m
    /* JADX INFO: renamed from: d */
    public final C18167f mo5265d() {
        return C18167f.m24182o(this.f11391b.name());
    }
}
