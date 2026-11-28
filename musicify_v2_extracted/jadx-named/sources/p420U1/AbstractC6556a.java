package p420U1;

import p499Y1.C7888a;
import p499Y1.C7892e;
import p499Y1.C7893f;
import p499Y1.C7895h;

/* JADX INFO: renamed from: U1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6556a implements InterfaceC6581z {

    /* JADX INFO: renamed from: a */
    public final C7893f f22050a;

    /* JADX INFO: renamed from: b */
    public final String f22051b;

    public AbstractC6556a(C7893f c7893f, int i10) {
        this.f22050a = c7893f;
        String str = "top";
        if (i10 != 0 && i10 == 1) {
            str = "bottom";
        }
        this.f22051b = str;
    }

    @Override // p420U1.InterfaceC6581z
    /* JADX INFO: renamed from: a */
    public final void mo8851a(AbstractC6565j.a aVar, float f10, float f11) {
        int i10 = aVar.f22079b;
        String str = "top";
        if (i10 != 0 && i10 == 1) {
            str = "bottom";
        }
        C7888a c7888a = new C7888a(new char[0]);
        c7888a.m10358s(C7895h.m10366s(aVar.f22078a.toString()));
        c7888a.m10358s(C7895h.m10366s(str));
        c7888a.m10358s(new C7892e(f10));
        c7888a.m10358s(new C7892e(f11));
        this.f22050a.m10354P(this.f22051b, c7888a);
    }
}
