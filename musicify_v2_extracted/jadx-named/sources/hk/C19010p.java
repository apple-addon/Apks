package hk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19010p extends C19009o {

    /* JADX INFO: renamed from: c */
    public final boolean f60929c;

    public C19010p(C18975H c18975h, boolean z10) {
        super(c18975h);
        this.f60929c = z10;
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: j */
    public final void mo25244j(String value) {
        C19981l.m26525g(value, "value");
        if (this.f60929c) {
            super.mo25244j(value);
        } else {
            m25242h(value);
        }
    }
}
