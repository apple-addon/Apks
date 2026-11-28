package p441V3;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: V3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7030d {

    /* JADX INFO: renamed from: V3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: V3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26045a {

            /* JADX INFO: renamed from: a */
            public final CopyOnWriteArrayList<C26046a> f23679a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: V3.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26046a {

                /* JADX INFO: renamed from: a */
                public final Handler f23680a;

                /* JADX INFO: renamed from: b */
                public final a f23681b;

                /* JADX INFO: renamed from: c */
                public boolean f23682c;

                public C26046a(Handler handler, a aVar) {
                    this.f23680a = handler;
                    this.f23681b = aVar;
                }
            }
        }

        void onBandwidthSample(int i10, long j10, long j11);
    }

    /* JADX INFO: renamed from: a */
    void mo9529a(Handler handler, a aVar);

    /* JADX INFO: renamed from: b */
    void mo9530b(a aVar);

    long getBitrateEstimate();

    C7033g getTransferListener();
}
