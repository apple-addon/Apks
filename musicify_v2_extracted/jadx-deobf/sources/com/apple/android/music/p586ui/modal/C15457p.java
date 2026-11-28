package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p379S1.C5684H;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p581cb.C10271u;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24133l;
import p920w0.C24149n;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15457p {
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m19259a(final InterfaceC21222a onDismissRequest, final C1852h c1852h, InterfaceC4280i interfaceC4280i, C1852h c1852h2, C1852h c1852h3, final C1852h c1852h4, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        C1852h c1852h5;
        int i14;
        int i15;
        C1852h c1852h6;
        int i16;
        InterfaceC4280i interfaceC4280i3;
        C25613q c25613q;
        final C1852h c1852h7;
        final C1852h c1852h8;
        final InterfaceC4280i interfaceC4280i4;
        C25550S0 c25550s0M31919a0;
        int i17;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1481214963);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    c1852h5 = c1852h2;
                    if (c25613qMo31819i.mo31797C(c1852h5)) {
                        i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        c1852h6 = c1852h3;
                        if (c25613qMo31819i.mo31797C(c1852h6)) {
                            i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((196608 & i10) != 0) {
                        if (c25613qMo31819i.mo31797C(c1852h4)) {
                            i17 = 131072;
                        } else {
                            i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((74899 & i12) == 74898 || !c25613qMo31819i.mo31820j()) {
                        if (i18 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            c1852h5 = null;
                        }
                        if (i15 != 0) {
                            c1852h6 = null;
                        }
                        C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                        long j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        int i19 = i12 & 8190;
                        int i20 = i12 << 3;
                        int i21 = i19 | (458752 & i20) | (i20 & 3670016);
                        C1852h c1852h9 = c1852h6;
                        C1852h c1852h10 = c1852h5;
                        c25613q = c25613qMo31819i;
                        InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                        C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i5, c1852h10, c1852h9, c1852h4, c8364g, j10, 0L, 0L, 0L, 0.0f, null, c25613q, i21, 0, 15888);
                        c1852h7 = c1852h9;
                        c1852h8 = c1852h10;
                        interfaceC4280i4 = interfaceC4280i5;
                    } else {
                        c25613qMo31819i.mo31803I();
                        c25613q = c25613qMo31819i;
                        interfaceC4280i4 = interfaceC4280i2;
                        c1852h8 = c1852h5;
                        c1852h7 = c1852h6;
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                C1852h c1852h11 = c1852h;
                                C1852h c1852h12 = c1852h4;
                                C15457p.m19259a(onDismissRequest, c1852h11, interfaceC4280i4, c1852h8, c1852h7, c1852h12, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i12 |= 24576;
                c1852h6 = c1852h3;
                if ((196608 & i10) != 0) {
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g2 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i110 = i12 & 8190;
                    int i22 = i12 << 3;
                    int i23 = i110 | (458752 & i22) | (i22 & 3670016);
                    C1852h c1852h11 = c1852h6;
                    C1852h c1852h12 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i6, c1852h12, c1852h11, c1852h4, c8364g2, j11, 0L, 0L, 0L, 0.0f, null, c25613q, i23, 0, 15888);
                    c1852h7 = c1852h11;
                    c1852h8 = c1852h12;
                    interfaceC4280i4 = interfaceC4280i6;
                } else {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g3 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i111 = i12 & 8190;
                    int i24 = i12 << 3;
                    int i25 = i111 | (458752 & i24) | (i24 & 3670016);
                    C1852h c1852h13 = c1852h6;
                    C1852h c1852h14 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i7, c1852h14, c1852h13, c1852h4, c8364g3, j12, 0L, 0L, 0L, 0.0f, null, c25613q, i25, 0, 15888);
                    c1852h7 = c1852h13;
                    c1852h8 = c1852h14;
                    interfaceC4280i4 = interfaceC4280i7;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h15 = c1852h;
                            C1852h c1852h16 = c1852h4;
                            C15457p.m19259a(onDismissRequest, c1852h15, interfaceC4280i4, c1852h8, c1852h7, c1852h16, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 3072;
            c1852h5 = c1852h2;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    c1852h6 = c1852h3;
                    if (c25613qMo31819i.mo31797C(c1852h6)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) != 0) {
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g4 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i112 = i12 & 8190;
                    int i26 = i12 << 3;
                    int i27 = i112 | (458752 & i26) | (i26 & 3670016);
                    C1852h c1852h15 = c1852h6;
                    C1852h c1852h16 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i8 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i8, c1852h16, c1852h15, c1852h4, c8364g4, j13, 0L, 0L, 0L, 0.0f, null, c25613q, i27, 0, 15888);
                    c1852h7 = c1852h15;
                    c1852h8 = c1852h16;
                    interfaceC4280i4 = interfaceC4280i8;
                } else {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g5 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j14 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i113 = i12 & 8190;
                    int i28 = i12 << 3;
                    int i29 = i113 | (458752 & i28) | (i28 & 3670016);
                    C1852h c1852h17 = c1852h6;
                    C1852h c1852h18 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i9 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i9, c1852h18, c1852h17, c1852h4, c8364g5, j14, 0L, 0L, 0L, 0.0f, null, c25613q, i29, 0, 15888);
                    c1852h7 = c1852h17;
                    c1852h8 = c1852h18;
                    interfaceC4280i4 = interfaceC4280i9;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h19 = c1852h;
                            C1852h c1852h110 = c1852h4;
                            C15457p.m19259a(onDismissRequest, c1852h19, interfaceC4280i4, c1852h8, c1852h7, c1852h110, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 24576;
            c1852h6 = c1852h3;
            if ((196608 & i10) != 0) {
                if (c25613qMo31819i.mo31797C(c1852h4)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g6 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j15 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i114 = i12 & 8190;
                int i210 = i12 << 3;
                int i211 = i114 | (458752 & i210) | (i210 & 3670016);
                C1852h c1852h19 = c1852h6;
                C1852h c1852h110 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i10, c1852h110, c1852h19, c1852h4, c8364g6, j15, 0L, 0L, 0L, 0.0f, null, c25613q, i211, 0, 15888);
                c1852h7 = c1852h19;
                c1852h8 = c1852h110;
                interfaceC4280i4 = interfaceC4280i10;
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g7 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j16 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i115 = i12 & 8190;
                int i212 = i12 << 3;
                int i213 = i115 | (458752 & i212) | (i212 & 3670016);
                C1852h c1852h111 = c1852h6;
                C1852h c1852h112 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i11 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i11, c1852h112, c1852h111, c1852h4, c8364g7, j16, 0L, 0L, 0L, 0.0f, null, c25613q, i213, 0, 15888);
                c1852h7 = c1852h111;
                c1852h8 = c1852h112;
                interfaceC4280i4 = interfaceC4280i11;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h113 = c1852h;
                        C1852h c1852h114 = c1852h4;
                        C15457p.m19259a(onDismissRequest, c1852h113, interfaceC4280i4, c1852h8, c1852h7, c1852h114, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                c1852h5 = c1852h2;
                if (c25613qMo31819i.mo31797C(c1852h5)) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    c1852h6 = c1852h3;
                    if (c25613qMo31819i.mo31797C(c1852h6)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) != 0) {
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g8 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j17 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i116 = i12 & 8190;
                    int i214 = i12 << 3;
                    int i215 = i116 | (458752 & i214) | (i214 & 3670016);
                    C1852h c1852h113 = c1852h6;
                    C1852h c1852h114 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i12 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i12, c1852h114, c1852h113, c1852h4, c8364g8, j17, 0L, 0L, 0L, 0.0f, null, c25613q, i215, 0, 15888);
                    c1852h7 = c1852h113;
                    c1852h8 = c1852h114;
                    interfaceC4280i4 = interfaceC4280i12;
                } else {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        c1852h5 = null;
                    }
                    if (i15 != 0) {
                        c1852h6 = null;
                    }
                    C8364g c8364g9 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                    long j18 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    int i117 = i12 & 8190;
                    int i216 = i12 << 3;
                    int i217 = i117 | (458752 & i216) | (i216 & 3670016);
                    C1852h c1852h115 = c1852h6;
                    C1852h c1852h116 = c1852h5;
                    c25613q = c25613qMo31819i;
                    InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                    C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i13, c1852h116, c1852h115, c1852h4, c8364g9, j18, 0L, 0L, 0L, 0.0f, null, c25613q, i217, 0, 15888);
                    c1852h7 = c1852h115;
                    c1852h8 = c1852h116;
                    interfaceC4280i4 = interfaceC4280i13;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h117 = c1852h;
                            C1852h c1852h118 = c1852h4;
                            C15457p.m19259a(onDismissRequest, c1852h117, interfaceC4280i4, c1852h8, c1852h7, c1852h118, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 24576;
            c1852h6 = c1852h3;
            if ((196608 & i10) != 0) {
                if (c25613qMo31819i.mo31797C(c1852h4)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g10 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j19 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i118 = i12 & 8190;
                int i218 = i12 << 3;
                int i219 = i118 | (458752 & i218) | (i218 & 3670016);
                C1852h c1852h117 = c1852h6;
                C1852h c1852h118 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i14 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i14, c1852h118, c1852h117, c1852h4, c8364g10, j19, 0L, 0L, 0L, 0.0f, null, c25613q, i219, 0, 15888);
                c1852h7 = c1852h117;
                c1852h8 = c1852h118;
                interfaceC4280i4 = interfaceC4280i14;
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g11 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j110 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i119 = i12 & 8190;
                int i2110 = i12 << 3;
                int i2111 = i119 | (458752 & i2110) | (i2110 & 3670016);
                C1852h c1852h119 = c1852h6;
                C1852h c1852h1110 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i15 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i15, c1852h1110, c1852h119, c1852h4, c8364g11, j110, 0L, 0L, 0L, 0.0f, null, c25613q, i2111, 0, 15888);
                c1852h7 = c1852h119;
                c1852h8 = c1852h1110;
                interfaceC4280i4 = interfaceC4280i15;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h1111 = c1852h;
                        C1852h c1852h1112 = c1852h4;
                        C15457p.m19259a(onDismissRequest, c1852h1111, interfaceC4280i4, c1852h8, c1852h7, c1852h1112, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        c1852h5 = c1852h2;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                c1852h6 = c1852h3;
                if (c25613qMo31819i.mo31797C(c1852h6)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((196608 & i10) != 0) {
                if (c25613qMo31819i.mo31797C(c1852h4)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g12 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j111 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i1110 = i12 & 8190;
                int i2112 = i12 << 3;
                int i2113 = i1110 | (458752 & i2112) | (i2112 & 3670016);
                C1852h c1852h1111 = c1852h6;
                C1852h c1852h1112 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i16, c1852h1112, c1852h1111, c1852h4, c8364g12, j111, 0L, 0L, 0L, 0.0f, null, c25613q, i2113, 0, 15888);
                c1852h7 = c1852h1111;
                c1852h8 = c1852h1112;
                interfaceC4280i4 = interfaceC4280i16;
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    c1852h5 = null;
                }
                if (i15 != 0) {
                    c1852h6 = null;
                }
                C8364g c8364g13 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
                long j112 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                int i1111 = i12 & 8190;
                int i2114 = i12 << 3;
                int i2115 = i1111 | (458752 & i2114) | (i2114 & 3670016);
                C1852h c1852h1113 = c1852h6;
                C1852h c1852h1114 = c1852h5;
                c25613q = c25613qMo31819i;
                InterfaceC4280i interfaceC4280i17 = interfaceC4280i3;
                C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i17, c1852h1114, c1852h1113, c1852h4, c8364g13, j112, 0L, 0L, 0L, 0.0f, null, c25613q, i2115, 0, 15888);
                c1852h7 = c1852h1113;
                c1852h8 = c1852h1114;
                interfaceC4280i4 = interfaceC4280i17;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h1115 = c1852h;
                        C1852h c1852h1116 = c1852h4;
                        C15457p.m19259a(onDismissRequest, c1852h1115, interfaceC4280i4, c1852h8, c1852h7, c1852h1116, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 24576;
        c1852h6 = c1852h3;
        if ((196608 & i10) != 0) {
            if (c25613qMo31819i.mo31797C(c1852h4)) {
                i17 = 131072;
            } else {
                i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((74899 & i12) == 74898) {
            if (i18 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                c1852h5 = null;
            }
            if (i15 != 0) {
                c1852h6 = null;
            }
            C8364g c8364g14 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
            long j113 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
            int i1112 = i12 & 8190;
            int i2116 = i12 << 3;
            int i2117 = i1112 | (458752 & i2116) | (i2116 & 3670016);
            C1852h c1852h1115 = c1852h6;
            C1852h c1852h1116 = c1852h5;
            c25613q = c25613qMo31819i;
            InterfaceC4280i interfaceC4280i18 = interfaceC4280i3;
            C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i18, c1852h1116, c1852h1115, c1852h4, c8364g14, j113, 0L, 0L, 0L, 0.0f, null, c25613q, i2117, 0, 15888);
            c1852h7 = c1852h1115;
            c1852h8 = c1852h1116;
            interfaceC4280i4 = interfaceC4280i18;
        } else {
            if (i18 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                c1852h5 = null;
            }
            if (i15 != 0) {
                c1852h6 = null;
            }
            C8364g c8364g15 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a;
            long j114 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
            int i1113 = i12 & 8190;
            int i2118 = i12 << 3;
            int i2119 = i1113 | (458752 & i2118) | (i2118 & 3670016);
            C1852h c1852h1117 = c1852h6;
            C1852h c1852h1118 = c1852h5;
            c25613q = c25613qMo31819i;
            InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
            C24149n.m30406a(onDismissRequest, c1852h, interfaceC4280i19, c1852h1118, c1852h1117, c1852h4, c8364g15, j114, 0L, 0L, 0L, 0.0f, null, c25613q, i2119, 0, 15888);
            c1852h7 = c1852h1117;
            c1852h8 = c1852h1118;
            interfaceC4280i4 = interfaceC4280i19;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h1119 = c1852h;
                    C1852h c1852h11110 = c1852h4;
                    C15457p.m19259a(onDismissRequest, c1852h1119, interfaceC4280i4, c1852h8, c1852h7, c1852h11110, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m19260b(InterfaceC21222a onDismissRequest, InterfaceC4280i interfaceC4280i, C5684H c5684h, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        int i13;
        C5684H c5684h2;
        int i14;
        int i15;
        C1852h c1852h4;
        int i16;
        InterfaceC4280i interfaceC4280i2;
        C5684H c5684h3;
        C5684H c5684h4;
        InterfaceC4280i interfaceC4280i3;
        C1852h c1852h5;
        C25550S0 c25550s0M31919a0;
        int i17;
        int i18;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1265588062);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    c5684h2 = c5684h;
                    if (c25613qMo31819i.mo31809O(c5684h2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h)) {
                        i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i18 = 1024;
                    }
                    i12 |= i18;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        c1852h4 = c1852h2;
                        if (c25613qMo31819i.mo31797C(c1852h4)) {
                            i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((196608 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(c1852h3)) {
                            i17 = 131072;
                        } else {
                            i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((74899 & i12) == 74898 || !c25613qMo31819i.mo31820j()) {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i2 = interfaceC4280i;
                        }
                        if (i13 != 0) {
                            c5684h3 = new C5684H(7, false, false);
                        } else {
                            c5684h3 = c5684h2;
                        }
                        if (i15 != 0) {
                            c1852h4 = null;
                        }
                        int i20 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                        InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                        C5684H c5684h5 = c5684h3;
                        C24133l.m30392d(onDismissRequest, interfaceC4280i4, c5684h5, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i20, 0);
                        c5684h4 = c5684h5;
                        interfaceC4280i3 = interfaceC4280i4;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC4280i3 = interfaceC4280i;
                        c5684h4 = c5684h2;
                    }
                    c1852h5 = c1852h4;
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
                    }
                }
                i12 |= 24576;
                c1852h4 = c1852h2;
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h3)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i21 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                    C5684H c5684h6 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i5, c5684h6, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i21, 0);
                    c5684h4 = c5684h6;
                    interfaceC4280i3 = interfaceC4280i5;
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i22 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
                    C5684H c5684h7 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i6, c5684h7, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i22, 0);
                    c5684h4 = c5684h7;
                    interfaceC4280i3 = interfaceC4280i6;
                }
                c1852h5 = c1852h4;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
                }
            }
            i12 |= C13449BR.showDescription;
            c5684h2 = c5684h;
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    c1852h4 = c1852h2;
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h3)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i23 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
                    C5684H c5684h8 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i7, c5684h8, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i23, 0);
                    c5684h4 = c5684h8;
                    interfaceC4280i3 = interfaceC4280i7;
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i24 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
                    C5684H c5684h9 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i8, c5684h9, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i24, 0);
                    c5684h4 = c5684h9;
                    interfaceC4280i3 = interfaceC4280i8;
                }
                c1852h5 = c1852h4;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
                }
            }
            i12 |= 24576;
            c1852h4 = c1852h2;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h3)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i25 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
                C5684H c5684h10 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i9, c5684h10, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i25, 0);
                c5684h4 = c5684h10;
                interfaceC4280i3 = interfaceC4280i9;
            } else {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i26 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i10 = interfaceC4280i2;
                C5684H c5684h11 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i10, c5684h11, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i26, 0);
                c5684h4 = c5684h11;
                interfaceC4280i3 = interfaceC4280i10;
            }
            c1852h5 = c1852h4;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
            }
        }
        i12 |= 48;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                c5684h2 = c5684h;
                if (c25613qMo31819i.mo31809O(c5684h2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    c1852h4 = c1852h2;
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h3)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i27 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i11 = interfaceC4280i2;
                    C5684H c5684h12 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i11, c5684h12, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i27, 0);
                    c5684h4 = c5684h12;
                    interfaceC4280i3 = interfaceC4280i11;
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i2 = interfaceC4280i;
                    }
                    if (i13 != 0) {
                        c5684h3 = new C5684H(7, false, false);
                    } else {
                        c5684h3 = c5684h2;
                    }
                    if (i15 != 0) {
                        c1852h4 = null;
                    }
                    int i28 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    InterfaceC4280i interfaceC4280i12 = interfaceC4280i2;
                    C5684H c5684h13 = c5684h3;
                    C24133l.m30392d(onDismissRequest, interfaceC4280i12, c5684h13, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i28, 0);
                    c5684h4 = c5684h13;
                    interfaceC4280i3 = interfaceC4280i12;
                }
                c1852h5 = c1852h4;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
                }
            }
            i12 |= 24576;
            c1852h4 = c1852h2;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h3)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i29 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i13 = interfaceC4280i2;
                C5684H c5684h14 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i13, c5684h14, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i29, 0);
                c5684h4 = c5684h14;
                interfaceC4280i3 = interfaceC4280i13;
            } else {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i210 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i14 = interfaceC4280i2;
                C5684H c5684h15 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i14, c5684h15, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i210, 0);
                c5684h4 = c5684h15;
                interfaceC4280i3 = interfaceC4280i14;
            }
            c1852h5 = c1852h4;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
            }
        }
        i12 |= C13449BR.showDescription;
        c5684h2 = c5684h;
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i12 |= i18;
        }
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                c1852h4 = c1852h2;
                if (c25613qMo31819i.mo31797C(c1852h4)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h3)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i211 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i15 = interfaceC4280i2;
                C5684H c5684h16 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i15, c5684h16, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i211, 0);
                c5684h4 = c5684h16;
                interfaceC4280i3 = interfaceC4280i15;
            } else {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i2 = interfaceC4280i;
                }
                if (i13 != 0) {
                    c5684h3 = new C5684H(7, false, false);
                } else {
                    c5684h3 = c5684h2;
                }
                if (i15 != 0) {
                    c1852h4 = null;
                }
                int i212 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                InterfaceC4280i interfaceC4280i16 = interfaceC4280i2;
                C5684H c5684h17 = c5684h3;
                C24133l.m30392d(onDismissRequest, interfaceC4280i16, c5684h17, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i212, 0);
                c5684h4 = c5684h17;
                interfaceC4280i3 = interfaceC4280i16;
            }
            c1852h5 = c1852h4;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
            }
        }
        i12 |= 24576;
        c1852h4 = c1852h2;
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h3)) {
                i17 = 131072;
            } else {
                i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((74899 & i12) == 74898) {
            if (i19 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i2 = interfaceC4280i;
            }
            if (i13 != 0) {
                c5684h3 = new C5684H(7, false, false);
            } else {
                c5684h3 = c5684h2;
            }
            if (i15 != 0) {
                c1852h4 = null;
            }
            int i213 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
            InterfaceC4280i interfaceC4280i17 = interfaceC4280i2;
            C5684H c5684h18 = c5684h3;
            C24133l.m30392d(onDismissRequest, interfaceC4280i17, c5684h18, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i213, 0);
            c5684h4 = c5684h18;
            interfaceC4280i3 = interfaceC4280i17;
        } else {
            if (i19 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i2 = interfaceC4280i;
            }
            if (i13 != 0) {
                c5684h3 = new C5684H(7, false, false);
            } else {
                c5684h3 = c5684h2;
            }
            if (i15 != 0) {
                c1852h4 = null;
            }
            int i214 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
            InterfaceC4280i interfaceC4280i18 = interfaceC4280i2;
            C5684H c5684h19 = c5684h3;
            C24133l.m30392d(onDismissRequest, interfaceC4280i18, c5684h19, C1853i.m3073c(2141516456, true, new C15454o(c1852h, c1852h4, c1852h3), c25613qMo31819i), c25613qMo31819i, i214, 0);
            c5684h4 = c5684h19;
            interfaceC4280i3 = interfaceC4280i18;
        }
        c1852h5 = c1852h4;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10271u(onDismissRequest, interfaceC4280i3, c5684h4, c1852h, c1852h5, c1852h3, i10, i11);
        }
    }
}
