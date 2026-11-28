package Sb;

import Nj.C1699g;
import O.C1768p;
import com.apple.android.music.ui.modal.C4134y0;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2303v4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20516d;

    public /* synthetic */ C2303v4(Object obj, Object obj2, Object obj3, int i10) {
        this.f20513a = i10;
        this.f20514b = obj;
        this.f20515c = obj2;
        this.f20516d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f20513a) {
            case 0:
                C1699g.c((Nj.G) this.f20514b, null, null, new C2310w4((C1768p) this.f20516d, null), 3);
                p308oi.a<Unit> aVar = ((C2241m4) this.f20515c).f20317b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                ((p308oi.l) this.f20516d).invoke(new com.apple.android.music.ui.modal.O0(p042bi.x.f36258a, new C4134y0((ArrayList) this.f20514b), (O0.i) null, (com.apple.android.music.ui.modal.b1) this.f20515c, 20));
                break;
        }
        return Unit.f62964a;
    }
}
