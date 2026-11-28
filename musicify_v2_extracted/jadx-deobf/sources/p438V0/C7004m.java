package p438V0;

import ai.C8537n;
import android.graphics.Path;

/* JADX INFO: renamed from: V0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7004m {

    /* JADX INFO: renamed from: V0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23592a;

        static {
            int[] iArr = new int[InterfaceC6977X.a.values().length];
            try {
                iArr[InterfaceC6977X.a.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC6977X.a.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23592a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C7000k m9449a() {
        return new C7000k(0);
    }

    /* JADX INFO: renamed from: b */
    public static final Path.Direction m9450b(InterfaceC6977X.a aVar) {
        int i10 = a.f23592a[aVar.ordinal()];
        if (i10 == 1) {
            return Path.Direction.CCW;
        }
        if (i10 == 2) {
            return Path.Direction.CW;
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: c */
    public static final void m9451c(String str) {
        throw new IllegalStateException(str);
    }
}
