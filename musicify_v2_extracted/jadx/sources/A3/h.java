package A3;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C7043f f186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AudioFocusRequest f188f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C7043f f190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f192d;
    }

    public h(int i10, d dVar, Handler handler, C7043f c7043f, boolean z10, boolean z11) {
        this.f183a = i10;
        this.f185c = handler;
        this.f186d = c7043f;
        this.f187e = z10;
        this.f184b = dVar;
        this.f188f = new AudioFocusRequest.Builder(i10).setAudioAttributes(c7043f.c()).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(dVar, handler).setAcceptsDelayedFocusGain(z11).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f183a == hVar.f183a && this.f187e == hVar.f187e && equals(hVar.f184b) && Objects.equals(this.f185c, hVar.f185c) && Objects.equals(this.f186d, hVar.f186d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f183a), this.f184b, this.f185c, this.f186d, Boolean.valueOf(this.f187e));
    }
}
