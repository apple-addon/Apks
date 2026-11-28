package p057cb;

import K1.f;
import kotlin.jvm.internal.l;
import p079db.a;
import p252m1.InterfaceC5472u;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36809a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36809a) {
            case 0:
                ((Integer) obj).intValue();
                a item = (a) obj2;
                l.g(item, "item");
                return "pl_" + item.f56685a;
            case 1:
                return Integer.valueOf(((InterfaceC5472u) obj).f(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((f.c) obj2).f9873a);
        }
    }
}
