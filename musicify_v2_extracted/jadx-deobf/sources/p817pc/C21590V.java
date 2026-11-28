package p817pc;

import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p561b3.InterfaceC9765h;
import p651g3.C18650j;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21590V implements InterfaceC21239r<InterfaceC9765h, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f70131a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f70132b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f70133c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f70134d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f70135e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f70136f;

    public C21590V(ArrayList arrayList, float f10, ArrayList arrayList2, int i10, C1852h c1852h, float f11) {
        this.f70131a = arrayList;
        this.f70132b = f10;
        this.f70133c = arrayList2;
        this.f70134d = i10;
        this.f70135e = c1852h;
        this.f70136f = f11;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC9765h interfaceC9765h, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        InterfaceC9765h interfaceC9765h2 = interfaceC9765h;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = ((iIntValue2 & 8) == 0 ? interfaceC25604n2.mo31809O(interfaceC9765h2) : interfaceC25604n2.mo31797C(interfaceC9765h2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((i10 & C13449BR.forceLyricsButtonEnabled) == 146 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            List list = (List) this.f70131a.get(iIntValue);
            interfaceC25604n2.mo31810P(-1420940702);
            C18650j.m24782a(null, 0, 0, C1853i.m3073c(-660442576, true, new C21589U(this.f70132b, iIntValue, this.f70133c, list, this.f70134d, this.f70135e, this.f70136f), interfaceC25604n2), interfaceC25604n2, 3072, 7);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
