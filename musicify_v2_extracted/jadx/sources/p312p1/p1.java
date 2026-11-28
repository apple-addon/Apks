package p312p1;

import Ei.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface p1 {
    long a();

    long b();

    default float c() {
        return 0.0f;
    }

    default float d() {
        return 2.0f;
    }

    default long e() {
        float f10 = 48;
        return k0.b(f10, f10);
    }

    default float f() {
        return Float.MAX_VALUE;
    }

    float g();

    default float h() {
        return 16.0f;
    }
}
