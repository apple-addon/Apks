package p418U;

import androidx.fragment.app.ActivityC9033t;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p347Qb.C4777a;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p985z1.C25671b0;

/* JADX INFO: renamed from: U.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6538x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21993a;

    public /* synthetic */ C6538x(int i10) {
        this.f21993a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f21993a) {
            case 0:
                return Unit.f64582a;
            case 1:
                C19981l.m26525g((ActivityC9033t) obj, "it");
                C4777a.f15977a.getClass();
                return Boolean.valueOf(C4777a.m7054h());
            case 2:
                C20585d it = (C20585d) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f66782g);
            default:
                String str = obj != null ? (String) obj : null;
                C19981l.m26522d(str);
                return new C25671b0(str);
        }
    }
}
