package p133G3;

import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.Map;
import p047C3.C0549w;
import p083Dh.InterfaceC0876h;
import p195J3.InterfaceC2489b;
import p759m3.InterfaceC20569a;
import p773n4.C20742g;

/* JADX INFO: renamed from: G3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1491f implements InterfaceC1492g, C0549w.a, EventDispatcher.Event, C20742g.a, InterfaceC0876h {
    /* JADX INFO: renamed from: a */
    public static int m2560a(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) / i12) + i13;
    }

    /* JADX INFO: renamed from: b */
    public static int m2561b(InterfaceC20569a interfaceC20569a, int i10, int i11) {
        return (interfaceC20569a.hashCode() + i10) * i11;
    }

    /* JADX INFO: renamed from: c */
    public static StringBuilder m2562c(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    @Override // p773n4.C20742g.a
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionAcquired();
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        return !((Map) obj).isEmpty();
    }
}
