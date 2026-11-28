package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.profiles.C14085d0;
import com.apple.android.music.profiles.C14087e0;
import kotlin.Pair;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10953Z0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40249a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40250b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f40249a) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f40250b;
                if (((Number) ((Pair) interfaceC25623t0.getValue()).getFirst()).intValue() == -1) {
                    interfaceC25623t0.setValue(Pair.copy$default((Pair) interfaceC25623t0.getValue(), num, null, 2, null));
                }
                interfaceC25623t0.setValue(Pair.copy$default((Pair) interfaceC25623t0.getValue(), null, num2, 1, null));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C14087e0.m17630b((C14085d0) this.f40250b, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
