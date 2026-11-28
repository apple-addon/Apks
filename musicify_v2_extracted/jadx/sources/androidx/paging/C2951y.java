package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2951y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2951y f32878d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2950x f32879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2950x f32880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2950x f32881c;

    /* JADX INFO: renamed from: androidx.paging.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32882a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32882a = iArr;
        }
    }

    static {
        AbstractC2950x.c cVar = AbstractC2950x.c.f32877c;
        f32878d = new C2951y(cVar, cVar, cVar);
    }

    public C2951y(AbstractC2950x refresh, AbstractC2950x prepend, AbstractC2950x append) {
        kotlin.jvm.internal.l.g(refresh, "refresh");
        kotlin.jvm.internal.l.g(prepend, "prepend");
        kotlin.jvm.internal.l.g(append, "append");
        this.f32879a = refresh;
        this.f32880b = prepend;
        this.f32881c = append;
        if (!(refresh instanceof AbstractC2950x.a) && !(append instanceof AbstractC2950x.a)) {
            boolean z10 = prepend instanceof AbstractC2950x.a;
        }
        if ((refresh instanceof AbstractC2950x.c) && (append instanceof AbstractC2950x.c)) {
            boolean z11 = prepend instanceof AbstractC2950x.c;
        }
    }

    public static C2951y a(C2951y c2951y, int i10) {
        AbstractC2950x append = AbstractC2950x.c.f32877c;
        AbstractC2950x refresh = (i10 & 1) != 0 ? c2951y.f32879a : append;
        AbstractC2950x prepend = (i10 & 2) != 0 ? c2951y.f32880b : append;
        if ((i10 & 4) != 0) {
            append = c2951y.f32881c;
        }
        c2951y.getClass();
        kotlin.jvm.internal.l.g(refresh, "refresh");
        kotlin.jvm.internal.l.g(prepend, "prepend");
        kotlin.jvm.internal.l.g(append, "append");
        return new C2951y(refresh, prepend, append);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2951y)) {
            return false;
        }
        C2951y c2951y = (C2951y) obj;
        return kotlin.jvm.internal.l.c(this.f32879a, c2951y.f32879a) && kotlin.jvm.internal.l.c(this.f32880b, c2951y.f32880b) && kotlin.jvm.internal.l.c(this.f32881c, c2951y.f32881c);
    }

    public final int hashCode() {
        return this.f32881c.hashCode() + ((this.f32880b.hashCode() + (this.f32879a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadStates(refresh=" + this.f32879a + ", prepend=" + this.f32880b + ", append=" + this.f32881c + ')';
    }
}
