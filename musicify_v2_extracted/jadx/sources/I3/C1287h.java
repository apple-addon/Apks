package I3;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: renamed from: I3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1287h implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0 f7077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.d f7078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.media3.exoplayer.j f7079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f7080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7081e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7082f;

    public C1287h(androidx.media3.exoplayer.d dVar, C3.Q q2) {
        this.f7078b = dVar;
        this.f7077a = new B0(q2);
    }

    public final void a(androidx.media3.exoplayer.j jVar) throws C1290k {
        c0 c0Var;
        c0 mediaClock = jVar.getMediaClock();
        if (mediaClock == null || mediaClock == (c0Var = this.f7080d)) {
            return;
        }
        if (c0Var != null) {
            throw new C1290k(2, new IllegalStateException("Multiple renderer media clocks enabled."), ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        this.f7080d = mediaClock;
        this.f7079c = jVar;
        ((K3.Q) mediaClock).b(this.f7077a.f6974e);
    }

    @Override // I3.c0
    public final void b(p509z3.E e10) {
        c0 c0Var = this.f7080d;
        if (c0Var != null) {
            c0Var.b(e10);
            e10 = this.f7080d.getPlaybackParameters();
        }
        this.f7077a.b(e10);
    }

    @Override // I3.c0
    public final boolean g() {
        if (this.f7081e) {
            this.f7077a.getClass();
            return false;
        }
        c0 c0Var = this.f7080d;
        c0Var.getClass();
        return c0Var.g();
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
        c0 c0Var = this.f7080d;
        return c0Var != null ? c0Var.getPlaybackParameters() : this.f7077a.f6974e;
    }

    @Override // I3.c0
    public final long getPositionUs() {
        if (this.f7081e) {
            return this.f7077a.getPositionUs();
        }
        c0 c0Var = this.f7080d;
        c0Var.getClass();
        return c0Var.getPositionUs();
    }
}
