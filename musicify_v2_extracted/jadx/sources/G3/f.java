package G3;

import C3.C1004w;
import J3.InterfaceC1328b;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements g, C1004w.a, EventDispatcher.Event, n4.g.a, Dh.h {
    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) / i12) + i13;
    }

    public static int b(p254m3.a aVar, int i10, int i11) {
        return (aVar.hashCode() + i10) * i11;
    }

    public static StringBuilder c(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    @Override // n4.g.a
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionAcquired();
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        return !((Map) obj).isEmpty();
    }
}
