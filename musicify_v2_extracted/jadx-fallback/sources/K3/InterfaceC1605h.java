package K3;

/* JADX INFO: renamed from: K3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1605h {

    /* JADX INFO: renamed from: K3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b();

        void c(long r1);

        void d();

        void onReleased();
    }

    /* JADX INFO: renamed from: K3.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10350b;

        public b(int r2, boolean r3) {
                r1 = this;
                java.lang.String r0 = "AudioOutput write failed: "
                java.lang.String r0 = F9.c.a(r2, r0)
                r1.<init>(r0)
                r1.f10350b = r3
                r1.f10349a = r2
                return
        }
    }

    void a(android.media.AudioDeviceInfo r1);

    void b(p509z3.E r1);

    boolean c();

    void d();

    default void e(J3.R0 r1) {
            r0 = this;
            return
    }

    void f(int r1, int r2);

    boolean g();

    int getAudioSessionId();

    p509z3.E getPlaybackParameters();

    long getPositionUs();

    int getSampleRate();

    boolean h(long r1, int r3, java.nio.ByteBuffer r4) throws K3.InterfaceC1605h.b;

    long i();

    void pause();

    void play();

    void release();

    void setVolume(float r1);

    void stop();
}
