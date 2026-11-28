package p192j0;

import O0.i;
import kotlin.Unit;
import p173i1.J;
import p291o1.C5582q;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5582q f59969a;

    static {
        float f10 = 40;
        float f11 = 10;
        f59969a = new C5582q(f11, f10, f11, f10);
    }

    public static final i a(i iVar, boolean z10, boolean z11, a<Unit> aVar) {
        if (!z10 || !d.f59979a) {
            return iVar;
        }
        if (z11) {
            iVar = iVar.d1(new J(f59969a));
        }
        return iVar.d1(new a(aVar));
    }
}
