package p330Pf;

import java.util.ArrayList;
import p309Of.C4499g;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Pf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4652j extends AbstractRunnableC4650h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4499g f15629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4658p f15630c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4652j(C4658p c4658p, C7202l c7202l, C4499g c4499g) {
        super(c7202l);
        this.f15630c = c4658p;
        this.f15629b = c4499g;
    }

    @Override // p330Pf.AbstractRunnableC4650h
    /* JADX INFO: renamed from: a */
    public final void mo6827a() {
        C4658p c4658p = this.f15630c;
        InterfaceC4647e interfaceC4647e = c4658p.f15649m;
        ArrayList<AbstractRunnableC4650h> arrayList = c4658p.f15640d;
        C4499g c4499g = this.f15629b;
        C4649g c4649g = c4658p.f15638b;
        if (interfaceC4647e != null || c4658p.f15643g) {
            if (!c4658p.f15643g) {
                c4499g.run();
                return;
            } else {
                c4649g.m6914a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(c4499g);
                return;
            }
        }
        c4649g.m6914a("Initiate binding to the service.", new Object[0]);
        arrayList.add(c4499g);
        ServiceConnectionC4657o serviceConnectionC4657o = new ServiceConnectionC4657o(c4658p);
        c4658p.f15648l = serviceConnectionC4657o;
        c4658p.f15643g = true;
        if (c4658p.f15637a.bindService(c4658p.f15644h, serviceConnectionC4657o, 1)) {
            return;
        }
        c4649g.m6914a("Failed to bind to the service.", new Object[0]);
        c4658p.f15643g = false;
        for (AbstractRunnableC4650h abstractRunnableC4650h : arrayList) {
            C4659q c4659q = new C4659q("Failed to bind to the service.");
            C7202l c7202l = abstractRunnableC4650h.f15627a;
            if (c7202l != null) {
                c7202l.m9687c(c4659q);
            }
        }
        arrayList.clear();
    }
}
