package Nj;

import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Nj.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1735z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13686a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13686a) {
            case 0:
                p108ei.e eVar = (p108ei.e) obj;
                ei.e.a aVar = (ei.e.a) obj2;
                return aVar instanceof InterfaceC1730w ? eVar.plus(((InterfaceC1730w) aVar).r()) : eVar.plus(aVar);
            case 1:
                U.L l = (U.L) obj2;
                return p042bi.o.t(Integer.valueOf(l.h()), Integer.valueOf(l.i()));
            case 2:
                ((Z2.L) obj).f27658d = (X2.s) obj2;
                return Unit.f62964a;
            case 3:
                ((Integer) obj2).getClass();
                AccountSettingsSubscriptionFragmentKt.g((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 4:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                L0.w wVar = (L0.w) obj;
                p507z1.S s10 = (p507z1.S) obj2;
                p507z1.L l10 = s10.f86319a;
                L0.u uVar = p507z1.H.f86255i;
                return p042bi.o.p(p507z1.H.a(l10, uVar, wVar), p507z1.H.a(s10.f86320b, uVar, wVar), p507z1.H.a(s10.f86321c, uVar, wVar), p507z1.H.a(s10.f86322d, uVar, wVar));
        }
    }

    public /* synthetic */ C1735z(int i10, byte b10) {
        this.f13686a = i10;
    }
}
