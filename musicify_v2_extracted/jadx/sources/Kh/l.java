package Kh;

import J3.C1358q;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T> extends p522zh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f11105a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T[] f11107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11110e;

        public a(p522zh.k<? super T> kVar, T[] tArr) {
            this.f11106a = kVar;
            this.f11107b = tArr;
        }

        @Override // Th.g
        public final void clear() {
            this.f11108c = this.f11107b.length;
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11110e = true;
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11110e;
        }

        @Override // Th.c
        public final int g(int i10) {
            this.f11109d = true;
            return 1;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            return this.f11108c == this.f11107b.length;
        }

        @Override // Th.g
        public final T poll() {
            int i10 = this.f11108c;
            T[] tArr = this.f11107b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f11108c = i10 + 1;
            T t9 = tArr[i10];
            Objects.requireNonNull(t9, "The array element is null");
            return t9;
        }
    }

    public l(T[] tArr) {
        this.f11105a = tArr;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        T[] tArr = this.f11105a;
        a aVar = new a(kVar, tArr);
        kVar.a(aVar);
        if (aVar.f11109d) {
            return;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length && !aVar.f11110e; i10++) {
            T t9 = tArr[i10];
            if (t9 == null) {
                aVar.f11106a.onError(new NullPointerException(C1358q.d(i10, "The element at index ", " is null")));
                return;
            }
            aVar.f11106a.c(t9);
        }
        if (aVar.f11110e) {
            return;
        }
        aVar.f11106a.b();
    }
}
