package p249Lg;

import java.io.IOException;
import p187Ig.C2397b;
import p187Ig.C2398c;
import p187Ig.InterfaceC2402g;

/* JADX INFO: renamed from: Lg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3541i implements InterfaceC2402g {

    /* JADX INFO: renamed from: a */
    public boolean f11892a = false;

    /* JADX INFO: renamed from: b */
    public boolean f11893b = false;

    /* JADX INFO: renamed from: c */
    public C2398c f11894c;

    /* JADX INFO: renamed from: d */
    public final C3538f f11895d;

    public C3541i(C3538f c3538f) {
        this.f11895d = c3538f;
    }

    @Override // p187Ig.InterfaceC2402g
    /* JADX INFO: renamed from: f */
    public final InterfaceC2402g mo3777f(String str) throws IOException {
        if (this.f11892a) {
            throw new C2397b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f11892a = true;
        this.f11895d.m5467i(this.f11894c, str, this.f11893b);
        return this;
    }

    @Override // p187Ig.InterfaceC2402g
    /* JADX INFO: renamed from: g */
    public final InterfaceC2402g mo3778g(boolean z10) throws IOException {
        if (this.f11892a) {
            throw new C2397b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f11892a = true;
        this.f11895d.m5465g(this.f11894c, z10 ? 1 : 0, this.f11893b);
        return this;
    }
}
