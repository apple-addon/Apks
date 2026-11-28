package A3;

import Tf.r;
import Tf.s;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<AudioManager> f175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.media3.exoplayer.d f177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C7043f f178d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f180f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f182h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f181g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f179e = 0;

    public g(final Context context, Looper looper, androidx.media3.exoplayer.d dVar) {
        this.f175a = s.a(new r() { // from class: A3.e
            @Override // Tf.r
            public final Object get() {
                return j.a(context);
            }
        });
        this.f177c = dVar;
        this.f176b = new Handler(looper);
    }

    public final void a() {
        int i10 = this.f179e;
        if (i10 == 1 || i10 == 0 || this.f182h == null) {
            return;
        }
        AudioManager audioManager = this.f175a.get();
        AudioFocusRequest audioFocusRequest = this.f182h.f188f;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    public final void b(int i10) {
        androidx.media3.exoplayer.d dVar = this.f177c;
        if (dVar != null) {
            dVar.f31798h.obtainMessage(33, i10, 0).b();
        }
    }

    public final void c(int i10) {
        if (this.f179e == i10) {
            return;
        }
        this.f179e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f181g == f10) {
            return;
        }
        this.f181g = f10;
        androidx.media3.exoplayer.d dVar = this.f177c;
        if (dVar != null) {
            dVar.f31798h.sendEmptyMessage(34);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [A3.d] */
    public final int d(int i10, boolean z10) {
        int i11;
        h.a aVar;
        boolean z11 = false;
        if (i10 == 1 || (i11 = this.f180f) != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z10) {
            int i12 = this.f179e;
            if (i12 == 1) {
                return -1;
            }
            if (i12 == 3) {
                return 0;
            }
        } else if (this.f179e != 2) {
            h hVar = this.f182h;
            if (hVar == null) {
                if (hVar == null) {
                    aVar = new h.a();
                    aVar.f190b = C7043f.f86736i;
                    aVar.f189a = i11;
                } else {
                    h.a aVar2 = new h.a();
                    aVar2.f189a = hVar.f183a;
                    aVar2.f190b = hVar.f186d;
                    aVar2.f191c = hVar.f187e;
                    aVar = aVar2;
                }
                C7043f c7043f = this.f178d;
                if (c7043f != null && c7043f.f86743a == 1) {
                    z11 = true;
                }
                c7043f.getClass();
                aVar.f190b = c7043f;
                aVar.f191c = z11;
                aVar.f192d = true;
                ?? r10 = new AudioManager.OnAudioFocusChangeListener() { // from class: A3.d
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i13) {
                        g gVar = this.f172a;
                        gVar.getClass();
                        if (i13 == -3 || i13 == -2) {
                            if (i13 != -2) {
                                C7043f c7043f2 = gVar.f178d;
                                if (!(c7043f2 != null && c7043f2.f86743a == 1)) {
                                    gVar.c(4);
                                    return;
                                }
                            }
                            gVar.b(0);
                            gVar.c(3);
                            return;
                        }
                        if (i13 == -1) {
                            gVar.b(-1);
                            gVar.a();
                            gVar.c(1);
                        } else if (i13 != 1) {
                            f.f(i13, "Unknown focus change type: ");
                        } else {
                            gVar.c(2);
                            gVar.b(1);
                        }
                    }
                };
                Handler handler = this.f176b;
                handler.getClass();
                this.f182h = new h(aVar.f189a, r10, handler, aVar.f190b, aVar.f191c, aVar.f192d);
            }
            AudioManager audioManager = this.f175a.get();
            AudioFocusRequest audioFocusRequest = this.f182h.f188f;
            audioFocusRequest.getClass();
            int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
            if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
