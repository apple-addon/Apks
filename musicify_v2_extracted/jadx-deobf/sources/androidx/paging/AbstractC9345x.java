package androidx.paging;

import p179I8.C2316a;

/* JADX INFO: renamed from: androidx.paging.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9345x {

    /* JADX INFO: renamed from: a */
    public final boolean f33374a;

    /* JADX INFO: renamed from: androidx.paging.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9345x {
    }

    /* JADX INFO: renamed from: androidx.paging.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9345x {

        /* JADX INFO: renamed from: b */
        public static final b f33375b = new b();

        public b() {
            super(false);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f33374a == ((b) obj).f33374a;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f33374a);
        }

        public final String toString() {
            return C2316a.m3648a(new StringBuilder("Loading(endOfPaginationReached="), this.f33374a, ')');
        }
    }

    /* JADX INFO: renamed from: androidx.paging.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC9345x {

        /* JADX INFO: renamed from: b */
        public static final c f33376b = new c(true);

        /* JADX INFO: renamed from: c */
        public static final c f33377c = new c(false);

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f33374a == ((c) obj).f33374a;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f33374a);
        }

        public final String toString() {
            return C2316a.m3648a(new StringBuilder("NotLoading(endOfPaginationReached="), this.f33374a, ')');
        }
    }

    public AbstractC9345x(boolean z10) {
        this.f33374a = z10;
    }
}
