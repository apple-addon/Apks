package p252m1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: m1.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5440d0 extends InterfaceC5474v {
    default InterfaceC5436b0 G0(int i10, int i11, Map<AbstractC5433a, Integer> map, l<? super y0.a, Unit> lVar) {
        return e2(i10, i11, map, null, lVar);
    }

    default InterfaceC5436b0 e2(int i10, int i11, Map map, a.C0347a.c cVar, l lVar) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            p234l1.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C5438c0(i10, i11, map, cVar, this, lVar);
    }
}
