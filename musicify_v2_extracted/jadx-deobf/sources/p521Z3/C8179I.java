package p521Z3;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: Z3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8179I implements InterfaceC8176F {
    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return C16311C.TIME_UNSET;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        C8177G c8177g = new C8177G(j10, 0L);
        return new InterfaceC8176F.a(c8177g, c8177g);
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }
}
