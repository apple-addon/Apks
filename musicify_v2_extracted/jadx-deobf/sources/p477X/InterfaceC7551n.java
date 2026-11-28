package p477X;

import p295O1.C4292f;
import p457W.InterfaceC7310W;

/* JADX INFO: renamed from: X.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7551n {

    /* JADX INFO: renamed from: X.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7551n {

        /* JADX INFO: renamed from: a */
        public final float f25668a;

        public a(float f10) {
            this.f25668a = f10;
        }

        @Override // p477X.InterfaceC7551n
        /* JADX INFO: renamed from: a */
        public final int mo8333a(InterfaceC7310W interfaceC7310W, int i10) {
            return interfaceC7310W.mo6324x0(this.f25668a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return C4292f.m6472e(this.f25668a, ((a) obj).f25668a);
        }

        public final int hashCode() {
            return Float.hashCode(this.f25668a);
        }
    }

    /* JADX INFO: renamed from: a */
    int mo8333a(InterfaceC7310W interfaceC7310W, int i10);
}
