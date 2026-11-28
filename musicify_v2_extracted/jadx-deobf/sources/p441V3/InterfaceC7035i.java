package p441V3;

import java.io.IOException;
import p112F3.C1255m;

/* JADX INFO: renamed from: V3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7035i {

    /* JADX INFO: renamed from: V3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f23713a;

        /* JADX INFO: renamed from: b */
        public final int f23714b;

        /* JADX INFO: renamed from: c */
        public final int f23715c;

        /* JADX INFO: renamed from: d */
        public final int f23716d;

        public a(int i10, int i11, int i12, int i13) {
            this.f23713a = i10;
            this.f23714b = i11;
            this.f23715c = i12;
            this.f23716d = i13;
        }
    }

    /* JADX INFO: renamed from: V3.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f23717a;

        /* JADX INFO: renamed from: b */
        public final long f23718b;

        public b(int i10, long j10) {
            C1255m.m2200n(j10 >= 0);
            this.f23717a = i10;
            this.f23718b = j10;
        }
    }

    /* JADX INFO: renamed from: V3.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final IOException f23719a;

        /* JADX INFO: renamed from: b */
        public final int f23720b;

        public c(int i10, IOException iOException) {
            this.f23719a = iOException;
            this.f23720b = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo9534a(c cVar);

    int getMinimumLoadableRetryCount(int i10);
}
