package p434Uf;

import java.util.Comparator;

/* JADX INFO: renamed from: Uf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6828v {

    /* JADX INFO: renamed from: a */
    public static final a f23187a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f23188b = new b(-1);

    /* JADX INFO: renamed from: c */
    public static final b f23189c = new b(1);

    /* JADX INFO: renamed from: Uf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6828v {
        /* JADX INFO: renamed from: f */
        public static AbstractC6828v m9231f(int i10) {
            if (i10 < 0) {
                return AbstractC6828v.f23188b;
            }
            return i10 > 0 ? AbstractC6828v.f23189c : AbstractC6828v.f23187a;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: a */
        public final AbstractC6828v mo9226a(int i10, int i11) {
            int i12;
            if (i10 < i11) {
                i12 = -1;
            } else {
                i12 = i10 > i11 ? 1 : 0;
            }
            return m9231f(i12);
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: b */
        public final <T> AbstractC6828v mo9227b(T t9, T t10, Comparator<T> comparator) {
            return m9231f(comparator.compare(t9, t10));
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: c */
        public final AbstractC6828v mo9228c(boolean z10, boolean z11) {
            int i10;
            if (z10 == z11) {
                i10 = 0;
            } else {
                i10 = z10 ? 1 : -1;
            }
            return m9231f(i10);
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: d */
        public final AbstractC6828v mo9229d(boolean z10, boolean z11) {
            int i10;
            if (z11 == z10) {
                i10 = 0;
            } else {
                i10 = z11 ? 1 : -1;
            }
            return m9231f(i10);
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: e */
        public final int mo9230e() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6828v mo9226a(int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract <T> AbstractC6828v mo9227b(T t9, T t10, Comparator<T> comparator);

    /* JADX INFO: renamed from: c */
    public abstract AbstractC6828v mo9228c(boolean z10, boolean z11);

    /* JADX INFO: renamed from: d */
    public abstract AbstractC6828v mo9229d(boolean z10, boolean z11);

    /* JADX INFO: renamed from: e */
    public abstract int mo9230e();

    /* JADX INFO: renamed from: Uf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6828v {

        /* JADX INFO: renamed from: d */
        public final int f23190d;

        public b(int i10) {
            this.f23190d = i10;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: e */
        public final int mo9230e() {
            return this.f23190d;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: a */
        public final AbstractC6828v mo9226a(int i10, int i11) {
            return this;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: c */
        public final AbstractC6828v mo9228c(boolean z10, boolean z11) {
            return this;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: d */
        public final AbstractC6828v mo9229d(boolean z10, boolean z11) {
            return this;
        }

        @Override // p434Uf.AbstractC6828v
        /* JADX INFO: renamed from: b */
        public final <T> AbstractC6828v mo9227b(T t9, T t10, Comparator<T> comparator) {
            return this;
        }
    }
}
