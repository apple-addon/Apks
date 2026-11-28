package p450w4;

import B3.a;
import C3.InterfaceC0997o;
import com.google.android.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static void a(h hVar, int i10, InterfaceC0997o<c> interfaceC0997o) {
        long eventTime = hVar.getEventTime(i10);
        List<a> cues = hVar.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i10 == hVar.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = hVar.getEventTime(i10 + 1) - hVar.getEventTime(i10);
        if (eventTime2 > 0) {
            interfaceC0997o.accept(new c(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void b(h hVar, n.b bVar, InterfaceC0997o<c> interfaceC0997o) {
        int nextEventTimeIndex;
        boolean z10;
        long j10 = bVar.f80235a;
        if (j10 == C.TIME_UNSET) {
            nextEventTimeIndex = 0;
        } else {
            nextEventTimeIndex = hVar.getNextEventTimeIndex(j10);
            if (nextEventTimeIndex == -1) {
                nextEventTimeIndex = hVar.getEventTimeCount();
            }
            if (nextEventTimeIndex > 0 && hVar.getEventTime(nextEventTimeIndex - 1) == j10) {
                nextEventTimeIndex--;
            }
        }
        if (j10 == C.TIME_UNSET || nextEventTimeIndex >= hVar.getEventTimeCount()) {
            z10 = false;
        } else {
            List<a> cues = hVar.getCues(j10);
            long eventTime = hVar.getEventTime(nextEventTimeIndex);
            if (cues.isEmpty()) {
                z10 = false;
            } else {
                long j11 = bVar.f80235a;
                if (j11 < eventTime) {
                    interfaceC0997o.accept(new c(cues, j11, eventTime - j11));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = nextEventTimeIndex; i10 < hVar.getEventTimeCount(); i10++) {
            a(hVar, i10, interfaceC0997o);
        }
        if (bVar.f80236b) {
            if (z10) {
                nextEventTimeIndex--;
            }
            for (int i11 = 0; i11 < nextEventTimeIndex; i11++) {
                a(hVar, i11, interfaceC0997o);
            }
            if (z10) {
                interfaceC0997o.accept(new c(hVar.getCues(j10), hVar.getEventTime(nextEventTimeIndex), j10 - hVar.getEventTime(nextEventTimeIndex)));
            }
        }
    }
}
