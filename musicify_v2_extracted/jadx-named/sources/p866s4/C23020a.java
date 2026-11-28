package p866s4;

import p521Z3.C8195i;

/* JADX INFO: renamed from: s4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23020a extends C8195i implements InterfaceC23025f {

    /* JADX INFO: renamed from: i */
    public final long f76908i;

    /* JADX INFO: renamed from: j */
    public final int f76909j;

    /* JADX INFO: renamed from: k */
    public final int f76910k;

    /* JADX INFO: renamed from: l */
    public final boolean f76911l;

    /* JADX INFO: renamed from: m */
    public final long f76912m;

    public C23020a(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        super(j10, j11, i10, i11, z10, z11);
        this.f76908i = j11;
        this.f76909j = i10;
        this.f76910k = i11;
        this.f76911l = z10;
        this.f76912m = j10 == -1 ? -1L : j10;
    }

    @Override // p866s4.InterfaceC23025f
    /* JADX INFO: renamed from: b */
    public final int mo29351b() {
        return this.f76909j;
    }

    @Override // p866s4.InterfaceC23025f
    public final long getDataEndPosition() {
        return this.f76912m;
    }

    @Override // p866s4.InterfaceC23025f
    public final long getTimeUs(long j10) {
        return (Math.max(0L, j10 - this.f28479b) * 8000000) / ((long) this.f28482e);
    }
}
