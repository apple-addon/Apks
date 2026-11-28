package Y5;

import Qj.y0;
import Qj.z0;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.M;
import p252m1.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p198j6.h, M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f26751a = z0.a(new O1.a(w.f26787a));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f26752a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p252m1.y0 y0Var) {
            super(1);
            this.f26752a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            aVar.h(this.f26752a, 0, 0, 0.0f);
            return Unit.f62964a;
        }
    }

    @Override // p198j6.h
    public final Object a(X5.k kVar) {
        return Q0.v(new i(this.f26751a), kVar);
    }

    @Override // p252m1.M
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        O1.a aVar = new O1.a(j10);
        y0 y0Var = this.f26751a;
        y0Var.getClass();
        y0Var.j(null, aVar);
        p252m1.y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new a(y0VarZ));
    }
}
