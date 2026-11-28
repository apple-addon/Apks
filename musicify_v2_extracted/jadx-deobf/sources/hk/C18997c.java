package hk;

import de.AbstractC18125f;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p660gk.C18825t;

/* JADX INFO: renamed from: hk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18997c extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18999e f60899b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60900c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18177e f60901d;

    public C18997c(AbstractC18999e abstractC18999e, String str, InterfaceC18177e interfaceC18177e) {
        super(16);
        this.f60899b = abstractC18999e;
        this.f60900c = str;
        this.f60901d = interfaceC18177e;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: D0 */
    public final void mo3426D0(String value) {
        C19981l.m26525g(value, "value");
        this.f60899b.mo25173F(new C18825t(value, false, this.f60901d), this.f60900c);
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60899b.f60905b.f60461b;
    }
}
