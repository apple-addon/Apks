package p931wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p306Oc.C4446c;
import p779nb.AbstractC20779a;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;
import p974yb.C25371c;

/* JADX INFO: renamed from: wb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24657h implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final C25371c f84102a;

    public C24657h(C25371c c25371c) {
        this.f84102a = c25371c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        C24656g c24656g;
        if (abstractC18775c instanceof C24656g) {
            c24656g = (C24656g) abstractC18775c;
            int i10 = c24656g.f84101c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24656g.f84101c = i10 - Integer.MIN_VALUE;
            } else {
                c24656g = new C24656g(this, abstractC18775c);
            }
        } else {
            c24656g = new C24656g(this, abstractC18775c);
        }
        Object objMo24817e = c24656g.f84099a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24656g.f84101c;
        if (i11 == 0) {
            C8541r.m11034b(objMo24817e);
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            c24656g.f84101c = 1;
            objMo24817e = abstractC20779aM26780e.mo24817e(c24656g);
            if (objMo24817e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo24817e);
        }
        if (!((Boolean) objMo24817e).booleanValue()) {
            return InterfaceC25084d.a.Failure;
        }
        C4446c.m6770h().m26780e().mo24814b(AbstractC20779a.a.Completed);
        return InterfaceC25084d.a.ReExecute;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.Authenticate;
    }
}
