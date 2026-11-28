package qk;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f74584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, f fVar, int i10, List list, boolean z10) {
        super(str, true);
        this.f74582e = fVar;
        this.f74583f = i10;
        this.f74584g = list;
    }

    @Override // mk.a
    public final long a() {
        this.f74582e.l.getClass();
        try {
            this.f74582e.f74538Y.k(this.f74583f, b.CANCEL);
            synchronized (this.f74582e) {
                this.f74582e.f74541a0.remove(Integer.valueOf(this.f74583f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
