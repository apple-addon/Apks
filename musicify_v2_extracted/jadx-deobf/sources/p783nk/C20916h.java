package p783nk;

import java.security.cert.Certificate;
import java.util.List;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p721jk.C19580a;
import p721jk.C19586g;
import p721jk.C19598s;
import p803oi.InterfaceC21222a;
import p919vk.AbstractC23862c;

/* JADX INFO: renamed from: nk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20916h extends AbstractC19983n implements InterfaceC21222a<List<? extends Certificate>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19586g f67883a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19598s f67884b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19580a f67885c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20916h(C19586g c19586g, C19598s c19598s, C19580a c19580a) {
        super(0);
        this.f67883a = c19586g;
        this.f67884b = c19598s;
        this.f67885c = c19580a;
    }

    @Override // p803oi.InterfaceC21222a
    public final List<? extends Certificate> invoke() {
        AbstractC23862c abstractC23862c = this.f67883a.f62972b;
        C19981l.m26522d(abstractC23862c);
        return abstractC23862c.mo29676a(this.f67885c.f62922i.f63050d, this.f67884b.m26020a());
    }
}
