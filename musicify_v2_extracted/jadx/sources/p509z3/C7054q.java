package p509z3;

import F3.m;
import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: z3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7054q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f86832a;

    /* JADX INFO: renamed from: z3.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseBooleanArray f86833a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f86834b;

        public final void a(int i10) {
            m.y(!this.f86834b);
            this.f86833a.append(i10, true);
        }

        public final void b(C7054q c7054q) {
            for (int i10 = 0; i10 < c7054q.f86832a.size(); i10++) {
                a(c7054q.b(i10));
            }
        }

        public final void c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
        }

        public final C7054q d() {
            m.y(!this.f86834b);
            this.f86834b = true;
            return new C7054q(this.f86833a);
        }
    }

    public C7054q(SparseBooleanArray sparseBooleanArray) {
        this.f86832a = sparseBooleanArray;
    }

    public final boolean a(int... iArr) {
        for (int i10 : iArr) {
            if (this.f86832a.get(i10)) {
                return true;
            }
        }
        return false;
    }

    public final int b(int i10) {
        SparseBooleanArray sparseBooleanArray = this.f86832a;
        m.s(i10, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7054q) {
            return this.f86832a.equals(((C7054q) obj).f86832a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86832a.hashCode();
    }
}
