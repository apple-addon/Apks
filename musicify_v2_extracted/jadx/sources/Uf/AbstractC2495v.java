package Uf;

import java.util.Comparator;

/* JADX INFO: renamed from: Uf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2495v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22895a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f22896b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f22897c = new b(1);

    /* JADX INFO: renamed from: Uf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC2495v {
        public static AbstractC2495v f(int i10) {
            if (i10 < 0) {
                return AbstractC2495v.f22896b;
            }
            return i10 > 0 ? AbstractC2495v.f22897c : AbstractC2495v.f22895a;
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v a(int i10, int i11) {
            int i12;
            if (i10 < i11) {
                i12 = -1;
            } else {
                i12 = i10 > i11 ? 1 : 0;
            }
            return f(i12);
        }

        @Override // Uf.AbstractC2495v
        public final <T> AbstractC2495v b(T t9, T t10, Comparator<T> comparator) {
            return f(comparator.compare(t9, t10));
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v c(boolean z10, boolean z11) {
            int i10;
            if (z10 == z11) {
                i10 = 0;
            } else {
                i10 = z10 ? 1 : -1;
            }
            return f(i10);
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v d(boolean z10, boolean z11) {
            int i10;
            if (z11 == z10) {
                i10 = 0;
            } else {
                i10 = z11 ? 1 : -1;
            }
            return f(i10);
        }

        @Override // Uf.AbstractC2495v
        public final int e() {
            return 0;
        }
    }

    public abstract AbstractC2495v a(int i10, int i11);

    public abstract <T> AbstractC2495v b(T t9, T t10, Comparator<T> comparator);

    public abstract AbstractC2495v c(boolean z10, boolean z11);

    public abstract AbstractC2495v d(boolean z10, boolean z11);

    public abstract int e();

    /* JADX INFO: renamed from: Uf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2495v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f22898d;

        public b(int i10) {
            this.f22898d = i10;
        }

        @Override // Uf.AbstractC2495v
        public final int e() {
            return this.f22898d;
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v a(int i10, int i11) {
            return this;
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v c(boolean z10, boolean z11) {
            return this;
        }

        @Override // Uf.AbstractC2495v
        public final AbstractC2495v d(boolean z10, boolean z11) {
            return this;
        }

        @Override // Uf.AbstractC2495v
        public final <T> AbstractC2495v b(T t9, T t10, Comparator<T> comparator) {
            return this;
        }
    }
}
