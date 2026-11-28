package com.apple.android.music.library3;

import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import java.util.ArrayList;
import kotlin.Unit;
import p040Bi.C0423n;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p333Pi.InterfaceC4668a;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25488p;
import p980yi.C25453V;
import p980yi.C25484n;
import p980yi.C25486o;
import p980yi.C25489p0;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: com.apple.android.music.library3.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13027p0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45982a;

    /* JADX INFO: renamed from: b */
    public final Object f45983b;

    public /* synthetic */ C13027p0(Object obj, int i10) {
        this.f45982a = i10;
        this.f45983b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10;
        switch (this.f45982a) {
            case 0:
                ((C10938U0) this.f45983b).invoke();
                return Unit.f64582a;
            case 1:
                return C10083v.m14433R0((Iterable) ((InterfaceC21222a) this.f45983b).invoke());
            default:
                AbstractC25488p abstractC25488p = (AbstractC25488p) this.f45983b;
                InterfaceC1132b interfaceC1132bMo31588r = abstractC25488p.mo31588r();
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                if (abstractC25488p.mo31589u()) {
                    i10 = 0;
                } else {
                    InterfaceC1127X interfaceC1127XM31628g = C25489p0.m31628g(interfaceC1132bMo31588r);
                    if (interfaceC1127XM31628g != null) {
                        arrayList.add(new C25453V(abstractC25488p, 0, InterfaceC23822k.a.INSTANCE, new C25484n(interfaceC1127XM31628g)));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    InterfaceC1127X interfaceC1127XMo1853O = interfaceC1132bMo31588r.mo1853O();
                    if (interfaceC1127XMo1853O != null) {
                        arrayList.add(new C25453V(abstractC25488p, i10, InterfaceC23822k.a.EXTENSION_RECEIVER, new C0423n(interfaceC1127XMo1853O, 2)));
                        i10++;
                    }
                }
                int size = interfaceC1132bMo31588r.mo1855g().size();
                while (i11 < size) {
                    arrayList.add(new C25453V(abstractC25488p, i10, InterfaceC23822k.a.VALUE, new C25486o(interfaceC1132bMo31588r, i11)));
                    i11++;
                    i10++;
                }
                if (abstractC25488p.m31621t() && (interfaceC1132bMo31588r instanceof InterfaceC4668a) && arrayList.size() > 1) {
                    C10080s.m14412P(arrayList, new AbstractC25488p.a());
                }
                arrayList.trimToSize();
                return arrayList;
        }
    }
}
