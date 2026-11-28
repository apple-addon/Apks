package V3;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: V3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0241a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CopyOnWriteArrayList<C0242a> f23376a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: V3.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0242a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Handler f23377a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final a f23378b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f23379c;

                public C0242a(Handler handler, a aVar) {
                    this.f23377a = handler;
                    this.f23378b = aVar;
                }
            }
        }

        void onBandwidthSample(int i10, long j10, long j11);
    }

    void a(Handler handler, a aVar);

    void b(a aVar);

    long getBitrateEstimate();

    g getTransferListener();
}
