package androidx.media3.exoplayer.drm;

import java.util.UUID;
import p154H3.InterfaceC1886b;
import p987z3.C25732k;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9216o implements InterfaceC9207f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9207f.a f32425a;

    public C9216o(InterfaceC9207f.a aVar) {
        this.f32425a = aVar;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: a */
    public final UUID mo12959a() {
        return C25732k.f88694b;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: b */
    public final InterfaceC1886b mo12960b() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: e */
    public final boolean mo12963e(String str) {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final InterfaceC9207f.a getError() {
        return this.f32425a;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final int getState() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: c */
    public final void mo12961c(InterfaceC9211j.a aVar) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: d */
    public final void mo12962d(InterfaceC9211j.a aVar) {
    }
}
