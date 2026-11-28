package K3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: renamed from: K3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1618v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1620x.c f10427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10433i;

    /* JADX INFO: renamed from: K3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioTrack f10434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AudioTimestamp f10435b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f10436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f10437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f10438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f10439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f10440g;

        public a(AudioTrack audioTrack) {
            this.f10434a = audioTrack;
        }
    }

    public C1618v(AudioTrack audioTrack, C1620x.c cVar) {
        this.f10425a = new a(audioTrack);
        this.f10426b = audioTrack.getSampleRate();
        this.f10427c = cVar;
        a(0);
    }

    public final void a(int i10) {
        this.f10428d = i10;
        if (i10 == 0) {
            this.f10431g = 0L;
            this.f10432h = -1L;
            this.f10433i = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f10429e = System.nanoTime() / 1000;
            this.f10430f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f10430f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f10430f = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f10430f = 500000L;
        }
    }
}
