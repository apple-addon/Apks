package E7;

import Nj.C1699g;
import Nj.J0;
import Qj.k0;
import Qj.o0;
import Qj.q0;
import com.apple.android.music.library3.Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F7.y f3246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F7.r f3247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f3248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0 f3249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J0 f3250f;

    public r(p413u3.a aVar, F7.y yVar, F7.r rVar) {
        this.f3245a = aVar;
        this.f3246b = yVar;
        this.f3247c = rVar;
        o0 o0VarB = q0.b(1, 1, null, 4);
        this.f3248d = o0VarB;
        this.f3249e = Q0.e(o0VarB);
    }

    public final J0 a() {
        J0 j10 = this.f3250f;
        if (j10 != null) {
            j10.a(null);
        }
        J0 j0C = C1699g.c(this.f3245a, null, null, new p(this, null), 3);
        this.f3250f = j0C;
        return j0C;
    }
}
