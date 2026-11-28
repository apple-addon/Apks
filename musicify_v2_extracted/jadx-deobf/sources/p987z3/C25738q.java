package p987z3;

import android.util.SparseBooleanArray;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25738q {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f88763a;

    /* JADX INFO: renamed from: z3.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final SparseBooleanArray f88764a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        public boolean f88765b;

        /* JADX INFO: renamed from: a */
        public final void m32150a(int i10) {
            C1255m.m2211y(!this.f88765b);
            this.f88764a.append(i10, true);
        }

        /* JADX INFO: renamed from: b */
        public final void m32151b(C25738q c25738q) {
            for (int i10 = 0; i10 < c25738q.f88763a.size(); i10++) {
                m32150a(c25738q.m32149b(i10));
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m32152c(int... iArr) {
            for (int i10 : iArr) {
                m32150a(i10);
            }
        }

        /* JADX INFO: renamed from: d */
        public final C25738q m32153d() {
            C1255m.m2211y(!this.f88765b);
            this.f88765b = true;
            return new C25738q(this.f88764a);
        }
    }

    public C25738q(SparseBooleanArray sparseBooleanArray) {
        this.f88763a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32148a(int... iArr) {
        for (int i10 : iArr) {
            if (this.f88763a.get(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final int m32149b(int i10) {
        SparseBooleanArray sparseBooleanArray = this.f88763a;
        C1255m.m2205s(i10, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C25738q) {
            return this.f88763a.equals(((C25738q) obj).f88763a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88763a.hashCode();
    }
}
