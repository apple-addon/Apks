package p216K3;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import p118F9.C1357c;
import p195J3.C2478R0;
import p987z3.C25704E;

/* JADX INFO: renamed from: K3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3183h {

    /* JADX INFO: renamed from: K3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4974a();

        /* JADX INFO: renamed from: b */
        void mo4975b();

        /* JADX INFO: renamed from: c */
        void mo4976c(long j10);

        /* JADX INFO: renamed from: d */
        void mo4977d();

        void onReleased();
    }

    /* JADX INFO: renamed from: K3.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f10468a;

        /* JADX INFO: renamed from: b */
        public final boolean f10469b;

        public b(int i10, boolean z10) {
            super(C1357c.m2282a(i10, "AudioOutput write failed: "));
            this.f10469b = z10;
            this.f10468a = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo5027a(AudioDeviceInfo audioDeviceInfo);

    /* JADX INFO: renamed from: b */
    void mo5028b(C25704E c25704e);

    /* JADX INFO: renamed from: c */
    boolean mo5029c();

    /* JADX INFO: renamed from: d */
    void mo5030d();

    /* JADX INFO: renamed from: f */
    void mo5032f(int i10, int i11);

    /* JADX INFO: renamed from: g */
    boolean mo5033g();

    int getAudioSessionId();

    C25704E getPlaybackParameters();

    long getPositionUs();

    int getSampleRate();

    /* JADX INFO: renamed from: h */
    boolean mo5034h(long j10, int i10, ByteBuffer byteBuffer) throws b;

    /* JADX INFO: renamed from: i */
    long mo5035i();

    void pause();

    void play();

    void release();

    void setVolume(float f10);

    void stop();

    /* JADX INFO: renamed from: e */
    default void mo5031e(C2478R0 c2478r0) {
    }
}
