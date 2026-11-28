package p196J4;

import p046C2.C0475a;
import p047C3.C0550x;
import p101Ed.C1059a;
import p101Ed.C1061c;
import p101Ed.EnumC1063e;
import p101Ed.InterfaceC1067i;
import p163Hd.C1960w;
import p331Pg.InterfaceC4662b;
import p533Zf.InterfaceC8292l;
import p534Zg.C8339w;

/* JADX INFO: renamed from: J4.n2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2749n2 implements InterfaceC8292l {

    /* JADX INFO: renamed from: a */
    public final Object f8935a;

    public /* synthetic */ C2749n2(Object obj) {
        this.f8935a = obj;
    }

    @Override // p533Zf.InterfaceC8292l
    /* JADX INFO: renamed from: a */
    public void mo4236a(Throwable th2) {
        C0550x.m1063h("custom command " + ((String) this.f8935a) + " produced an error: " + th2.getMessage(), th2);
    }

    /* JADX INFO: renamed from: b */
    public void m4521b(C8339w c8339w) {
        ((InterfaceC1067i) ((InterfaceC4662b) this.f8935a).get()).mo1788a("FIREBASE_APPQUALITY_SESSION", new C1061c("json"), new C0475a(this, 5)).m3268a(new C1059a(null, c8339w, EnumC1063e.DEFAULT, null), new C1960w(0));
    }

    @Override // p533Zf.InterfaceC8292l
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
