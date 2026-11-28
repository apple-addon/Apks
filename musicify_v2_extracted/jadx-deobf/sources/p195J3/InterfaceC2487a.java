package p195J3;

import android.os.Looper;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import p048C4.C0558f;
import p174I3.C2214e;
import p174I3.C2216f;
import p360R3.InterfaceC4999v;
import p360R3.InterfaceC5003z;
import p434Uf.C6809l0;
import p441V3.InterfaceC7030d;
import p987z3.C25739r;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2487a extends InterfaceC25705F.c, InterfaceC5003z, InterfaceC7030d.a, InterfaceC9211j {
    /* JADX INFO: renamed from: A */
    void mo3882A(int i10, int i11, boolean z10);

    /* JADX INFO: renamed from: B */
    void mo3883B(Exception exc);

    /* JADX INFO: renamed from: C */
    void mo3884C(int i10, long j10, long j11);

    /* JADX INFO: renamed from: a */
    void mo3891a(C2214e c2214e);

    /* JADX INFO: renamed from: b */
    void mo3892b(String str);

    /* JADX INFO: renamed from: c */
    void mo3893c(C9200c c9200c, Looper looper);

    /* JADX INFO: renamed from: d */
    void mo3894d(C2473O0 c2473o0);

    /* JADX INFO: renamed from: e */
    void mo3895e();

    /* JADX INFO: renamed from: f */
    void mo3896f(String str);

    /* JADX INFO: renamed from: g */
    void mo3897g(C2214e c2214e);

    /* JADX INFO: renamed from: h */
    void mo3898h(C25739r c25739r, C2216f c2216f);

    /* JADX INFO: renamed from: k */
    void mo3901k(C6809l0 c6809l0, InterfaceC4999v.b bVar);

    /* JADX INFO: renamed from: n */
    void mo3904n(Exception exc);

    /* JADX INFO: renamed from: o */
    void mo3905o(long j10);

    void onAudioDecoderInitialized(String str, long j10, long j11);

    void onDroppedFrames(int i10, long j10);

    void onVideoDecoderInitialized(String str, long j10, long j11);

    /* JADX INFO: renamed from: p */
    void mo3906p(C0558f c0558f);

    /* JADX INFO: renamed from: q */
    void mo3907q(Exception exc);

    /* JADX INFO: renamed from: r */
    void mo3908r(C2214e c2214e);

    void release();

    /* JADX INFO: renamed from: s */
    void mo3909s(long j10, Object obj);

    /* JADX INFO: renamed from: t */
    void mo3910t(int i10);

    /* JADX INFO: renamed from: v */
    void mo3912v(C0558f c0558f);

    /* JADX INFO: renamed from: w */
    void mo3913w(int i10, long j10);

    /* JADX INFO: renamed from: x */
    void mo3914x(C2214e c2214e);

    /* JADX INFO: renamed from: z */
    void mo3916z(C25739r c25739r, C2216f c2216f);
}
