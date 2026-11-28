package qk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f74575g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, f fVar, int i10, int i11) {
        super(str, true);
        this.f74573e = fVar;
        this.f74574f = i10;
        this.f74575g = i11;
    }

    @Override // mk.a
    public final long a() {
        int i10 = this.f74574f;
        int i11 = this.f74575g;
        f fVar = this.f74573e;
        fVar.getClass();
        try {
            fVar.f74538Y.j(i10, i11, true);
            return -1L;
        } catch (IOException e10) {
            fVar.b(e10);
            return -1L;
        }
    }
}
