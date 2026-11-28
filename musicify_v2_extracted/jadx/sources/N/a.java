package N;

import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.q;
import p308oi.v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements v {
    @Override // p308oi.v
    public final Object j(String str, Boolean bool, d dVar, Object obj, Object obj2, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        O0.i.a aVar = O0.i.a.f14365a;
        boolean zBooleanValue = bool.booleanValue();
        q qVar = (q) obj;
        p308oi.a aVar2 = (p308oi.a) obj2;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC6988n.O(aVar) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC6988n.O(str) ? 32 : 16;
        }
        if ((iIntValue & BR.showDescription) == 0) {
            i10 |= interfaceC6988n.c(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i10 |= interfaceC6988n.O(dVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i10 |= interfaceC6988n.C(qVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((iIntValue & 196608) == 0) {
            i10 |= interfaceC6988n.C(aVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (interfaceC6988n.s(i10 & 1, (599187 & i10) != 599186)) {
            n.c(str, zBooleanValue, dVar, aVar, qVar, aVar2, interfaceC6988n, ((i10 >> 3) & 1022) | ((i10 << 9) & 7168) | (57344 & i10) | (i10 & 458752));
        } else {
            interfaceC6988n.I();
        }
        return Unit.f62964a;
    }
}
