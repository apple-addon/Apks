package V0;

import android.graphics.Path;

/* JADX INFO: renamed from: V0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2547m {

    /* JADX INFO: renamed from: V0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23291a;

        static {
            int[] iArr = new int[X.a.values().length];
            try {
                iArr[X.a.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[X.a.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23291a = iArr;
        }
    }

    public static final C2545k a() {
        return new C2545k(0);
    }

    public static final Path.Direction b(X.a aVar) {
        int i10 = a.f23291a[aVar.ordinal()];
        if (i10 == 1) {
            return Path.Direction.CCW;
        }
        if (i10 == 2) {
            return Path.Direction.CW;
        }
        throw new p020ai.n();
    }

    public static final void c(String str) {
        throw new IllegalStateException(str);
    }
}
