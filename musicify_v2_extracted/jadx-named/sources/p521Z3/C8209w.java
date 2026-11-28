package p521Z3;

/* JADX INFO: renamed from: Z3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8209w implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8176F f28535a;

    public C8209w(InterfaceC8176F interfaceC8176F) {
        this.f28535a = interfaceC8176F;
    }

    @Override // p521Z3.InterfaceC8176F
    /* JADX INFO: renamed from: a */
    public final boolean mo10696a() {
        return this.f28535a.mo10696a();
    }

    @Override // p521Z3.InterfaceC8176F
    public long getDurationUs() {
        return this.f28535a.getDurationUs();
    }

    @Override // p521Z3.InterfaceC8176F
    public InterfaceC8176F.a getSeekPoints(long j10) {
        return this.f28535a.getSeekPoints(j10);
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return this.f28535a.isSeekable();
    }
}
