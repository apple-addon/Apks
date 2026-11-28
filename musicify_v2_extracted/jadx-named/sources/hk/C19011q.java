package hk;

/* JADX INFO: renamed from: hk.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19011q extends C19009o {

    /* JADX INFO: renamed from: c */
    public final boolean f60930c;

    public C19011q(C18975H c18975h, boolean z10) {
        super(c18975h);
        this.f60930c = z10;
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: d */
    public final void mo25238d(byte b10) {
        if (this.f60930c) {
            mo25244j(String.valueOf(b10 & 255));
        } else {
            m25242h(String.valueOf(b10 & 255));
        }
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: f */
    public final void mo25240f(int i10) {
        boolean z10 = this.f60930c;
        String unsignedString = Integer.toUnsignedString(i10);
        if (z10) {
            mo25244j(unsignedString);
        } else {
            m25242h(unsignedString);
        }
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: g */
    public final void mo25241g(long j10) {
        boolean z10 = this.f60930c;
        String unsignedString = Long.toUnsignedString(j10);
        if (z10) {
            mo25244j(unsignedString);
        } else {
            m25242h(unsignedString);
        }
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: i */
    public final void mo25243i(short s10) {
        if (this.f60930c) {
            mo25244j(String.valueOf(s10 & 65535));
        } else {
            m25242h(String.valueOf(s10 & 65535));
        }
    }
}
