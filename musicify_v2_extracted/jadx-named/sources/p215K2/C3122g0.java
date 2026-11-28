package p215K2;

import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p089E1.C0958S;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p334Pj.C4685k;

/* JADX INFO: renamed from: K2.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3122g0<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4052G f10107a;

    /* JADX INFO: renamed from: b */
    public final C3091H f10108b;

    /* JADX INFO: renamed from: c */
    public final C4677c f10109c;

    /* JADX INFO: renamed from: d */
    public final C0958S f10110d;

    public C3122g0(InterfaceC4052G interfaceC4052G, C3089F c3089f, C3090G onUndeliveredElement, C3091H c3091h) {
        C19981l.m26525g(onUndeliveredElement, "onUndeliveredElement");
        this.f10107a = interfaceC4052G;
        this.f10108b = c3091h;
        this.f10109c = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);
        this.f10110d = new C0958S();
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC4052G.getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6129G(new C3118e0(c3089f, this, onUndeliveredElement));
        }
    }
}
