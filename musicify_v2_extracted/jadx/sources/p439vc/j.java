package p439vc;

import O1.f;
import O1.h;
import java.util.ArrayList;
import kotlin.Unit;
import p020ai.n;
import p302oc.b;
import p308oi.p;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f77635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77636b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77637a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.Grid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.ScrollingList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f77637a = iArr;
        }
    }

    public j(String str, ArrayList arrayList) {
        this.f77635a = str;
        this.f77636b = arrayList;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else if (this.f77635a == null) {
            l.Companion.getClass();
            interfaceC6988n2.P(1207984481);
            E1 e10 = X2.j.f25516a;
            float fC = h.c(((h) interfaceC6988n2.y(e10)).f14399a);
            float fB = h.b(((h) interfaceC6988n2.y(e10)).f14399a);
            l lVar = ((f.a(fC, b.f67338g) < 0 || f.a(fB, b.f67339h) < 0) && f.a(fC, l.scrollListMinWidth) >= 0 && f.a(fB, l.scrollListMinHeight) >= 0) ? l.ScrollingList : l.ScrollingList;
            interfaceC6988n2.J();
            int i10 = a.f77637a[lVar.ordinal()];
            ArrayList arrayList = this.f77636b;
            if (i10 == 1) {
                interfaceC6988n2.P(-1525396309);
                k.a(arrayList, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                if (i10 != 2) {
                    interfaceC6988n2.P(-1525398551);
                    interfaceC6988n2.J();
                    throw new n();
                }
                interfaceC6988n2.P(-1525393388);
                k.c(arrayList, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
