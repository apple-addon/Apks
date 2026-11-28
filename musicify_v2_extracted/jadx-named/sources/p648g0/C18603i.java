package p648g0;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p610e0.InterfaceC18222g;
import p682i0.InterfaceC19036h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21240s;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18603i implements InterfaceC21240s {
    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i10;
        InterfaceC18222g interfaceC18222g = (InterfaceC18222g) obj;
        InterfaceC19036h interfaceC19036h = (InterfaceC19036h) obj2;
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj3;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj4;
        int iIntValue = ((Integer) obj5).intValue();
        if ((iIntValue & 6) == 0) {
            i10 = ((iIntValue & 8) == 0 ? interfaceC25604n.mo31809O(interfaceC18222g) : interfaceC25604n.mo31797C(interfaceC18222g) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= (iIntValue & 64) == 0 ? interfaceC25604n.mo31809O(interfaceC19036h) : interfaceC25604n.mo31797C(interfaceC19036h) ? 32 : 16;
        }
        if ((iIntValue & C13449BR.showDescription) == 0) {
            i10 |= interfaceC25604n.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if (interfaceC25604n.mo31829s(i10 & 1, (i10 & 1171) != 1170)) {
            C18609o.m24738c(interfaceC18222g, interfaceC19036h, interfaceC21222a, interfaceC25604n, i10 & 1022);
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
