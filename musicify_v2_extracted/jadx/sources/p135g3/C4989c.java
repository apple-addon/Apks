package p135g3;

import K1.a;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: g3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4989c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58557a;

    public /* synthetic */ C4989c(int i10) {
        this.f58557a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58557a) {
            case 0:
                ((n) obj).f58573e = (C4987a) obj2;
                return Unit.f62964a;
            case 1:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                return Float.valueOf(((a) obj2).f9856a);
        }
    }
}
