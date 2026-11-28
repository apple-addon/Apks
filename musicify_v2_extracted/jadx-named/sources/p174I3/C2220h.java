package p174I3;

import androidx.media3.exoplayer.C9201d;
import androidx.media3.exoplayer.InterfaceC9234j;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import p047C3.C0503Q;
import p216K3.C3169Q;
import p987z3.C25704E;

/* JADX INFO: renamed from: I3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2220h implements InterfaceC2211c0 {

    /* JADX INFO: renamed from: a */
    public final C2182B0 f7148a;

    /* JADX INFO: renamed from: b */
    public final C9201d f7149b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9234j f7150c;

    /* JADX INFO: renamed from: d */
    public InterfaceC2211c0 f7151d;

    /* JADX INFO: renamed from: e */
    public boolean f7152e = true;

    /* JADX INFO: renamed from: f */
    public boolean f7153f;

    public C2220h(C9201d c9201d, C0503Q c0503q) {
        this.f7149b = c9201d;
        this.f7148a = new C2182B0(c0503q);
    }

    /* JADX INFO: renamed from: a */
    public final void m3596a(InterfaceC9234j interfaceC9234j) throws C2226k {
        InterfaceC2211c0 interfaceC2211c0;
        InterfaceC2211c0 mediaClock = interfaceC9234j.getMediaClock();
        if (mediaClock == null || mediaClock == (interfaceC2211c0 = this.f7151d)) {
            return;
        }
        if (interfaceC2211c0 != null) {
            throw new C2226k(2, new IllegalStateException("Multiple renderer media clocks enabled."), ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        this.f7151d = mediaClock;
        this.f7150c = interfaceC9234j;
        ((C3169Q) mediaClock).mo3557b(this.f7148a.f7042e);
    }

    @Override // p174I3.InterfaceC2211c0
    /* JADX INFO: renamed from: b */
    public final void mo3557b(C25704E c25704e) {
        InterfaceC2211c0 interfaceC2211c0 = this.f7151d;
        if (interfaceC2211c0 != null) {
            interfaceC2211c0.mo3557b(c25704e);
            c25704e = this.f7151d.getPlaybackParameters();
        }
        this.f7148a.mo3557b(c25704e);
    }

    @Override // p174I3.InterfaceC2211c0
    /* JADX INFO: renamed from: g */
    public final boolean mo3576g() {
        if (this.f7152e) {
            this.f7148a.getClass();
            return false;
        }
        InterfaceC2211c0 interfaceC2211c0 = this.f7151d;
        interfaceC2211c0.getClass();
        return interfaceC2211c0.mo3576g();
    }

    @Override // p174I3.InterfaceC2211c0
    public final C25704E getPlaybackParameters() {
        InterfaceC2211c0 interfaceC2211c0 = this.f7151d;
        return interfaceC2211c0 != null ? interfaceC2211c0.getPlaybackParameters() : this.f7148a.f7042e;
    }

    @Override // p174I3.InterfaceC2211c0
    public final long getPositionUs() {
        if (this.f7152e) {
            return this.f7148a.getPositionUs();
        }
        InterfaceC2211c0 interfaceC2211c0 = this.f7151d;
        interfaceC2211c0.getClass();
        return interfaceC2211c0.getPositionUs();
    }
}
