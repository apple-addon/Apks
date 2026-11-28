package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32834d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends o0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32836f;

        public a(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(i12, i13, i14, i15);
            this.f32835e = i10;
            this.f32836f = i11;
        }

        @Override // androidx.paging.o0
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f32835e == aVar.f32835e && this.f32836f == aVar.f32836f) {
                if (this.f32831a == aVar.f32831a) {
                    if (this.f32832b == aVar.f32832b) {
                        if (this.f32833c == aVar.f32833c) {
                            if (this.f32834d == aVar.f32834d) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        @Override // androidx.paging.o0
        public final int hashCode() {
            return Integer.hashCode(this.f32836f) + Integer.hashCode(this.f32835e) + super.hashCode();
        }

        public final String toString() {
            return Gj.s.m("ViewportHint.Access(\n            |    pageOffset=" + this.f32835e + ",\n            |    indexInPage=" + this.f32836f + ",\n            |    presentedItemsBefore=" + this.f32831a + ",\n            |    presentedItemsAfter=" + this.f32832b + ",\n            |    originalPageOffsetFirst=" + this.f32833c + ",\n            |    originalPageOffsetLast=" + this.f32834d + ",\n            |)");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends o0 {
        public final String toString() {
            return Gj.s.m("ViewportHint.Initial(\n            |    presentedItemsBefore=" + this.f32831a + ",\n            |    presentedItemsAfter=" + this.f32832b + ",\n            |    originalPageOffsetFirst=" + this.f32833c + ",\n            |    originalPageOffsetLast=" + this.f32834d + ",\n            |)");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32837a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32837a = iArr;
        }
    }

    public o0(int i10, int i11, int i12, int i13) {
        this.f32831a = i10;
        this.f32832b = i11;
        this.f32833c = i12;
        this.f32834d = i13;
    }

    public final int a(T4.D loadType) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        int i10 = c.f32837a[loadType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i10 == 2) {
            return this.f32831a;
        }
        if (i10 == 3) {
            return this.f32832b;
        }
        throw new p020ai.n();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f32831a == o0Var.f32831a && this.f32832b == o0Var.f32832b && this.f32833c == o0Var.f32833c && this.f32834d == o0Var.f32834d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f32834d) + Integer.hashCode(this.f32833c) + Integer.hashCode(this.f32832b) + Integer.hashCode(this.f32831a);
    }
}
