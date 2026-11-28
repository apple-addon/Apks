package p918vj;

import kotlin.jvm.internal.C19981l;
import p903uj.AbstractC23547H;
import p903uj.C23562X;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;

/* JADX INFO: renamed from: vj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23839c extends C23562X.b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23838b f79666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23586k0 f79667b;

    public C23839c(InterfaceC23838b interfaceC23838b, C23586k0 c23586k0) {
        this.f79666a = interfaceC23838b;
        this.f79667b = c23586k0;
    }

    @Override // p903uj.C23562X.b
    /* JADX INFO: renamed from: a */
    public final InterfaceC25196g mo29902a(C23562X state, InterfaceC25195f type) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(type, "type");
        InterfaceC23838b interfaceC23838b = this.f79666a;
        AbstractC23547H abstractC23547HMo25006b = interfaceC23838b.mo25006b(this.f79667b.m29940h(interfaceC23838b.mo25038s(type), EnumC23596p0.INVARIANT));
        C19981l.m26522d(abstractC23547HMo25006b);
        return abstractC23547HMo25006b;
    }
}
