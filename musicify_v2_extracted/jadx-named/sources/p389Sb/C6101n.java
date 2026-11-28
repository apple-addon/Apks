package p389Sb;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p022B0.C0214e;
import p108F.AbstractC1196X;
import p108F.C1185L;
import p118F9.C1360f;
import p151H0.C1852h;
import p222K9.EnumC3244a;
import p253M0.AbstractC3591x;
import p292Nj.C4060K;
import p292Nj.C4111l;
import p292Nj.InterfaceC4107j;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p822q0.C21787c0;
import p984z0.C25528H1;
import p984z0.C25554U0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6101n implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20585b;

    public /* synthetic */ C6101n(int i10, int i11, Object obj) {
        this.f20584a = i11;
        this.f20585b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081 A[Catch: all -> 0x0074, LOOP:0: B:13:0x003c->B:30:0x0081, LOOP_END, TryCatch #0 {all -> 0x0074, blocks: (B:6:0x0016, B:8:0x0026, B:10:0x002d, B:13:0x003c, B:15:0x004c, B:17:0x0058, B:19:0x0061, B:21:0x006a, B:26:0x0076, B:27:0x0079, B:30:0x0081, B:40:0x00a6, B:31:0x0084, B:32:0x008a, B:34:0x0090, B:36:0x0098, B:39:0x00a2), top: B:79:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00a6 A[SYNTHETIC] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC4107j<Unit> interfaceC4107jM31714B;
        switch (this.f20584a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C6157v) this.f20585b).m8449b((InterfaceC25604n) obj, C13017o.m16738m(55));
                return Unit.f64582a;
            case 1:
                return PlaylistEditViewModel.getQuickActionData$lambda$4((PlaylistEditViewModel) this.f20585b, (EnumC3244a) obj, (String) obj2);
            case 2:
                ((Integer) obj2).getClass();
                ((AbstractC20644s) this.f20585b).m27207e1((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 3:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    float f10 = C21787c0.f70804a;
                    InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(aVar, f10, f10);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iM31805K = interfaceC25604n.m31805K();
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8190a, interfaceC25604n);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n.mo31801G();
                    if (interfaceC25604n.mo31817g()) {
                        interfaceC25604n.mo31802H(aVar2);
                    } else {
                        interfaceC25604n.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                    InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                    if (interfaceC25604n.mo31817g() || !C19981l.m26521c(interfaceC25604n.mo31795A(), Integer.valueOf(iM31805K))) {
                        C1360f.m2288d(iM31805K, interfaceC25604n, iM31805K, bVar);
                    }
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                    ((C1852h) this.f20585b).invoke(interfaceC25604n, 0);
                    interfaceC25604n.mo31831u();
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                C25554U0 c25554u0 = (C25554U0) this.f20585b;
                Set set = (Set) obj;
                synchronized (c25554u0.f87838d) {
                    try {
                        if (((C25554U0.d) c25554u0.f87856v.getValue()).compareTo(C25554U0.d.Idle) >= 0) {
                            C1185L<Object> c1185l = c25554u0.f87843i;
                            if (set instanceof C0214e) {
                                AbstractC1196X<T> abstractC1196X = ((C0214e) set).f741a;
                                Object[] objArr = abstractC1196X.f3565b;
                                long[] jArr = abstractC1196X.f3564a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j10 = jArr[i10];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((255 & j10) < 128) {
                                                    Object obj3 = objArr[(i10 << 3) + i12];
                                                    if (!(obj3 instanceof AbstractC3591x) || ((AbstractC3591x) obj3).m5575h(1)) {
                                                        c1185l.m2047d(obj3);
                                                    }
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i11 == 8) {
                                                if (i10 != length) {
                                                    i10++;
                                                }
                                            }
                                        } else if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof AbstractC3591x) || ((AbstractC3591x) obj4).m5575h(1)) {
                                        c1185l.m2047d(obj4);
                                    }
                                }
                            }
                            interfaceC4107jM31714B = c25554u0.m31714B();
                        } else {
                            interfaceC4107jM31714B = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (interfaceC4107jM31714B != null) {
                    ((C4111l) interfaceC4107jM31714B).resumeWith(Unit.f64582a);
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C6101n(Object obj, int i10) {
        this.f20584a = i10;
        this.f20585b = obj;
    }
}
