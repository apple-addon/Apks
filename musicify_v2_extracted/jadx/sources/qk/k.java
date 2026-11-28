package qk;

import java.io.IOException;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C6716f f74580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f74581h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, f fVar, int i10, C6716f c6716f, int i11, boolean z10) {
        super(str, true);
        this.f74578e = fVar;
        this.f74579f = i10;
        this.f74580g = c6716f;
        this.f74581h = i11;
    }

    @Override // mk.a
    public final long a() {
        try {
            u uVar = this.f74578e.l;
            C6716f c6716f = this.f74580g;
            int i10 = this.f74581h;
            uVar.getClass();
            c6716f.C(i10);
            this.f74578e.f74538Y.k(this.f74579f, b.CANCEL);
            synchronized (this.f74578e) {
                this.f74578e.f74541a0.remove(Integer.valueOf(this.f74579f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
