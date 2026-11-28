package p231Ki;

import dj.C18167f;
import java.lang.annotation.Annotation;
import p435Ui.InterfaceC6842c;

/* JADX INFO: renamed from: Ki.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3364i extends AbstractC3363h implements InterfaceC6842c {

    /* JADX INFO: renamed from: b */
    public final Annotation f11372b;

    public C3364i(C18167f c18167f, Annotation annotation) {
        super(c18167f);
        this.f11372b = annotation;
    }

    @Override // p435Ui.InterfaceC6842c
    public final C3362g getAnnotation() {
        return new C3362g(this.f11372b);
    }
}
