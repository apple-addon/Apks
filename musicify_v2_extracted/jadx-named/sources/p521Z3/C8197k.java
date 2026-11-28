package p521Z3;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p047C3.C0506U;
import p134G4.C1506B;
import p134G4.C1514J;
import p134G4.C1519a;
import p134G4.C1522d;
import p134G4.C1525g;
import p134G4.C1527i;
import p149Gj.C1710a;
import p155H4.C1895c;
import p175I4.C2258a;
import p195J3.C2523s;
import p195J3.C2525t;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p543a4.C8408a;
import p562b4.C9780b;
import p575c4.C10133a;
import p595d4.C18049a;
import p614e4.C18237b;
import p633f4.C18388b;
import p652g4.C18668b;
import p665h4.C18870a;
import p845r4.C22913b;
import p866s4.C23023d;
import p877t4.C23269d;
import p877t4.C23272g;
import p891u4.C23414c;
import p909v4.C23641a;
import p924w4.C24299e;

/* JADX INFO: renamed from: Z3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8197k implements InterfaceC8204r {

    /* JADX INFO: renamed from: g */
    public static final int[] f28493g = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: h */
    public static final a f28494h = new a(new C2523s());

    /* JADX INFO: renamed from: j */
    public static final a f28495j = new a(new C2525t());

    /* JADX INFO: renamed from: a */
    public C6809l0 f28496a;

    /* JADX INFO: renamed from: e */
    public int f28500e;

    /* JADX INFO: renamed from: f */
    public int f28501f;

    /* JADX INFO: renamed from: c */
    public C24299e f28498c = new C24299e();

    /* JADX INFO: renamed from: b */
    public boolean f28497b = true;

    /* JADX INFO: renamed from: d */
    public int f28499d = 3;

    /* JADX INFO: renamed from: Z3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC26078a f28502a;

        /* JADX INFO: renamed from: b */
        public final AtomicBoolean f28503b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: Z3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC26078a {
            /* JADX INFO: renamed from: a */
            Constructor<? extends InterfaceC8200n> mo4030a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC26078a interfaceC26078a) {
            this.f28502a = interfaceC26078a;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC8200n m10734a(Object... objArr) {
            Constructor<? extends InterfaceC8200n> constructorMo4030a;
            synchronized (this.f28503b) {
                try {
                    if (!this.f28503b.get()) {
                        try {
                            constructorMo4030a = this.f28502a.mo4030a();
                        } catch (ClassNotFoundException unused) {
                            this.f28503b.set(true);
                            constructorMo4030a = null;
                        } catch (Exception e10) {
                            throw new RuntimeException("Error instantiating extension", e10);
                        }
                    }
                    constructorMo4030a = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (constructorMo4030a == null) {
                return null;
            }
            try {
                return constructorMo4030a.newInstance(objArr);
            } catch (Exception e11) {
                throw new IllegalStateException("Unexpected error creating extractor", e11);
            }
        }
    }

    @Override // p521Z3.InterfaceC8204r
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC8200n[] mo10732a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f28493g;
            arrayList = new ArrayList(21);
            List<String> list = map.get("Content-Type");
            int iM2901o = C1710a.m2901o((list == null || list.isEmpty()) ? null : list.get(0));
            if (iM2901o != -1) {
                m10733b(iM2901o, arrayList);
            }
            int iM2902p = C1710a.m2902p(uri);
            if (iM2902p != -1 && iM2902p != iM2901o) {
                m10733b(iM2902p, arrayList);
            }
            for (int i10 = 0; i10 < 21; i10++) {
                int i11 = iArr[i10];
                if (i11 != iM2901o && i11 != iM2902p) {
                    m10733b(i11, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC8200n[]) arrayList.toArray(new InterfaceC8200n[0]);
    }

    /* JADX INFO: renamed from: b */
    public final void m10733b(int i10, ArrayList arrayList) {
        switch (i10) {
            case 0:
                arrayList.add(new C1519a());
                break;
            case 1:
                arrayList.add(new C1522d());
                break;
            case 2:
                arrayList.add(new C1525g());
                break;
            case 3:
                arrayList.add(new C8408a());
                break;
            case 4:
                InterfaceC8200n interfaceC8200nM10734a = f28494h.m10734a(0);
                if (interfaceC8200nM10734a == null) {
                    arrayList.add(new C18237b());
                } else {
                    arrayList.add(interfaceC8200nM10734a);
                }
                break;
            case 5:
                arrayList.add(new C18388b());
                break;
            case 6:
                arrayList.add(new C22913b(this.f28498c, this.f28497b ? 0 : 2));
                break;
            case 7:
                arrayList.add(new C23023d(0));
                break;
            case 8:
                C24299e c24299e = this.f28498c;
                int i11 = this.f28499d;
                int i12 = (i11 & 1) != 0 ? 64 : 0;
                if ((i11 & 2) != 0) {
                    i12 |= 128;
                }
                int i13 = (this.f28497b ? 0 : 32) | i12;
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                arrayList.add(new C23269d(c24299e, i13, null, C6809l0.f23112e));
                C24299e c24299e2 = this.f28498c;
                int i14 = this.f28499d;
                int i15 = (i14 & 1) == 0 ? 0 : 32;
                if ((2 & i14) != 0) {
                    i15 |= 128;
                }
                arrayList.add(new C23272g(c24299e2, i15 | (this.f28497b ? 0 : 16)));
                break;
            case 9:
                arrayList.add(new C23414c());
                break;
            case 10:
                arrayList.add(new C1506B());
                break;
            case 11:
                if (this.f28496a == null) {
                    AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                    this.f28496a = C6809l0.f23112e;
                }
                arrayList.add(new C1514J(1, !this.f28497b ? 1 : 0, this.f28498c, new C0506U(0L), new C1527i(0, this.f28496a)));
                break;
            case 12:
                arrayList.add(new C1895c());
                break;
            case 14:
                arrayList.add(new C18870a(this.f28500e));
                break;
            case 15:
                InterfaceC8200n interfaceC8200nM10734a2 = f28495j.m10734a(new Object[0]);
                if (interfaceC8200nM10734a2 != null) {
                    arrayList.add(interfaceC8200nM10734a2);
                }
                break;
            case 16:
                arrayList.add(new C9780b(!this.f28497b ? 1 : 0, this.f28498c));
                break;
            case 17:
                arrayList.add(new C23641a());
                break;
            case 18:
                arrayList.add(new C2258a());
                break;
            case 19:
                arrayList.add(new C18049a());
                break;
            case 20:
                arrayList.add(new C18668b(this.f28501f));
                break;
            case 21:
                arrayList.add(new C10133a());
                break;
        }
    }

    @Override // p521Z3.InterfaceC8204r
    public final synchronized InterfaceC8200n[] createExtractors() {
        return mo10732a(Uri.EMPTY, new HashMap());
    }
}
