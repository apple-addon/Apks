package K3;

import J3.R0;
import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: K3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1605h {

    /* JADX INFO: renamed from: K3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b();

        void c(long j10);

        void d();

        void onReleased();
    }

    /* JADX INFO: renamed from: K3.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10350b;

        public b(int i10, boolean z10) {
            super(F9.c.a(i10, "AudioOutput write failed: "));
            this.f10350b = z10;
            this.f10349a = i10;
        }
    }

    void a(AudioDeviceInfo audioDeviceInfo);

    void b(p509z3.E e10);

    boolean c();

    void d();

    void f(int i10, int i11);

    boolean g();

    int getAudioSessionId();

    p509z3.E getPlaybackParameters();

    long getPositionUs();

    int getSampleRate();

    boolean h(long j10, int i10, ByteBuffer byteBuffer) throws b;

    long i();

    void pause();

    void play();

    void release();

    void setVolume(float f10);

    void stop();

    default void e(R0 r10) {
    }
}
