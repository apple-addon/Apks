package p421uc;

import java.util.ArrayList;
import kotlin.Unit;
import p020ai.n;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f76712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f76713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76715d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76716a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f76716a = iArr;
        }
    }

    public y(String str, H h3, ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0) {
        this.f76712a = str;
        this.f76713b = h3;
        this.f76714c = arrayList;
        this.f76715d = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String str = this.f76712a;
            if (str == null || ((Boolean) this.f76715d.getValue()).booleanValue()) {
                boolean z10 = str != null;
                int i10 = a.f76716a[this.f76713b.ordinal()];
                ArrayList arrayList = this.f76714c;
                if (i10 == 1) {
                    interfaceC6988n2.P(866008044);
                    G.c(arrayList, z10, true, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    if (i10 != 2) {
                        interfaceC6988n2.P(866005603);
                        interfaceC6988n2.J();
                        throw new n();
                    }
                    interfaceC6988n2.P(866013738);
                    G.h(arrayList, z10, true, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                }
            }
        }
        return Unit.f62964a;
    }
}
