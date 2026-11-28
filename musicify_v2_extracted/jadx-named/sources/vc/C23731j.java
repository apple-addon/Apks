package vc;

import ai.C8537n;
import java.util.ArrayList;
import kotlin.Unit;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: vc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23731j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f79394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f79395b;

    /* JADX INFO: renamed from: vc.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f79396a;

        static {
            int[] iArr = new int[EnumC23733l.values().length];
            try {
                iArr[EnumC23733l.Grid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23733l.ScrollingList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f79396a = iArr;
        }
    }

    public C23731j(String str, ArrayList arrayList) {
        this.f79394a = str;
        this.f79395b = arrayList;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f79394a == null) {
            EnumC23733l.Companion.getClass();
            interfaceC25604n2.mo31810P(1207984481);
            C25519E1 c25519e1 = C7607j.f25861a;
            float fM6477c = C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a);
            float fM6476b = C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a);
            EnumC23733l enumC23733l = ((C4292f.m6471a(fM6477c, C21181b.f69013g) < 0 || C4292f.m6471a(fM6476b, C21181b.f69014h) < 0) && C4292f.m6471a(fM6477c, EnumC23733l.scrollListMinWidth) >= 0 && C4292f.m6471a(fM6476b, EnumC23733l.scrollListMinHeight) >= 0) ? EnumC23733l.ScrollingList : EnumC23733l.ScrollingList;
            interfaceC25604n2.mo31804J();
            int i10 = a.f79396a[enumC23733l.ordinal()];
            ArrayList arrayList = this.f79395b;
            if (i10 == 1) {
                interfaceC25604n2.mo31810P(-1525396309);
                C23732k.m30079a(arrayList, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                if (i10 != 2) {
                    interfaceC25604n2.mo31810P(-1525398551);
                    interfaceC25604n2.mo31804J();
                    throw new C8537n();
                }
                interfaceC25604n2.mo31810P(-1525393388);
                C23732k.m30081c(arrayList, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
