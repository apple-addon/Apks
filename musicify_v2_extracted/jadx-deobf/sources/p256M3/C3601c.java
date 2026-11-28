package p256M3;

import java.util.List;
import p339Q3.C4726b;
import p441V3.C7037k;
import p987z3.C25708I;

/* JADX INFO: renamed from: M3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3601c implements InterfaceC3607i {

    /* JADX INFO: renamed from: a */
    public final C3599a f12156a;

    /* JADX INFO: renamed from: b */
    public final List<C25708I> f12157b;

    public C3601c(C3599a c3599a, List list) {
        this.f12156a = c3599a;
        this.f12157b = list;
    }

    @Override // p256M3.InterfaceC3607i
    /* JADX INFO: renamed from: a */
    public final C7037k.a<AbstractC3605g> mo5580a(C3604f c3604f, C3602d c3602d) {
        this.f12156a.getClass();
        return new C4726b(new C3606h(c3604f, c3602d), this.f12157b);
    }

    @Override // p256M3.InterfaceC3607i
    public final C7037k.a<AbstractC3605g> createPlaylistParser() {
        return new C4726b(this.f12156a.createPlaylistParser(), this.f12157b);
    }
}
