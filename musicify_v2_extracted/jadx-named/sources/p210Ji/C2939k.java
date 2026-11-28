package p210Ji;

import kotlin.jvm.internal.C19981l;
import p195J3.C2460I;
import p231Ki.AbstractC3379x;
import p416Ti.InterfaceC6494a;
import p435Ui.InterfaceC6851l;

/* JADX INFO: renamed from: Ji.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2939k {

    /* JADX INFO: renamed from: a */
    public static final C2939k f9532a = new C2939k();

    /* JADX INFO: renamed from: Ji.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6494a {

        /* JADX INFO: renamed from: b */
        public final AbstractC3379x f9533b;

        public a(AbstractC3379x javaElement) {
            C19981l.m26525g(javaElement, "javaElement");
            this.f9533b = javaElement;
        }

        @Override // p416Ti.InterfaceC6494a
        /* JADX INFO: renamed from: a */
        public final AbstractC3379x mo4775a() {
            return this.f9533b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            C2460I.m3874b(a.class, sb2, ": ");
            sb2.append(this.f9533b);
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m4774a(InterfaceC6851l javaElement) {
        C19981l.m26525g(javaElement, "javaElement");
        return new a((AbstractC3379x) javaElement);
    }
}
