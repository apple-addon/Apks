package p036bc;

import E1.M;
import O1.f;
import Rb.I;
import W8.b;
import W8.c;
import com.apple.android.music.R;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f35852a = new l(p.f35849a, a.f35853a, null, null, null, null, null, null, new f(34), null, null, new z(3, 3), -545259524, 1);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<c, InterfaceC6988n, Integer, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35853a = new a();

        /* JADX INFO: renamed from: bc.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0428a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f35854a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.f24804a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.f24805aa.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.f24807b.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.f24809c.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.f24810d.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[c.f24811dd.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[c.f24812e.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[c.f24813f.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[c.f24817k.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[c.f24819oc.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[c.tm.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[c.lsm6.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[c.lsm12.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[c.lsm7.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[c.lsm9.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                f35854a = iArr;
            }
        }

        @Override // p308oi.q
        public final b invoke(c cVar, InterfaceC6988n interfaceC6988n, Integer num) {
            b bVar;
            c cVar2 = cVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            interfaceC6988n2.P(698135635);
            if (cVar2 == null) {
                cVar2 = l.f35808H;
            }
            boolean zA = I.a(interfaceC6988n2);
            boolean zE = M.e(interfaceC6988n2, R.bool.is_portrait);
            switch (C0428a.f35854a[cVar2.ordinal()]) {
                case 1:
                    bVar = !zA ? new b(5.0f, 2.0f, 3.0f) : new b(5.0f, 2.0f, 2.0f);
                    break;
                case 2:
                    bVar = new b(5.0f, 2.0f, 2.0f);
                    break;
                case 3:
                    bVar = new b(5.0f, 1.0f, 5.0f);
                    break;
                case 4:
                    bVar = new b(6.0f, 1.0f, 6.0f);
                    break;
                case 5:
                    bVar = !zA ? new b(4.0f, 1.0f, 4.0f) : new b(3.25f, 1.0f, 4.0f);
                    break;
                case 6:
                    bVar = new b(3.25f, 1.0f, 4.0f);
                    break;
                case 7:
                    bVar = new b(7.0f, 1.0f, 7.0f);
                    break;
                case 8:
                    bVar = new b(4.0f, 1.0f, 4.0f);
                    break;
                case 9:
                    bVar = new b(7.0f, 1.0f, 7.0f);
                    break;
                case 10:
                    bVar = new b(3.0f, 1.0f, 3.0f);
                    break;
                case 11:
                    bVar = new b(2.0f, 1.0f, 2.0f);
                    break;
                case 12:
                case 13:
                    bVar = new b(6.0f, 1.0f, 6.0f);
                    break;
                case 14:
                    bVar = new b(7.0f, 1.0f, 7.0f);
                    break;
                case 15:
                    bVar = !zE ? new b(9.0f, 1.0f, 9.0f) : new b(6.0f, 1.0f, 6.0f);
                    break;
                default:
                    cVar2.name();
                    bVar = new b(2.0f, 1.0f, 2.0f);
                    break;
            }
            interfaceC6988n2.J();
            return bVar;
        }
    }
}
