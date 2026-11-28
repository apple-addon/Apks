package p036bc;

import O1.f;
import Rb.I;
import W8.b;
import W8.c;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f35843a = new l(m.f35840a, a.f35844a, new f(20), new f(12), null, null, null, null, null, null, null, null, -16, 1);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<c, InterfaceC6988n, Integer, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35844a = new a();

        /* JADX INFO: renamed from: bc.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0425a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f35845a;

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
                    iArr[c.lsm7.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[c.lsm9.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[c.lsm12.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                f35845a = iArr;
            }
        }

        @Override // p308oi.q
        public final b invoke(c cVar, InterfaceC6988n interfaceC6988n, Integer num) {
            b bVar;
            c cVar2 = cVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            interfaceC6988n2.P(-96832077);
            if (cVar2 == null) {
                cVar2 = l.f35808H;
            }
            boolean zA = I.a(interfaceC6988n2);
            switch (C0425a.f35845a[cVar2.ordinal()]) {
                case 1:
                    bVar = new b(1.0f, 1.0f, 1.0f);
                    break;
                case 2:
                    bVar = new b(1.0f, 1.0f, 1.0f);
                    break;
                case 3:
                    bVar = new b(2.0f, 1.0f, 2.0f);
                    break;
                case 4:
                    bVar = new b(3.0f, 1.0f, 3.0f);
                    break;
                case 5:
                    bVar = !zA ? new b(4.0f, 3.0f, 2.0f) : new b(1.25f, 1.0f, 1.0f);
                    break;
                case 6:
                    bVar = new b(1.25f, 1.0f, 3.0f);
                    break;
                case 7:
                    bVar = new b(3.3f, 1.0f, 3.0f);
                    break;
                case 8:
                    bVar = new b(3.0f, 2.0f, 2.0f);
                    break;
                case 9:
                    bVar = new b(3.0f, 1.0f, 3.0f);
                    break;
                case 10:
                    bVar = new b(1.0f, 1.0f, 1.0f);
                    break;
                case 11:
                    bVar = new b(2.0f, 1.0f, 2.0f);
                    break;
                case 12:
                case 13:
                case 14:
                    bVar = new b(3.0f, 1.0f, 3.0f);
                    break;
                case 15:
                    bVar = new b(4.0f, 1.0f, 4.0f);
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
