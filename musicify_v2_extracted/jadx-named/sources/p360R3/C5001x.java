package p360R3;

import java.io.IOException;
import p047C3.InterfaceC0540o;

/* JADX INFO: renamed from: R3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5001x implements InterfaceC0540o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC5003z.a f17047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4994q f17048b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4997t f17049c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ IOException f17050d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f17051e;

    public /* synthetic */ C5001x(InterfaceC5003z.a aVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
        this.f17047a = aVar;
        this.f17048b = c4994q;
        this.f17049c = c4997t;
        this.f17050d = iOException;
        this.f17051e = z10;
    }

    @Override // p047C3.InterfaceC0540o
    public final void accept(Object obj) {
        InterfaceC5003z interfaceC5003z = (InterfaceC5003z) obj;
        InterfaceC5003z.a aVar = this.f17047a;
        interfaceC5003z.mo3911u(aVar.f17055a, aVar.f17056b, this.f17048b, this.f17049c, this.f17050d, this.f17051e);
    }
}
