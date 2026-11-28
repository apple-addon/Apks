package androidx.paging;

import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9346y {

    /* JADX INFO: renamed from: d */
    public static final C9346y f33378d;

    /* JADX INFO: renamed from: a */
    public final AbstractC9345x f33379a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9345x f33380b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9345x f33381c;

    /* JADX INFO: renamed from: androidx.paging.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33382a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33382a = iArr;
        }
    }

    static {
        AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
        f33378d = new C9346y(cVar, cVar, cVar);
    }

    public C9346y(AbstractC9345x refresh, AbstractC9345x prepend, AbstractC9345x append) {
        C19981l.m26525g(refresh, "refresh");
        C19981l.m26525g(prepend, "prepend");
        C19981l.m26525g(append, "append");
        this.f33379a = refresh;
        this.f33380b = prepend;
        this.f33381c = append;
        if (!(refresh instanceof AbstractC9345x.a) && !(append instanceof AbstractC9345x.a)) {
            boolean z10 = prepend instanceof AbstractC9345x.a;
        }
        if ((refresh instanceof AbstractC9345x.c) && (append instanceof AbstractC9345x.c)) {
            boolean z11 = prepend instanceof AbstractC9345x.c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C9346y m13221a(C9346y c9346y, int i10) {
        AbstractC9345x append = AbstractC9345x.c.f33377c;
        AbstractC9345x refresh = (i10 & 1) != 0 ? c9346y.f33379a : append;
        AbstractC9345x prepend = (i10 & 2) != 0 ? c9346y.f33380b : append;
        if ((i10 & 4) != 0) {
            append = c9346y.f33381c;
        }
        c9346y.getClass();
        C19981l.m26525g(refresh, "refresh");
        C19981l.m26525g(prepend, "prepend");
        C19981l.m26525g(append, "append");
        return new C9346y(refresh, prepend, append);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9346y)) {
            return false;
        }
        C9346y c9346y = (C9346y) obj;
        return C19981l.m26521c(this.f33379a, c9346y.f33379a) && C19981l.m26521c(this.f33380b, c9346y.f33380b) && C19981l.m26521c(this.f33381c, c9346y.f33381c);
    }

    public final int hashCode() {
        return this.f33381c.hashCode() + ((this.f33380b.hashCode() + (this.f33379a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadStates(refresh=" + this.f33379a + ", prepend=" + this.f33380b + ", append=" + this.f33381c + ')';
    }
}
