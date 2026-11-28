package p035Bd;

import java.io.Serializable;

/* JADX INFO: renamed from: Bd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0365n {

    /* JADX INFO: renamed from: a */
    public static final b f1245a = new b();

    /* JADX INFO: renamed from: Bd.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC0365n implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: b */
        public final AbstractC0365n f1246b;

        /* JADX INFO: renamed from: c */
        public final AbstractC0365n f1247c;

        public a(AbstractC0365n abstractC0365n, AbstractC0365n abstractC0365n2) {
            this.f1246b = abstractC0365n;
            this.f1247c = abstractC0365n2;
        }

        @Override // p035Bd.AbstractC0365n
        /* JADX INFO: renamed from: a */
        public final String mo601a(String str) {
            return this.f1246b.mo601a(this.f1247c.mo601a(str));
        }

        public final String toString() {
            return "[ChainedTransformer(" + this.f1246b + ", " + this.f1247c + ")]";
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo601a(String str);

    /* JADX INFO: renamed from: Bd.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0365n implements Serializable {
        private static final long serialVersionUID = 1;

        @Override // p035Bd.AbstractC0365n
        /* JADX INFO: renamed from: a */
        public final String mo601a(String str) {
            return str;
        }
    }
}
