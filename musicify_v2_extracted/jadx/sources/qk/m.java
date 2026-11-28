package qk;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f74587g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, f fVar, int i10, List list) {
        super(str, true);
        this.f74585e = fVar;
        this.f74586f = i10;
        this.f74587g = list;
    }

    @Override // mk.a
    public final long a() {
        this.f74585e.l.getClass();
        try {
            this.f74585e.f74538Y.k(this.f74586f, b.CANCEL);
            synchronized (this.f74585e) {
                this.f74585e.f74541a0.remove(Integer.valueOf(this.f74586f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
