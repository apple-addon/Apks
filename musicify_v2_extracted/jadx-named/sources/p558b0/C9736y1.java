package p558b0;

import bi.C10083v;
import java.util.ArrayList;
import java.util.List;
import p089E1.C0952L;
import p089E1.C0977l;
import p089E1.C0979n;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0975j;
import p424U5.C6637V;
import p807p0.C21353p0;
import p807p0.C21373z0;

/* JADX INFO: renamed from: b0.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9736y1 {

    /* JADX INFO: renamed from: a */
    public final C9641U0 f35309a;

    /* JADX INFO: renamed from: b */
    public final C21353p0 f35310b;

    /* JADX INFO: renamed from: c */
    public final C0952L f35311c;

    /* JADX INFO: renamed from: d */
    public final boolean f35312d;

    /* JADX INFO: renamed from: e */
    public final boolean f35313e;

    /* JADX INFO: renamed from: f */
    public final C21373z0 f35314f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC0942B f35315g;

    /* JADX INFO: renamed from: h */
    public final C9657Z1 f35316h;

    /* JADX INFO: renamed from: i */
    public final C9591D0 f35317i;

    /* JADX INFO: renamed from: j */
    public final C9627P0.a f35318j;

    /* JADX INFO: renamed from: k */
    public final C6637V f35319k;

    /* JADX INFO: renamed from: l */
    public final int f35320l;

    /* JADX INFO: renamed from: b0.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35321a;

        static {
            int[] iArr = new int[EnumC9621N0.values().length];
            try {
                iArr[EnumC9621N0.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9621N0.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9621N0.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC9621N0.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC9621N0.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC9621N0.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC9621N0.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC9621N0.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC9621N0.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC9621N0.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC9621N0.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC9621N0.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC9621N0.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC9621N0.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC9621N0.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC9621N0.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC9621N0.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC9621N0.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC9621N0.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC9621N0.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC9621N0.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC9621N0.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC9621N0.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC9621N0.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC9621N0.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC9621N0.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC9621N0.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC9621N0.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC9621N0.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC9621N0.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC9621N0.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC9621N0.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC9621N0.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC9621N0.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC9621N0.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC9621N0.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC9621N0.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC9621N0.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC9621N0.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC9621N0.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC9621N0.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[EnumC9621N0.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f35321a = iArr;
        }
    }

    public C9736y1() {
        throw null;
    }

    public C9736y1(C9641U0 c9641u0, C21353p0 c21353p0, C0952L c0952l, boolean z10, boolean z11, C21373z0 c21373z0, InterfaceC0942B interfaceC0942B, C9657Z1 c9657z1, C9591D0 c9591d0, C6637V c6637v, int i10) {
        C9627P0.a aVar = C9627P0.f34865a;
        this.f35309a = c9641u0;
        this.f35310b = c21353p0;
        this.f35311c = c0952l;
        this.f35312d = z10;
        this.f35313e = z11;
        this.f35314f = c21373z0;
        this.f35315g = interfaceC0942B;
        this.f35316h = c9657z1;
        this.f35317i = c9591d0;
        this.f35318j = aVar;
        this.f35319k = c6637v;
        this.f35320l = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m14041a(List<? extends InterfaceC0975j> list) {
        C0977l c0977l = this.f35309a.f34920d;
        ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
        arrayListM14428O0.add(0, new C0979n());
        this.f35319k.invoke(c0977l.m1686a(arrayListM14428O0));
    }
}
