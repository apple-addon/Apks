package O;

import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13884a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13887d;

    public /* synthetic */ T0(List list, p202ja.E0 e10, O0.i iVar, int i10) {
        this.f13885b = list;
        this.f13886c = e10;
        this.f13887d = iVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13884a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                kotlin.jvm.internal.C c10 = (kotlin.jvm.internal.C) this.f13885b;
                float f10 = fFloatValue - c10.f62966a;
                m1 m1Var = (m1) this.f13886c;
                c10.f62966a += m1Var.d(m1Var.g(((B0) this.f13887d).a(m1Var.h(m1Var.d(f10)))));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p263mc.L.b((List) this.f13885b, (p202ja.E0) this.f13886c, (O0.i) this.f13887d, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ T0(kotlin.jvm.internal.C c10, m1 m1Var, B0 b10) {
        this.f13885b = c10;
        this.f13886c = m1Var;
        this.f13887d = b10;
    }
}
