package p273N;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21243v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3771a implements InterfaceC21243v {
    @Override // p803oi.InterfaceC21243v
    /* JADX INFO: renamed from: j */
    public final Object mo3069j(String str, Boolean bool, C3774d c3774d, Object obj, Object obj2, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC21238q interfaceC21238q = (InterfaceC21238q) obj;
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj2;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC25604n.mo31809O(aVar) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC25604n.mo31809O(str) ? 32 : 16;
        }
        if ((iIntValue & C13449BR.showDescription) == 0) {
            i10 |= interfaceC25604n.mo31813c(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i10 |= interfaceC25604n.mo31809O(c3774d) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i10 |= interfaceC25604n.mo31797C(interfaceC21238q) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((iIntValue & 196608) == 0) {
            i10 |= interfaceC25604n.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (interfaceC25604n.mo31829s(i10 & 1, (599187 & i10) != 599186)) {
            C3784n.m5768c(str, zBooleanValue, c3774d, aVar, interfaceC21238q, interfaceC21222a, interfaceC25604n, ((i10 >> 3) & 1022) | ((i10 << 9) & 7168) | (57344 & i10) | (i10 & 458752));
        } else {
            interfaceC25604n.mo31803I();
        }
        return Unit.f64582a;
    }
}
