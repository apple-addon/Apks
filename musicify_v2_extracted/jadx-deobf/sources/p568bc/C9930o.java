package p568bc;

import com.apple.android.music.playback.C13449BR;
import p295O1.C4292f;
import p466W8.C7425b;
import p466W8.EnumC7426c;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: bc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9930o {

    /* JADX INFO: renamed from: a */
    public static final C9927l f36401a;

    /* JADX INFO: renamed from: bc.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<EnumC7426c, InterfaceC25604n, Integer, C7425b> {

        /* JADX INFO: renamed from: a */
        public static final a f36402a = new a();

        /* JADX INFO: renamed from: bc.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26126a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f36403a;

            static {
                int[] iArr = new int[EnumC7426c.values().length];
                try {
                    iArr[EnumC7426c.f25134a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC7426c.f25135aa.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC7426c.f25137b.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC7426c.f25139c.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC7426c.f25140d.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC7426c.f25141dd.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC7426c.f25142e.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC7426c.f25143f.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EnumC7426c.f25147k.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[EnumC7426c.f25151oc.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[EnumC7426c.f25153tm.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[EnumC7426c.lsm6.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[EnumC7426c.lsm9.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[EnumC7426c.lsm12.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[EnumC7426c.lsm7.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                f36403a = iArr;
            }
        }

        @Override // p803oi.InterfaceC21238q
        public final C7425b invoke(EnumC7426c enumC7426c, InterfaceC25604n interfaceC25604n, Integer num) {
            C7425b c7425b;
            EnumC7426c enumC7426c2 = enumC7426c;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            interfaceC25604n2.mo31810P(-1263498605);
            if (enumC7426c2 == null) {
                enumC7426c2 = C9927l.f36361H;
            }
            switch (C26126a.f36403a[enumC7426c2.ordinal()]) {
                case 1:
                    c7425b = new C7425b(3.0f, 2.0f, 1.0f);
                    break;
                case 2:
                    c7425b = new C7425b(3.0f, 2.0f, 1.0f);
                    break;
                case 3:
                    c7425b = new C7425b(3.0f, 1.0f, 3.0f);
                    break;
                case 4:
                    c7425b = new C7425b(4.0f, 1.0f, 4.0f);
                    break;
                case 5:
                    c7425b = new C7425b(2.0f, 1.0f, 2.0f);
                    break;
                case 6:
                    c7425b = new C7425b(2.0f, 1.0f, 3.0f);
                    break;
                case 7:
                    c7425b = new C7425b(5.0f, 1.0f, 5.0f);
                    break;
                case 8:
                    c7425b = new C7425b(5.0f, 2.0f, 3.0f);
                    break;
                case 9:
                    c7425b = new C7425b(4.0f, 1.0f, 4.0f);
                    break;
                case 10:
                    c7425b = new C7425b(1.0f, 1.0f, 1.0f);
                    break;
                case 11:
                    c7425b = new C7425b(2.0f, 1.0f, 2.0f);
                    break;
                case 12:
                case 13:
                case 14:
                    c7425b = new C7425b(6.0f, 1.0f, 6.0f);
                    break;
                case 15:
                    c7425b = new C7425b(7.0f, 1.0f, 7.0f);
                    break;
                default:
                    enumC7426c2.name();
                    c7425b = new C7425b(2.0f, 1.0f, 2.0f);
                    break;
            }
            interfaceC25604n2.mo31804J();
            return c7425b;
        }
    }

    static {
        float f10 = 34;
        f36401a = new C9927l(C9929n.f36398a, a.f36402a, null, null, new C4292f(C13449BR.sourceData), new C4292f(353), new C4292f(f10), new C4292f(0), new C4292f(20), new C4292f(f10), new C4292f(24), null, -265074180, 1);
    }
}
