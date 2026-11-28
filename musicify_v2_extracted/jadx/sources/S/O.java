package S;

import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18640b;

    public /* synthetic */ O(p200j8.C c10, int i10) {
        this.f18639a = 2;
        this.f18640b = c10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18639a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((H0.h) this.f18640b).invoke(C2055d0.f18729a, interfaceC6988n, 6);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            case 1:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                ((Integer) obj2).getClass();
                interfaceC6988n2.P(666084174);
                String str = ((p090e0.d) this.f18640b).f57067b;
                interfaceC6988n2.J();
                return str;
            case 2:
                ((Integer) obj2).getClass();
                p221k8.A1.a((p200j8.C) this.f18640b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.g((Bag) obj, "<unused var>");
                ((p455w9.Q) this.f18640b).G0();
                return Unit.f62964a;
        }
    }

    public /* synthetic */ O(Object obj, int i10) {
        this.f18639a = i10;
        this.f18640b = obj;
    }
}
