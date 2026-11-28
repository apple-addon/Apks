package qk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, f fVar) {
        super(str, true);
        this.f74590e = fVar;
    }

    @Override // mk.a
    public final long a() {
        f fVar = this.f74590e;
        fVar.getClass();
        try {
            fVar.f74538Y.j(2, 0, false);
            return -1L;
        } catch (IOException e10) {
            fVar.b(e10);
            return -1L;
        }
    }
}
