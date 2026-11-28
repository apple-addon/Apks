package p897uc;

import ai.C8537n;
import java.util.ArrayList;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23478y implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC23451H f78464b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f78465c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f78466d;

    /* JADX INFO: renamed from: uc.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78467a;

        static {
            int[] iArr = new int[EnumC23451H.values().length];
            try {
                iArr[EnumC23451H.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23451H.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f78467a = iArr;
        }
    }

    public C23478y(String str, EnumC23451H enumC23451H, ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0) {
        this.f78463a = str;
        this.f78464b = enumC23451H;
        this.f78465c = arrayList;
        this.f78466d = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String str = this.f78463a;
            if (str == null || ((Boolean) this.f78466d.getValue()).booleanValue()) {
                boolean z10 = str != null;
                int i10 = a.f78467a[this.f78464b.ordinal()];
                ArrayList arrayList = this.f78465c;
                if (i10 == 1) {
                    interfaceC25604n2.mo31810P(866008044);
                    C23450G.m29731c(arrayList, z10, true, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    if (i10 != 2) {
                        interfaceC25604n2.mo31810P(866005603);
                        interfaceC25604n2.mo31804J();
                        throw new C8537n();
                    }
                    interfaceC25604n2.mo31810P(866013738);
                    C23450G.m29736h(arrayList, z10, true, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                }
            }
        }
        return Unit.f64582a;
    }
}
