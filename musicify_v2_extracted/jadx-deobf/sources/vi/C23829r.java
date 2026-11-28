package vi;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p980yi.C25467e0;

/* JADX INFO: renamed from: vi.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23829r {

    /* JADX INFO: renamed from: c */
    public static final C23829r f79651c = new C23829r(null, null);

    /* JADX INFO: renamed from: a */
    public final EnumC23830s f79652a;

    /* JADX INFO: renamed from: b */
    public final C25467e0 f79653b;

    /* JADX INFO: renamed from: vi.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f79654a;

        static {
            int[] iArr = new int[EnumC23830s.values().length];
            try {
                iArr[EnumC23830s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23830s.f79655IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23830s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f79654a = iArr;
        }
    }

    public C23829r(EnumC23830s enumC23830s, C25467e0 c25467e0) {
        String str;
        this.f79652a = enumC23830s;
        this.f79653b = c25467e0;
        if ((enumC23830s == null) == (c25467e0 == null)) {
            return;
        }
        if (enumC23830s == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC23830s + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23829r)) {
            return false;
        }
        C23829r c23829r = (C23829r) obj;
        return this.f79652a == c23829r.f79652a && C19981l.m26521c(this.f79653b, c23829r.f79653b);
    }

    public final int hashCode() {
        EnumC23830s enumC23830s = this.f79652a;
        int iHashCode = (enumC23830s == null ? 0 : enumC23830s.hashCode()) * 31;
        C25467e0 c25467e0 = this.f79653b;
        return iHashCode + (c25467e0 != null ? c25467e0.hashCode() : 0);
    }

    public final String toString() {
        EnumC23830s enumC23830s = this.f79652a;
        int i10 = enumC23830s == null ? -1 : a.f79654a[enumC23830s.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        C25467e0 c25467e0 = this.f79653b;
        if (i10 == 1) {
            return String.valueOf(c25467e0);
        }
        if (i10 == 2) {
            return "in " + c25467e0;
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        return "out " + c25467e0;
    }
}
