package V3;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23412d;

        public a(int i10, int i11, int i12, int i13) {
            this.f23409a = i10;
            this.f23410b = i11;
            this.f23411c = i12;
            this.f23412d = i13;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23414b;

        public b(int i10, long j10) {
            F3.m.n(j10 >= 0);
            this.f23413a = i10;
            this.f23414b = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IOException f23415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23416b;

        public c(int i10, IOException iOException) {
            this.f23415a = iOException;
            this.f23416b = i10;
        }
    }

    long a(c cVar);

    int getMinimumLoadableRetryCount(int i10);
}
