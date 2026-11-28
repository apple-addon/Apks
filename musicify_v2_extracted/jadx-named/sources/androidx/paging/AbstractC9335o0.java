package androidx.paging;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9335o0 {

    /* JADX INFO: renamed from: a */
    public final int f33331a;

    /* JADX INFO: renamed from: b */
    public final int f33332b;

    /* JADX INFO: renamed from: c */
    public final int f33333c;

    /* JADX INFO: renamed from: d */
    public final int f33334d;

    /* JADX INFO: renamed from: androidx.paging.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9335o0 {

        /* JADX INFO: renamed from: e */
        public final int f33335e;

        /* JADX INFO: renamed from: f */
        public final int f33336f;

        public a(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(i12, i13, i14, i15);
            this.f33335e = i10;
            this.f33336f = i11;
        }

        @Override // androidx.paging.AbstractC9335o0
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f33335e == aVar.f33335e && this.f33336f == aVar.f33336f) {
                if (this.f33331a == aVar.f33331a) {
                    if (this.f33332b == aVar.f33332b) {
                        if (this.f33333c == aVar.f33333c) {
                            if (this.f33334d == aVar.f33334d) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        @Override // androidx.paging.AbstractC9335o0
        public final int hashCode() {
            return Integer.hashCode(this.f33336f) + Integer.hashCode(this.f33335e) + super.hashCode();
        }

        public final String toString() {
            return C1728s.m2963m("ViewportHint.Access(\n            |    pageOffset=" + this.f33335e + ",\n            |    indexInPage=" + this.f33336f + ",\n            |    presentedItemsBefore=" + this.f33331a + ",\n            |    presentedItemsAfter=" + this.f33332b + ",\n            |    originalPageOffsetFirst=" + this.f33333c + ",\n            |    originalPageOffsetLast=" + this.f33334d + ",\n            |)");
        }
    }

    /* JADX INFO: renamed from: androidx.paging.o0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9335o0 {
        public final String toString() {
            return C1728s.m2963m("ViewportHint.Initial(\n            |    presentedItemsBefore=" + this.f33331a + ",\n            |    presentedItemsAfter=" + this.f33332b + ",\n            |    originalPageOffsetFirst=" + this.f33333c + ",\n            |    originalPageOffsetLast=" + this.f33334d + ",\n            |)");
        }
    }

    /* JADX INFO: renamed from: androidx.paging.o0$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33337a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33337a = iArr;
        }
    }

    public AbstractC9335o0(int i10, int i11, int i12, int i13) {
        this.f33331a = i10;
        this.f33332b = i11;
        this.f33333c = i12;
        this.f33334d = i13;
    }

    /* JADX INFO: renamed from: a */
    public final int m13217a(EnumC6285D loadType) {
        C19981l.m26525g(loadType, "loadType");
        int i10 = c.f33337a[loadType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i10 == 2) {
            return this.f33331a;
        }
        if (i10 == 3) {
            return this.f33332b;
        }
        throw new C8537n();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC9335o0)) {
            return false;
        }
        AbstractC9335o0 abstractC9335o0 = (AbstractC9335o0) obj;
        return this.f33331a == abstractC9335o0.f33331a && this.f33332b == abstractC9335o0.f33332b && this.f33333c == abstractC9335o0.f33333c && this.f33334d == abstractC9335o0.f33334d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f33334d) + Integer.hashCode(this.f33333c) + Integer.hashCode(this.f33332b) + Integer.hashCode(this.f33331a);
    }
}
