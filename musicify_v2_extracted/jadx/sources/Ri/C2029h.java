package Ri;

import Ui.InterfaceC2501b;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: Ri.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2029h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18386b;

    public /* synthetic */ C2029h(Object obj, int i10) {
        this.f18385a = i10;
        this.f18386b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18385a) {
            case 0:
                C2030i c2030i = (C2030i) this.f18386b;
                ArrayList<InterfaceC2501b> arguments = c2030i.f18389b.getArguments();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC2501b interfaceC2501b : arguments) {
                    p087dj.f name = interfaceC2501b.getName();
                    if (name == null) {
                        name = Ni.B.f13454b;
                    }
                    p190ij.g<?> gVarD = c2030i.d(interfaceC2501b);
                    Pair pair = gVarD != null ? new Pair(name, gVarD) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return p042bi.H.y(arrayList);
            default:
                ((p308oi.a) this.f18386b).invoke();
                return Unit.f62964a;
        }
    }
}
