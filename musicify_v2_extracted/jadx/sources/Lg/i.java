package Lg;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Ig.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11756a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11757b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ig.c f11758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f11759d;

    public i(f fVar) {
        this.f11759d = fVar;
    }

    @Override // Ig.g
    public final Ig.g f(String str) throws IOException {
        if (this.f11756a) {
            throw new Ig.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f11756a = true;
        this.f11759d.i(this.f11758c, str, this.f11757b);
        return this;
    }

    @Override // Ig.g
    public final Ig.g g(boolean z10) throws IOException {
        if (this.f11756a) {
            throw new Ig.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f11756a = true;
        this.f11759d.g(this.f11758c, z10 ? 1 : 0, this.f11757b);
        return this;
    }
}
