package p216K3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: K3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3197v {

    /* JADX INFO: renamed from: a */
    public final a f10544a;

    /* JADX INFO: renamed from: b */
    public final int f10545b;

    /* JADX INFO: renamed from: c */
    public final C3199x.c f10546c;

    /* JADX INFO: renamed from: d */
    public int f10547d;

    /* JADX INFO: renamed from: e */
    public long f10548e;

    /* JADX INFO: renamed from: f */
    public long f10549f;

    /* JADX INFO: renamed from: g */
    public long f10550g;

    /* JADX INFO: renamed from: h */
    public long f10551h;

    /* JADX INFO: renamed from: i */
    public long f10552i;

    /* JADX INFO: renamed from: K3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AudioTrack f10553a;

        /* JADX INFO: renamed from: b */
        public final AudioTimestamp f10554b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        public long f10555c;

        /* JADX INFO: renamed from: d */
        public long f10556d;

        /* JADX INFO: renamed from: e */
        public long f10557e;

        /* JADX INFO: renamed from: f */
        public boolean f10558f;

        /* JADX INFO: renamed from: g */
        public long f10559g;

        public a(AudioTrack audioTrack) {
            this.f10553a = audioTrack;
        }
    }

    public C3197v(AudioTrack audioTrack, C3199x.c cVar) {
        this.f10544a = new a(audioTrack);
        this.f10545b = audioTrack.getSampleRate();
        this.f10546c = cVar;
        m5039a(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m5039a(int i10) {
        this.f10547d = i10;
        if (i10 == 0) {
            this.f10550g = 0L;
            this.f10551h = -1L;
            this.f10552i = C16311C.TIME_UNSET;
            this.f10548e = System.nanoTime() / 1000;
            this.f10549f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f10549f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f10549f = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f10549f = 500000L;
        }
    }
}
