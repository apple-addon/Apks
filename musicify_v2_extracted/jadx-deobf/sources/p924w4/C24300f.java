package p924w4;

import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p025B3.C0229a;
import p047C3.InterfaceC0540o;

/* JADX INFO: renamed from: w4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24300f {
    /* JADX INFO: renamed from: a */
    public static void m30519a(InterfaceC24302h interfaceC24302h, int i10, InterfaceC0540o<C24297c> interfaceC0540o) {
        long eventTime = interfaceC24302h.getEventTime(i10);
        List<C0229a> cues = interfaceC24302h.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i10 == interfaceC24302h.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = interfaceC24302h.getEventTime(i10 + 1) - interfaceC24302h.getEventTime(i10);
        if (eventTime2 > 0) {
            interfaceC0540o.accept(new C24297c(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX INFO: renamed from: b */
    public static void m30520b(InterfaceC24302h interfaceC24302h, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        int nextEventTimeIndex;
        boolean z10;
        long j10 = bVar.f82062a;
        if (j10 == C16311C.TIME_UNSET) {
            nextEventTimeIndex = 0;
        } else {
            nextEventTimeIndex = interfaceC24302h.getNextEventTimeIndex(j10);
            if (nextEventTimeIndex == -1) {
                nextEventTimeIndex = interfaceC24302h.getEventTimeCount();
            }
            if (nextEventTimeIndex > 0 && interfaceC24302h.getEventTime(nextEventTimeIndex - 1) == j10) {
                nextEventTimeIndex--;
            }
        }
        if (j10 == C16311C.TIME_UNSET || nextEventTimeIndex >= interfaceC24302h.getEventTimeCount()) {
            z10 = false;
        } else {
            List<C0229a> cues = interfaceC24302h.getCues(j10);
            long eventTime = interfaceC24302h.getEventTime(nextEventTimeIndex);
            if (cues.isEmpty()) {
                z10 = false;
            } else {
                long j11 = bVar.f82062a;
                if (j11 < eventTime) {
                    interfaceC0540o.accept(new C24297c(cues, j11, eventTime - j11));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = nextEventTimeIndex; i10 < interfaceC24302h.getEventTimeCount(); i10++) {
            m30519a(interfaceC24302h, i10, interfaceC0540o);
        }
        if (bVar.f82063b) {
            if (z10) {
                nextEventTimeIndex--;
            }
            for (int i11 = 0; i11 < nextEventTimeIndex; i11++) {
                m30519a(interfaceC24302h, i11, interfaceC0540o);
            }
            if (z10) {
                interfaceC0540o.accept(new C24297c(interfaceC24302h.getCues(j10), interfaceC24302h.getEventTime(nextEventTimeIndex), j10 - interfaceC24302h.getEventTime(nextEventTimeIndex)));
            }
        }
    }
}
