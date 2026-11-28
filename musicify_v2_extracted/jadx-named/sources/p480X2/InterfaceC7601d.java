package p480X2;

import p651g3.C18653m;
import p759m3.C20572d;

/* JADX INFO: renamed from: X2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7601d extends InterfaceC7616s.b {

    /* JADX INFO: renamed from: X2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7601d {

        /* JADX INFO: renamed from: a */
        public final C20572d f25852a;

        public a(C20572d c20572d) {
            this.f25852a = c20572d;
        }

        public final String toString() {
            return "BackgroundModifier(colorProvider=" + this.f25852a + ')';
        }
    }

    /* JADX INFO: renamed from: X2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC7601d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC7594E f25853a;

        /* JADX INFO: renamed from: b */
        public final int f25854b;

        /* JADX INFO: renamed from: c */
        public final C7603f f25855c;

        public b(InterfaceC7594E interfaceC7594E, int i10, C7603f c7603f) {
            this.f25853a = interfaceC7594E;
            this.f25854b = i10;
            this.f25855c = c7603f;
        }

        public final String toString() {
            return "BackgroundModifier(colorFilter=" + this.f25855c + ", imageProvider=" + this.f25853a + ", contentScale=" + ((Object) C18653m.m24784a(this.f25854b)) + ", alpha=null)";
        }
    }
}
