package p003A3;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.C9201d;
import p413Tf.C6477s;
import p413Tf.InterfaceC6476r;
import p987z3.C25727f;

/* JADX INFO: renamed from: A3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0052g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6476r<AudioManager> f136a;

    /* JADX INFO: renamed from: b */
    public final Handler f137b;

    /* JADX INFO: renamed from: c */
    public C9201d f138c;

    /* JADX INFO: renamed from: d */
    public C25727f f139d;

    /* JADX INFO: renamed from: f */
    public int f141f;

    /* JADX INFO: renamed from: h */
    public C0053h f143h;

    /* JADX INFO: renamed from: g */
    public float f142g = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f140e = 0;

    public C0052g(final Context context, Looper looper, C9201d c9201d) {
        this.f136a = C6477s.m8705a(new InterfaceC6476r() { // from class: A3.e
            @Override // p413Tf.InterfaceC6476r
            public final Object get() {
                return C0055j.m141a(context);
            }
        });
        this.f138c = c9201d;
        this.f137b = new Handler(looper);
    }

    /* JADX INFO: renamed from: a */
    public final void m137a() {
        int i10 = this.f140e;
        if (i10 == 1 || i10 == 0 || this.f143h == null) {
            return;
        }
        AudioManager audioManager = this.f136a.get();
        AudioFocusRequest audioFocusRequest = this.f143h.f149f;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    /* JADX INFO: renamed from: b */
    public final void m138b(int i10) {
        C9201d c9201d = this.f138c;
        if (c9201d != null) {
            c9201d.f32269h.obtainMessage(33, i10, 0).m920b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m139c(int i10) {
        if (this.f140e == i10) {
            return;
        }
        this.f140e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f142g == f10) {
            return;
        }
        this.f142g = f10;
        C9201d c9201d = this.f138c;
        if (c9201d != null) {
            c9201d.f32269h.sendEmptyMessage(34);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [A3.d] */
    /* JADX INFO: renamed from: d */
    public final int m140d(int i10, boolean z10) {
        int i11;
        C0053h.a aVar;
        boolean z11 = false;
        if (i10 == 1 || (i11 = this.f141f) != 1) {
            m137a();
            m139c(0);
            return 1;
        }
        if (!z10) {
            int i12 = this.f140e;
            if (i12 == 1) {
                return -1;
            }
            if (i12 == 3) {
                return 0;
            }
        } else if (this.f140e != 2) {
            C0053h c0053h = this.f143h;
            if (c0053h == null) {
                if (c0053h == null) {
                    aVar = new C0053h.a();
                    aVar.f151b = C25727f.f88664i;
                    aVar.f150a = i11;
                } else {
                    C0053h.a aVar2 = new C0053h.a();
                    aVar2.f150a = c0053h.f144a;
                    aVar2.f151b = c0053h.f147d;
                    aVar2.f152c = c0053h.f148e;
                    aVar = aVar2;
                }
                C25727f c25727f = this.f139d;
                if (c25727f != null && c25727f.f88672a == 1) {
                    z11 = true;
                }
                c25727f.getClass();
                aVar.f151b = c25727f;
                aVar.f152c = z11;
                aVar.f153d = true;
                ?? r10 = new AudioManager.OnAudioFocusChangeListener() { // from class: A3.d
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i13) {
                        C0052g c0052g = this.f133a;
                        c0052g.getClass();
                        if (i13 == -3 || i13 == -2) {
                            if (i13 != -2) {
                                C25727f c25727f2 = c0052g.f139d;
                                if (!(c25727f2 != null && c25727f2.f88672a == 1)) {
                                    c0052g.m139c(4);
                                    return;
                                }
                            }
                            c0052g.m138b(0);
                            c0052g.m139c(3);
                            return;
                        }
                        if (i13 == -1) {
                            c0052g.m138b(-1);
                            c0052g.m137a();
                            c0052g.m139c(1);
                        } else if (i13 != 1) {
                            C0051f.m134f(i13, "Unknown focus change type: ");
                        } else {
                            c0052g.m139c(2);
                            c0052g.m138b(1);
                        }
                    }
                };
                Handler handler = this.f137b;
                handler.getClass();
                this.f143h = new C0053h(aVar.f150a, r10, handler, aVar.f151b, aVar.f152c, aVar.f153d);
            }
            AudioManager audioManager = this.f136a.get();
            AudioFocusRequest audioFocusRequest = this.f143h.f149f;
            audioFocusRequest.getClass();
            int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
            if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                m139c(2);
                return 1;
            }
            m139c(1);
            return -1;
        }
        return 1;
    }
}
