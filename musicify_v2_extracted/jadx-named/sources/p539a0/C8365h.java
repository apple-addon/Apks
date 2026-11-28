package p539a0;

/* JADX INFO: renamed from: a0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8365h {

    /* JADX INFO: renamed from: a */
    public static final C8364g f29043a;

    static {
        C8362e c8362e = new C8362e(50);
        f29043a = new C8364g(c8362e, c8362e, c8362e, c8362e);
    }

    /* JADX INFO: renamed from: a */
    public static final C8364g m10884a(float f10) {
        C8360c c8360c = new C8360c(f10);
        return new C8364g(c8360c, c8360c, c8360c, c8360c);
    }

    /* JADX INFO: renamed from: b */
    public static C8364g m10885b(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return new C8364g(new C8360c(f10), new C8360c(f11), new C8360c(f12), new C8360c(f13));
    }
}
