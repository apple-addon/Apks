package p757m1;

import p295O1.C4287a;

/* JADX INFO: renamed from: m1.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20518f0 implements InterfaceC20506Z {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20547u f66622a;

    /* JADX INFO: renamed from: b */
    public final EnumC20522h0 f66623b;

    /* JADX INFO: renamed from: c */
    public final EnumC20524i0 f66624c;

    public C20518f0(InterfaceC20547u interfaceC20547u, EnumC20522h0 enumC20522h0, EnumC20524i0 enumC20524i0) {
        this.f66622a = interfaceC20547u;
        this.f66623b = enumC20522h0;
        this.f66624c = enumC20524i0;
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: d */
    public final Object mo27064d() {
        return this.f66622a.mo27064d();
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: f */
    public final int mo27066f(int i10) {
        return this.f66622a.mo27066f(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: o */
    public final int mo27067o(int i10) {
        return this.f66622a.mo27067o(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: v */
    public final int mo27068v(int i10) {
        return this.f66622a.mo27068v(i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: x */
    public final int mo27069x(int i10) {
        return this.f66622a.mo27069x(i10);
    }

    @Override // p757m1.InterfaceC20506Z
    /* JADX INFO: renamed from: z */
    public final AbstractC20556y0 mo27057z(long j10) {
        EnumC20524i0 enumC20524i0 = EnumC20524i0.Width;
        EnumC20524i0 enumC20524i1 = this.f66624c;
        EnumC20522h0 enumC20522h0 = this.f66623b;
        InterfaceC20547u interfaceC20547u = this.f66622a;
        if (enumC20524i1 == enumC20524i0) {
            return new C20520g0(enumC20522h0 == EnumC20522h0.Max ? interfaceC20547u.mo27069x(C4287a.m6452g(j10)) : interfaceC20547u.mo27068v(C4287a.m6452g(j10)), C4287a.m6448c(j10) ? C4287a.m6452g(j10) : 32767);
        }
        return new C20520g0(C4287a.m6449d(j10) ? C4287a.m6453h(j10) : 32767, enumC20522h0 == EnumC20522h0.Max ? interfaceC20547u.mo27066f(C4287a.m6453h(j10)) : interfaceC20547u.mo27067o(C4287a.m6453h(j10)));
    }
}
