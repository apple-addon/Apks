package p817pc;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p151H0.C1853i;
import p295O1.C4292f;
import p561b3.InterfaceC9765h;
import p651g3.C18650j;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21596a0 implements InterfaceC21239r<InterfaceC9765h, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f70153a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21238q f70154b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4292f f70155c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f70156d;

    public C21596a0(List list, InterfaceC21238q interfaceC21238q, C4292f c4292f, List list2) {
        this.f70153a = list;
        this.f70154b = interfaceC21238q;
        this.f70155c = c4292f;
        this.f70156d = list2;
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
            Object obj = this.f70153a.get(iIntValue);
            interfaceC25604n2.mo31810P(1834193955);
            C18650j.m24782a(null, 0, 0, C1853i.m3073c(942726003, true, new C21594Z(this.f70154b, obj, this.f70155c, iIntValue, this.f70156d), interfaceC25604n2), interfaceC25604n2, 3072, 7);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
