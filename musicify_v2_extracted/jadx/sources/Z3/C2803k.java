package Z3;

import C3.U;
import G4.C1133a;
import G4.C1136d;
import G4.C1139g;
import G4.C1141i;
import Gj.C1149a;
import J3.C1361s;
import J3.C1362t;
import Uf.l0;
import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Z3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2803k implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f28096g = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f28097h = new a(new C1361s());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f28098j = new a(new C1362t());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f28099a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28104f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p450w4.e f28101c = new p450w4.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28100b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28102d = 3;

    /* JADX INFO: renamed from: Z3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0312a f28105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f28106b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: Z3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0312a {
            Constructor<? extends InterfaceC2806n> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0312a interfaceC0312a) {
            this.f28105a = interfaceC0312a;
        }

        public final InterfaceC2806n a(Object... objArr) {
            Constructor<? extends InterfaceC2806n> constructorA;
            synchronized (this.f28106b) {
                if (!this.f28106b.get()) {
                    try {
                        constructorA = this.f28105a.a();
                    } catch (ClassNotFoundException unused) {
                        this.f28106b.set(true);
                        constructorA = null;
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating extension", e10);
                    }
                }
                constructorA = null;
            }
            if (constructorA == null) {
                return null;
            }
            try {
                return constructorA.newInstance(objArr);
            } catch (Exception e11) {
                throw new IllegalStateException("Unexpected error creating extractor", e11);
            }
        }
    }

    @Override // Z3.r
    public final synchronized InterfaceC2806n[] a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f28096g;
            arrayList = new ArrayList(21);
            List<String> list = map.get("Content-Type");
            int iO = C1149a.o((list == null || list.isEmpty()) ? null : list.get(0));
            if (iO != -1) {
                b(iO, arrayList);
            }
            int iP = C1149a.p(uri);
            if (iP != -1 && iP != iO) {
                b(iP, arrayList);
            }
            for (int i10 = 0; i10 < 21; i10++) {
                int i11 = iArr[i10];
                if (i11 != iO && i11 != iP) {
                    b(i11, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC2806n[]) arrayList.toArray(new InterfaceC2806n[0]);
    }

    public final void b(int i10, ArrayList arrayList) {
        switch (i10) {
            case 0:
                arrayList.add(new C1133a());
                break;
            case 1:
                arrayList.add(new C1136d());
                break;
            case 2:
                arrayList.add(new C1139g());
                break;
            case 3:
                arrayList.add(new p006a4.a());
                break;
            case 4:
                InterfaceC2806n interfaceC2806nA = f28097h.a(0);
                if (interfaceC2806nA == null) {
                    arrayList.add(new p094e4.b());
                } else {
                    arrayList.add(interfaceC2806nA);
                }
                break;
            case 5:
                arrayList.add(new p115f4.b());
                break;
            case 6:
                arrayList.add(new p354r4.b(this.f28101c, this.f28100b ? 0 : 2));
                break;
            case 7:
                arrayList.add(new p375s4.d(0));
                break;
            case 8:
                p450w4.e eVar = this.f28101c;
                int i11 = this.f28102d;
                int i12 = (i11 & 1) != 0 ? 64 : 0;
                if ((i11 & 2) != 0) {
                    i12 |= 128;
                }
                int i13 = (this.f28100b ? 0 : 32) | i12;
                Uf.E.b bVar = Uf.E.f22670b;
                arrayList.add(new p394t4.d(eVar, i13, null, l0.f22820e));
                p450w4.e eVar2 = this.f28101c;
                int i14 = this.f28102d;
                int i15 = (i14 & 1) == 0 ? 0 : 32;
                if ((2 & i14) != 0) {
                    i15 |= 128;
                }
                arrayList.add(new p394t4.g(eVar2, i15 | (this.f28100b ? 0 : 16)));
                break;
            case 9:
                arrayList.add(new p414u4.c());
                break;
            case 10:
                arrayList.add(new G4.B());
                break;
            case 11:
                if (this.f28099a == null) {
                    Uf.E.b bVar2 = Uf.E.f22670b;
                    this.f28099a = l0.f22820e;
                }
                arrayList.add(new G4.J(1, !this.f28100b ? 1 : 0, this.f28101c, new U(0L), new C1141i(0, this.f28099a)));
                break;
            case 12:
                arrayList.add(new H4.c());
                break;
            case 14:
                arrayList.add(new p156h4.a(this.f28103e));
                break;
            case 15:
                InterfaceC2806n interfaceC2806nA2 = f28098j.a(new Object[0]);
                if (interfaceC2806nA2 != null) {
                    arrayList.add(interfaceC2806nA2);
                }
                break;
            case 16:
                arrayList.add(new p028b4.b(!this.f28100b ? 1 : 0, this.f28101c));
                break;
            case 17:
                arrayList.add(new p432v4.a());
                break;
            case 18:
                arrayList.add(new I4.a());
                break;
            case 19:
                arrayList.add(new p072d4.a());
                break;
            case 20:
                arrayList.add(new p136g4.b(this.f28104f));
                break;
            case 21:
                arrayList.add(new p050c4.a());
                break;
        }
    }

    @Override // Z3.r
    public final synchronized InterfaceC2806n[] createExtractors() {
        return a(Uri.EMPTY, new HashMap());
    }
}
