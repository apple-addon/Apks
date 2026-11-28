package p757m1;

import p295O1.C4287a;
import p786o1.EnumC21005i0;
import p786o1.EnumC21007j0;

/* JADX INFO: renamed from: m1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20529l implements InterfaceC20506Z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66638a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20547u f66639b;

    /* JADX INFO: renamed from: c */
    public final Enum f66640c;

    /* JADX INFO: renamed from: d */
    public final Enum f66641d;

    public /* synthetic */ C20529l(InterfaceC20547u interfaceC20547u, Enum r10, Enum r11, int i10) {
        this.f66638a = i10;
        this.f66639b = interfaceC20547u;
        this.f66640c = r10;
        this.f66641d = r11;
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: d */
    public final Object mo27064d() {
        switch (this.f66638a) {
            case 0:
                break;
        }
        return this.f66639b.mo27064d();
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: f */
    public final int mo27066f(int i10) {
        switch (this.f66638a) {
            case 0:
                break;
        }
        return this.f66639b.mo27066f(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: o */
    public final int mo27067o(int i10) {
        switch (this.f66638a) {
            case 0:
                break;
        }
        return this.f66639b.mo27067o(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: v */
    public final int mo27068v(int i10) {
        switch (this.f66638a) {
            case 0:
                break;
        }
        return this.f66639b.mo27068v(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: x */
    public final int mo27069x(int i10) {
        switch (this.f66638a) {
            case 0:
                break;
        }
        return this.f66639b.mo27069x(i10);
    }

    @Override // p757m1.InterfaceC20506Z
    /* JADX INFO: renamed from: z */
    public final AbstractC20556y0 mo27057z(long j10) {
        switch (this.f66638a) {
            case 0:
                EnumC20553x enumC20553x = EnumC20553x.Width;
                EnumC20553x enumC20553x2 = (EnumC20553x) this.f66641d;
                EnumC20551w enumC20551w = (EnumC20551w) this.f66640c;
                InterfaceC20547u interfaceC20547u = this.f66639b;
                if (enumC20553x2 == enumC20553x) {
                    return new C20533n(enumC20551w == EnumC20551w.Max ? interfaceC20547u.mo27069x(C4287a.m6452g(j10)) : interfaceC20547u.mo27068v(C4287a.m6452g(j10)), C4287a.m6448c(j10) ? C4287a.m6452g(j10) : 32767, 0);
                }
                return new C20533n(C4287a.m6449d(j10) ? C4287a.m6453h(j10) : 32767, enumC20551w == EnumC20551w.Max ? interfaceC20547u.mo27066f(C4287a.m6453h(j10)) : interfaceC20547u.mo27067o(C4287a.m6453h(j10)), 0);
            default:
                EnumC21007j0 enumC21007j0 = EnumC21007j0.Width;
                EnumC21007j0 enumC21007j1 = (EnumC21007j0) this.f66641d;
                EnumC21005i0 enumC21005i0 = (EnumC21005i0) this.f66640c;
                InterfaceC20547u interfaceC20547u2 = this.f66639b;
                if (enumC21007j1 == enumC21007j0) {
                    return new C20533n(enumC21005i0 == EnumC21005i0.Max ? interfaceC20547u2.mo27069x(C4287a.m6452g(j10)) : interfaceC20547u2.mo27068v(C4287a.m6452g(j10)), C4287a.m6448c(j10) ? C4287a.m6452g(j10) : 32767, 1);
                }
                return new C20533n(C4287a.m6449d(j10) ? C4287a.m6453h(j10) : 32767, enumC21005i0 == EnumC21005i0.Max ? interfaceC20547u2.mo27066f(C4287a.m6453h(j10)) : interfaceC20547u2.mo27067o(C4287a.m6453h(j10)), 1);
        }
    }
}
