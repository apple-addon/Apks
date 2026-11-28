package Sb;

import Ck.C1037w;
import Sa.C2136j;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import java.time.LocalDate;
import kotlin.Unit;
import p202ja.C5107c;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2287t2 {

    /* JADX INFO: renamed from: Sb.t2$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20477a;

        static {
            int[] iArr = new int[T4.values().length];
            try {
                iArr[T4.RED_CARPET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.PLAYLIST_PLAYGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.PINS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[T4.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20477a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x0238  */
    /* JADX WARN: Code duplicated, block: B:95:0x025d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final LibraryState libraryState, final boolean z10, final N8.q qVar, InterfaceC6988n interfaceC6988n, final int i10) {
        String strS;
        String strS2;
        Integer numValueOf;
        String str;
        Integer num;
        String str2;
        C6994q c6994q;
        T4 t9;
        boolean z11;
        p506z0.S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(701845641);
        if ((((c6994qI.O(libraryState) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(qVar) ? 256 : 128)) & BR.forceLyricsButtonEnabled) != 146 || !c6994qI.j()) {
            c6994qI.P(-1423047902);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C2136j(2);
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            Object objD = J3.C.d(-1423043229, c6994qI, false);
            if (objD == c0912a) {
                if (libraryState == LibraryState.NORMAL) {
                    C5107c c5107c = C5107c.f60731a;
                    c5107c.getClass();
                    boolean zBooleanValue = ((Boolean) C5107c.f().d(C5107c.f60707C, Boolean.FALSE)).booleanValue();
                    c5107c.getClass();
                    CharSequence charSequence = (CharSequence) C5107c.f().d(C5107c.f60708D, "");
                    if (charSequence.length() == 0) {
                        charSequence = null;
                    }
                    String str3 = (String) charSequence;
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (str3.length() > 0) {
                        try {
                            z11 = !LocalDate.parse(str3).isAfter(LocalDate.now());
                        } catch (Exception unused) {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    C4153i.f51285a.getClass();
                    BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
                    if (bagConfigLastBagConfig != null && bagConfigLastBagConfig.getIsAnthemEnabled()) {
                        Qb.a.f15781a.getClass();
                        if (Qb.a.h()) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                            if (!C4153i.y(AppleMusicApplication.a.a()) && !zBooleanValue && !z11) {
                                t9 = T4.PLAYLIST_PLAYGROUND;
                            } else if (z10) {
                                t9 = T4.PINS;
                            } else {
                                t9 = T4.NONE;
                            }
                        } else if (z10) {
                            t9 = T4.PINS;
                        } else {
                            t9 = T4.NONE;
                        }
                    } else if (z10) {
                        t9 = T4.PINS;
                    } else {
                        t9 = T4.NONE;
                    }
                } else if (z10) {
                    t9 = T4.PINS;
                } else {
                    t9 = T4.NONE;
                }
                objD = C4.f.h(t9);
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            int i11 = a.f20477a[((T4) interfaceC7000t0.getValue()).ordinal()];
            if (i11 == 1) {
                c6994qI.P(-1164065396);
                c6994qI.P(-1423023068);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new C1037w(interfaceC7000t0, 1);
                    c6994qI.t(objA2);
                }
                aVar = (p308oi.a) objA2;
                c6994qI.Y(false);
                strS = O1.q.s(c6994qI, R.string.library_pin_tooltip_title);
                strS2 = O1.q.s(c6994qI, R.string.library_pin_tooltip_message);
                numValueOf = Integer.valueOf(R.drawable.bubbletip_pin);
                c6994qI.Y(false);
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        c6994qI.P(-1162764915);
                        c6994qI.P(-1422981117);
                        boolean zC = c6994qI.C(qVar);
                        Object objA3 = c6994qI.A();
                        if (zC || objA3 == c0912a) {
                            objA3 = new G5.k(qVar, 1, interfaceC7000t0);
                            c6994qI.t(objA3);
                        }
                        aVar = (p308oi.a) objA3;
                        c6994qI.Y(false);
                        strS = O1.q.s(c6994qI, R.string.library_pin_tooltip_title);
                        strS2 = O1.q.s(c6994qI, R.string.library_pin_tooltip_message);
                        numValueOf = Integer.valueOf(R.drawable.bubbletip_pin);
                        c6994qI.Y(false);
                    } else {
                        if (i11 != 4) {
                            throw J3.A.a(-1423023915, c6994qI, false);
                        }
                        c6994qI.P(-1162004361);
                        c6994qI.Y(false);
                        str2 = null;
                        str = null;
                        num = null;
                    }
                    if (((T4) interfaceC7000t0.getValue()) != T4.NONE) {
                        c6994q = c6994qI;
                        D0.a(aVar, str2, str, num, S.O0.h(O0.i.a.f14365a, 0.0f, E1.M.f(c6994qI, R.dimen.endMargin), 1), null, null, null, null, null, null, c6994q, 0, 2016);
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p(z10, qVar, i10) { // from class: Sb.s2

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ boolean f20453b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ N8.q f20454c;

                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                                boolean z12 = this.f20453b;
                                N8.q qVar2 = this.f20454c;
                                C2287t2.a(this.f20452a, z12, qVar2, (InterfaceC6988n) obj, iM);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                c6994qI.P(-1163691784);
                c6994qI.P(-1423007340);
                if (c6994qI.A() == c0912a) {
                    C5107c c5107c2 = C5107c.f60731a;
                    c5107c2.getClass();
                    p202ja.E0 e0F = C5107c.f();
                    O2.e.a<String> aVar2 = C5107c.f60708D;
                    CharSequence charSequence2 = (CharSequence) e0F.d(aVar2, "");
                    if (charSequence2.length() == 0) {
                        charSequence2 = null;
                    }
                    String str4 = (String) charSequence2;
                    if ((str4 != null ? str4 : "").length() == 0) {
                        String string = LocalDate.now().plusDays(((T4) interfaceC7000t0.getValue()).a()).toString();
                        c5107c2.getClass();
                        C5107c.f().h(aVar2, string);
                    }
                    c6994qI.t(Unit.f62964a);
                }
                Object objD2 = J3.C.d(-1422995692, c6994qI, false);
                if (objD2 == c0912a) {
                    objD2 = new Ba.N(interfaceC7000t0, 2);
                    c6994qI.t(objD2);
                }
                aVar = (p308oi.a) objD2;
                c6994qI.Y(false);
                strS = O1.q.s(c6994qI, R.string.playlist_create_bubbletip_title);
                strS2 = O1.q.s(c6994qI, R.string.playlist_create_bubbletip_message);
                numValueOf = Integer.valueOf(R.drawable.bubbletip_new_playlist);
                c6994qI.Y(false);
            }
            str = strS2;
            num = numValueOf;
            str2 = strS;
            if (((T4) interfaceC7000t0.getValue()) != T4.NONE) {
                c6994q = c6994qI;
                D0.a(aVar, str2, str, num, S.O0.h(O0.i.a.f14365a, 0.0f, E1.M.f(c6994qI, R.dimen.endMargin), 1), null, null, null, null, null, null, c6994q, 0, 2016);
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(z10, qVar, i10) { // from class: Sb.s2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ boolean f20453b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ N8.q f20454c;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        boolean z12 = this.f20453b;
                        N8.q qVar2 = this.f20454c;
                        C2287t2.a(this.f20452a, z12, qVar2, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, qVar, i10) { // from class: Sb.s2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f20453b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ N8.q f20454c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z12 = this.f20453b;
                    N8.q qVar2 = this.f20454c;
                    C2287t2.a(this.f20452a, z12, qVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
