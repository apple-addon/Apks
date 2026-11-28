package Ji;

import J3.I;
import Ki.x;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f9420a = new k();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ti.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f9421b;

        public a(x javaElement) {
            l.g(javaElement, "javaElement");
            this.f9421b = javaElement;
        }

        @Override // Ti.a
        public final x a() {
            return this.f9421b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            I.b(a.class, sb2, ": ");
            sb2.append(this.f9421b);
            return sb2.toString();
        }
    }

    public final a a(Ui.l javaElement) {
        l.g(javaElement, "javaElement");
        return new a((x) javaElement);
    }
}
