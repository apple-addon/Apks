package p003A3;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;
import p987z3.C25727f;

/* JADX INFO: renamed from: A3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0053h {

    /* JADX INFO: renamed from: a */
    public final int f144a;

    /* JADX INFO: renamed from: b */
    public final C0049d f145b;

    /* JADX INFO: renamed from: c */
    public final Handler f146c;

    /* JADX INFO: renamed from: d */
    public final C25727f f147d;

    /* JADX INFO: renamed from: e */
    public final boolean f148e;

    /* JADX INFO: renamed from: f */
    public final AudioFocusRequest f149f;

    /* JADX INFO: renamed from: A3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f150a;

        /* JADX INFO: renamed from: b */
        public C25727f f151b;

        /* JADX INFO: renamed from: c */
        public boolean f152c;

        /* JADX INFO: renamed from: d */
        public boolean f153d;
    }

    public C0053h(int i10, C0049d c0049d, Handler handler, C25727f c25727f, boolean z10, boolean z11) {
        this.f144a = i10;
        this.f146c = handler;
        this.f147d = c25727f;
        this.f148e = z10;
        this.f145b = c0049d;
        this.f149f = new AudioFocusRequest.Builder(i10).setAudioAttributes(c25727f.m32130c()).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(c0049d, handler).setAcceptsDelayedFocusGain(z11).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0053h)) {
            return false;
        }
        C0053h c0053h = (C0053h) obj;
        return this.f144a == c0053h.f144a && this.f148e == c0053h.f148e && equals(c0053h.f145b) && Objects.equals(this.f146c, c0053h.f146c) && Objects.equals(this.f147d, c0053h.f147d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f144a), this.f145b, this.f146c, this.f147d, Boolean.valueOf(this.f148e));
    }
}
