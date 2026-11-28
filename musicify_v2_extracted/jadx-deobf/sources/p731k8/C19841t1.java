package p731k8;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p389Sb.C5833B3;
import p418U.InterfaceC6518d;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19841t1 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f64139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f64140b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5833B3 f64141c;

    public C19841t1(List list, InterfaceC21233l interfaceC21233l, C5833B3 c5833b3) {
        this.f64139a = list;
        this.f64140b = interfaceC21233l;
        this.f64141c = c5833b3;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C19329C c19329c = (C19329C) this.f64139a.get(iIntValue);
            interfaceC25604n2.mo31810P(1485688325);
            interfaceC25604n2.mo31810P(325023056);
            InterfaceC21233l interfaceC21233l = this.f64140b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c19329c);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C19838s1(interfaceC21233l, c19329c);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            C19832q1.m26324a(c19329c, null, interfaceC21222a, iIntValue < this.f64141c.f19609a.size() - 1, false, false, interfaceC25604n2, 0, 50);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
