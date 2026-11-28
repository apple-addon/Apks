package N5;

import M5.C1643c;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13043a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13047e;

    public /* synthetic */ h0(androidx.work.c cVar, boolean z10, String str, j0 j0Var) {
        this.f13045c = cVar;
        this.f13044b = z10;
        this.f13046d = str;
        this.f13047e = j0Var;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String str;
        switch (this.f13043a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof d0) {
                    ((androidx.work.c) this.f13045c).stop(((d0) th2).f13026a);
                }
                if (this.f13044b && (str = (String) this.f13046d) != null) {
                    j0 j0Var = (j0) this.f13047e;
                    C1643c c1643c = j0Var.f13056f.f34061m;
                    int iHashCode = j0Var.f13051a.hashCode();
                    c1643c.getClass();
                    p415u5.a.c(iHashCode, str);
                }
                return Unit.f62964a;
            default:
                return new C6461n4(this.f13044b, (p308oi.a) this.f13045c, (p308oi.a) this.f13046d, (EnumC6468o4) obj, (p308oi.l) this.f13047e);
        }
    }

    public /* synthetic */ h0(boolean z10, p308oi.a aVar, p308oi.a aVar2, p308oi.l lVar) {
        this.f13044b = z10;
        this.f13045c = aVar;
        this.f13046d = aVar2;
        this.f13047e = lVar;
    }
}
