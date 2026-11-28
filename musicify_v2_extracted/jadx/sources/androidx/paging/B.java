package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2950x f32449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC2950x f32450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC2950x f32451c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32452a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32452a = iArr;
        }
    }

    public B() {
        AbstractC2950x.c cVar = AbstractC2950x.c.f32877c;
        this.f32449a = cVar;
        this.f32450b = cVar;
        this.f32451c = cVar;
    }

    public final AbstractC2950x a(T4.D loadType) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        int i10 = a.f32452a[loadType.ordinal()];
        if (i10 == 1) {
            return this.f32449a;
        }
        if (i10 == 2) {
            return this.f32451c;
        }
        if (i10 == 3) {
            return this.f32450b;
        }
        throw new p020ai.n();
    }

    public final void b(T4.D type, AbstractC2950x state) {
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(state, "state");
        int i10 = a.f32452a[type.ordinal()];
        if (i10 == 1) {
            this.f32449a = state;
        } else if (i10 == 2) {
            this.f32451c = state;
        } else {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            this.f32450b = state;
        }
    }

    public final void c(C2951y states) {
        kotlin.jvm.internal.l.g(states, "states");
        this.f32449a = states.f32879a;
        this.f32451c = states.f32881c;
        this.f32450b = states.f32880b;
    }

    public final C2951y d() {
        return new C2951y(this.f32449a, this.f32450b, this.f32451c);
    }
}
