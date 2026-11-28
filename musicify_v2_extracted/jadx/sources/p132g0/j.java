package p132g0;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p090e0.g;
import p172i0.h;
import p308oi.a;
import p308oi.s;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements s {
    @Override // p308oi.s
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i10;
        g gVar = (g) obj;
        h hVar = (h) obj2;
        a aVar = (a) obj3;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj4;
        int iIntValue = ((Integer) obj5).intValue();
        if ((iIntValue & 6) == 0) {
            i10 = ((iIntValue & 8) == 0 ? interfaceC6988n.O(gVar) : interfaceC6988n.C(gVar) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= (iIntValue & 64) == 0 ? interfaceC6988n.O(hVar) : interfaceC6988n.C(hVar) ? 32 : 16;
        }
        if ((iIntValue & BR.showDescription) == 0) {
            i10 |= interfaceC6988n.C(aVar) ? 256 : 128;
        }
        if (interfaceC6988n.s(i10 & 1, (i10 & 1171) != 1170)) {
            o.c(gVar, hVar, aVar, interfaceC6988n, i10 & 1022);
        } else {
            interfaceC6988n.I();
        }
        return Unit.f62964a;
    }
}
