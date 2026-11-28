package Bd;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1263a = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends n implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f1264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n f1265c;

        public a(n nVar, n nVar2) {
            this.f1264b = nVar;
            this.f1265c = nVar2;
        }

        @Override // Bd.n
        public final String a(String str) {
            return this.f1264b.a(this.f1265c.a(str));
        }

        public final String toString() {
            return "[ChainedTransformer(" + this.f1264b + ", " + this.f1265c + ")]";
        }
    }

    public abstract String a(String str);

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements Serializable {
        private static final long serialVersionUID = 1;

        @Override // Bd.n
        public final String a(String str) {
            return str;
        }
    }
}
