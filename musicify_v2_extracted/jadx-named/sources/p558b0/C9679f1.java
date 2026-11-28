package p558b0;

import com.google.android.exoplayer2.util.Log;
import p096E8.C1030a;
import p294O0.InterfaceC4280i;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p398T0.C6241e;
import p740l0.InterfaceC20089o;
import p984z0.C25506A0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9679f1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25623t0 f35032a;

    /* JADX INFO: renamed from: b */
    public final C9664b1 f35033b = new C9664b1(new C9676e1(0, this, C9679f1.class, "scheduleHide", "scheduleHide()V", 0));

    /* JADX INFO: renamed from: c */
    public final C9668c1 f35034c = new InterfaceC20089o() { // from class: b0.c1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p740l0.InterfaceC20089o
        /* JADX INFO: renamed from: a */
        public final int mo14018a(int i10, int i11) {
            C9679f1 c9679f1 = this.f35010a;
            return i10 == ((C25506A0) c9679f1.f35033b.f35002b).mo31950p() ? i11 : ((Character) c9679f1.f35032a.getValue()).charValue();
        }
    };

    /* JADX INFO: renamed from: d */
    public final InterfaceC4280i f35035d = C6241e.m8546a(InterfaceC4280i.a.f14547a, new C1030a(this, 1));

    /* JADX INFO: renamed from: e */
    public final C4677c f35036e = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);

    /* JADX WARN: Type inference failed for: r7v1, types: [b0.c1] */
    public C9679f1(InterfaceC25623t0 interfaceC25623t0) {
        this.f35032a = interfaceC25623t0;
    }
}
