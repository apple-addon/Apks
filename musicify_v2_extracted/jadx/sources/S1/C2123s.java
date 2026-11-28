package S1;

import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: renamed from: S1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2123s implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.n f19079b;

    /* JADX INFO: renamed from: S1.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19080a = new a(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(y0.a aVar) {
            return Unit.f62964a;
        }
    }

    public C2123s(L l, O1.n nVar) {
        this.f19078a = l;
        this.f19079b = nVar;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        this.f19078a.setParentLayoutDirection(this.f19079b);
        return interfaceC5440d0.G0(0, 0, p042bi.y.f36259a, a.f19080a);
    }
}
