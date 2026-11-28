package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p057cb.C3189u;
import p446w0.C6442l;
import p446w0.C6456n;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4116p {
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
    public static final void a(final p308oi.a onDismissRequest, final H0.h hVar, O0.i iVar, H0.h hVar2, H0.h hVar3, final H0.h hVar4, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        H0.h hVar5;
        int i14;
        int i15;
        H0.h hVar6;
        int i16;
        O0.i iVar3;
        C6994q c6994q;
        final H0.h hVar7;
        final H0.h hVar8;
        final O0.i iVar4;
        p506z0.S0 s0A0;
        int i17;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(1481214963);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(hVar) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    hVar5 = hVar2;
                    if (c6994qI.C(hVar5)) {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        hVar6 = hVar3;
                        if (c6994qI.C(hVar6)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((196608 & i10) != 0) {
                        if (c6994qI.C(hVar4)) {
                            i17 = 131072;
                        } else {
                            i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((74899 & i12) == 74898 || !c6994qI.j()) {
                        if (i18 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            hVar5 = null;
                        }
                        if (i15 != 0) {
                            hVar6 = null;
                        }
                        p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                        long j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                        int i19 = i12 & 8190;
                        int i20 = i12 << 3;
                        int i21 = i19 | (458752 & i20) | (i20 & 3670016);
                        H0.h hVar9 = hVar6;
                        H0.h hVar10 = hVar5;
                        c6994q = c6994qI;
                        O0.i iVar5 = iVar3;
                        C6456n.a(onDismissRequest, hVar, iVar5, hVar10, hVar9, hVar4, gVar, j10, 0L, 0L, 0L, 0.0f, null, c6994q, i21, 0, 15888);
                        hVar7 = hVar9;
                        hVar8 = hVar10;
                        iVar4 = iVar5;
                    } else {
                        c6994qI.I();
                        c6994q = c6994qI;
                        iVar4 = iVar2;
                        hVar8 = hVar5;
                        hVar7 = hVar6;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                H0.h hVar11 = hVar;
                                H0.h hVar12 = hVar4;
                                C4116p.a(onDismissRequest, hVar11, iVar4, hVar8, hVar7, hVar12, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 24576;
                hVar6 = hVar3;
                if ((196608 & i10) != 0) {
                    if (c6994qI.C(hVar4)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar2 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i110 = i12 & 8190;
                    int i22 = i12 << 3;
                    int i23 = i110 | (458752 & i22) | (i22 & 3670016);
                    H0.h hVar11 = hVar6;
                    H0.h hVar12 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar6 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar6, hVar12, hVar11, hVar4, gVar2, j11, 0L, 0L, 0L, 0.0f, null, c6994q, i23, 0, 15888);
                    hVar7 = hVar11;
                    hVar8 = hVar12;
                    iVar4 = iVar6;
                } else {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar3 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i111 = i12 & 8190;
                    int i24 = i12 << 3;
                    int i25 = i111 | (458752 & i24) | (i24 & 3670016);
                    H0.h hVar13 = hVar6;
                    H0.h hVar14 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar7 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar7, hVar14, hVar13, hVar4, gVar3, j12, 0L, 0L, 0L, 0.0f, null, c6994q, i25, 0, 15888);
                    hVar7 = hVar13;
                    hVar8 = hVar14;
                    iVar4 = iVar7;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar15 = hVar;
                            H0.h hVar16 = hVar4;
                            C4116p.a(onDismissRequest, hVar15, iVar4, hVar8, hVar7, hVar16, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 3072;
            hVar5 = hVar2;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    hVar6 = hVar3;
                    if (c6994qI.C(hVar6)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) != 0) {
                    if (c6994qI.C(hVar4)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i112 = i12 & 8190;
                    int i26 = i12 << 3;
                    int i27 = i112 | (458752 & i26) | (i26 & 3670016);
                    H0.h hVar15 = hVar6;
                    H0.h hVar16 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar8 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar8, hVar16, hVar15, hVar4, gVar4, j13, 0L, 0L, 0L, 0.0f, null, c6994q, i27, 0, 15888);
                    hVar7 = hVar15;
                    hVar8 = hVar16;
                    iVar4 = iVar8;
                } else {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar5 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j14 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i113 = i12 & 8190;
                    int i28 = i12 << 3;
                    int i29 = i113 | (458752 & i28) | (i28 & 3670016);
                    H0.h hVar17 = hVar6;
                    H0.h hVar18 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar9 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar9, hVar18, hVar17, hVar4, gVar5, j14, 0L, 0L, 0L, 0.0f, null, c6994q, i29, 0, 15888);
                    hVar7 = hVar17;
                    hVar8 = hVar18;
                    iVar4 = iVar9;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar19 = hVar;
                            H0.h hVar110 = hVar4;
                            C4116p.a(onDismissRequest, hVar19, iVar4, hVar8, hVar7, hVar110, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 24576;
            hVar6 = hVar3;
            if ((196608 & i10) != 0) {
                if (c6994qI.C(hVar4)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar6 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j15 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i114 = i12 & 8190;
                int i210 = i12 << 3;
                int i211 = i114 | (458752 & i210) | (i210 & 3670016);
                H0.h hVar19 = hVar6;
                H0.h hVar110 = hVar5;
                c6994q = c6994qI;
                O0.i iVar10 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar10, hVar110, hVar19, hVar4, gVar6, j15, 0L, 0L, 0L, 0.0f, null, c6994q, i211, 0, 15888);
                hVar7 = hVar19;
                hVar8 = hVar110;
                iVar4 = iVar10;
            } else {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar7 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j16 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i115 = i12 & 8190;
                int i212 = i12 << 3;
                int i213 = i115 | (458752 & i212) | (i212 & 3670016);
                H0.h hVar111 = hVar6;
                H0.h hVar112 = hVar5;
                c6994q = c6994qI;
                O0.i iVar11 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar11, hVar112, hVar111, hVar4, gVar7, j16, 0L, 0L, 0L, 0.0f, null, c6994q, i213, 0, 15888);
                hVar7 = hVar111;
                hVar8 = hVar112;
                iVar4 = iVar11;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar113 = hVar;
                        H0.h hVar114 = hVar4;
                        C4116p.a(onDismissRequest, hVar113, iVar4, hVar8, hVar7, hVar114, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                hVar5 = hVar2;
                if (c6994qI.C(hVar5)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    hVar6 = hVar3;
                    if (c6994qI.C(hVar6)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) != 0) {
                    if (c6994qI.C(hVar4)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar8 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j17 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i116 = i12 & 8190;
                    int i214 = i12 << 3;
                    int i215 = i116 | (458752 & i214) | (i214 & 3670016);
                    H0.h hVar113 = hVar6;
                    H0.h hVar114 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar12 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar12, hVar114, hVar113, hVar4, gVar8, j17, 0L, 0L, 0L, 0.0f, null, c6994q, i215, 0, 15888);
                    hVar7 = hVar113;
                    hVar8 = hVar114;
                    iVar4 = iVar12;
                } else {
                    if (i18 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        hVar5 = null;
                    }
                    if (i15 != 0) {
                        hVar6 = null;
                    }
                    p003a0.g gVar9 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                    long j18 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    int i117 = i12 & 8190;
                    int i216 = i12 << 3;
                    int i217 = i117 | (458752 & i216) | (i216 & 3670016);
                    H0.h hVar115 = hVar6;
                    H0.h hVar116 = hVar5;
                    c6994q = c6994qI;
                    O0.i iVar13 = iVar3;
                    C6456n.a(onDismissRequest, hVar, iVar13, hVar116, hVar115, hVar4, gVar9, j18, 0L, 0L, 0L, 0.0f, null, c6994q, i217, 0, 15888);
                    hVar7 = hVar115;
                    hVar8 = hVar116;
                    iVar4 = iVar13;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar117 = hVar;
                            H0.h hVar118 = hVar4;
                            C4116p.a(onDismissRequest, hVar117, iVar4, hVar8, hVar7, hVar118, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 24576;
            hVar6 = hVar3;
            if ((196608 & i10) != 0) {
                if (c6994qI.C(hVar4)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar10 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j19 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i118 = i12 & 8190;
                int i218 = i12 << 3;
                int i219 = i118 | (458752 & i218) | (i218 & 3670016);
                H0.h hVar117 = hVar6;
                H0.h hVar118 = hVar5;
                c6994q = c6994qI;
                O0.i iVar14 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar14, hVar118, hVar117, hVar4, gVar10, j19, 0L, 0L, 0L, 0.0f, null, c6994q, i219, 0, 15888);
                hVar7 = hVar117;
                hVar8 = hVar118;
                iVar4 = iVar14;
            } else {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar11 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j110 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i119 = i12 & 8190;
                int i2110 = i12 << 3;
                int i2111 = i119 | (458752 & i2110) | (i2110 & 3670016);
                H0.h hVar119 = hVar6;
                H0.h hVar1110 = hVar5;
                c6994q = c6994qI;
                O0.i iVar15 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar15, hVar1110, hVar119, hVar4, gVar11, j110, 0L, 0L, 0L, 0.0f, null, c6994q, i2111, 0, 15888);
                hVar7 = hVar119;
                hVar8 = hVar1110;
                iVar4 = iVar15;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar1111 = hVar;
                        H0.h hVar1112 = hVar4;
                        C4116p.a(onDismissRequest, hVar1111, iVar4, hVar8, hVar7, hVar1112, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        hVar5 = hVar2;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                hVar6 = hVar3;
                if (c6994qI.C(hVar6)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((196608 & i10) != 0) {
                if (c6994qI.C(hVar4)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar12 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j111 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i1110 = i12 & 8190;
                int i2112 = i12 << 3;
                int i2113 = i1110 | (458752 & i2112) | (i2112 & 3670016);
                H0.h hVar1111 = hVar6;
                H0.h hVar1112 = hVar5;
                c6994q = c6994qI;
                O0.i iVar16 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar16, hVar1112, hVar1111, hVar4, gVar12, j111, 0L, 0L, 0L, 0.0f, null, c6994q, i2113, 0, 15888);
                hVar7 = hVar1111;
                hVar8 = hVar1112;
                iVar4 = iVar16;
            } else {
                if (i18 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    hVar5 = null;
                }
                if (i15 != 0) {
                    hVar6 = null;
                }
                p003a0.g gVar13 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
                long j112 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                int i1111 = i12 & 8190;
                int i2114 = i12 << 3;
                int i2115 = i1111 | (458752 & i2114) | (i2114 & 3670016);
                H0.h hVar1113 = hVar6;
                H0.h hVar1114 = hVar5;
                c6994q = c6994qI;
                O0.i iVar17 = iVar3;
                C6456n.a(onDismissRequest, hVar, iVar17, hVar1114, hVar1113, hVar4, gVar13, j112, 0L, 0L, 0L, 0.0f, null, c6994q, i2115, 0, 15888);
                hVar7 = hVar1113;
                hVar8 = hVar1114;
                iVar4 = iVar17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar1115 = hVar;
                        H0.h hVar1116 = hVar4;
                        C4116p.a(onDismissRequest, hVar1115, iVar4, hVar8, hVar7, hVar1116, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        hVar6 = hVar3;
        if ((196608 & i10) != 0) {
            if (c6994qI.C(hVar4)) {
                i17 = 131072;
            } else {
                i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((74899 & i12) == 74898) {
            if (i18 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                hVar5 = null;
            }
            if (i15 != 0) {
                hVar6 = null;
            }
            p003a0.g gVar14 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
            long j113 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
            int i1112 = i12 & 8190;
            int i2116 = i12 << 3;
            int i2117 = i1112 | (458752 & i2116) | (i2116 & 3670016);
            H0.h hVar1115 = hVar6;
            H0.h hVar1116 = hVar5;
            c6994q = c6994qI;
            O0.i iVar18 = iVar3;
            C6456n.a(onDismissRequest, hVar, iVar18, hVar1116, hVar1115, hVar4, gVar14, j113, 0L, 0L, 0L, 0.0f, null, c6994q, i2117, 0, 15888);
            hVar7 = hVar1115;
            hVar8 = hVar1116;
            iVar4 = iVar18;
        } else {
            if (i18 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                hVar5 = null;
            }
            if (i15 != 0) {
                hVar6 = null;
            }
            p003a0.g gVar15 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a;
            long j114 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
            int i1113 = i12 & 8190;
            int i2118 = i12 << 3;
            int i2119 = i1113 | (458752 & i2118) | (i2118 & 3670016);
            H0.h hVar1117 = hVar6;
            H0.h hVar1118 = hVar5;
            c6994q = c6994qI;
            O0.i iVar19 = iVar3;
            C6456n.a(onDismissRequest, hVar, iVar19, hVar1118, hVar1117, hVar4, gVar15, j114, 0L, 0L, 0L, 0.0f, null, c6994q, i2119, 0, 15888);
            hVar7 = hVar1117;
            hVar8 = hVar1118;
            iVar4 = iVar19;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar1119 = hVar;
                    H0.h hVar11110 = hVar4;
                    C4116p.a(onDismissRequest, hVar1119, iVar4, hVar8, hVar7, hVar11110, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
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
    public static final void b(p308oi.a onDismissRequest, O0.i iVar, S1.H h3, H0.h hVar, H0.h hVar2, H0.h hVar3, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        int i13;
        S1.H h10;
        int i14;
        int i15;
        H0.h hVar4;
        int i16;
        O0.i iVar2;
        S1.H h11;
        S1.H h12;
        O0.i iVar3;
        H0.h hVar5;
        p506z0.S0 s0A0;
        int i17;
        int i18;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(-1265588062);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                i12 |= c6994qI.O(iVar) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    h10 = h3;
                    if (c6994qI.O(h10)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    if (c6994qI.C(hVar)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i18 = 1024;
                    }
                    i12 |= i18;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        hVar4 = hVar2;
                        if (c6994qI.C(hVar4)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((196608 & i10) == 0) {
                        if (c6994qI.C(hVar3)) {
                            i17 = 131072;
                        } else {
                            i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((74899 & i12) == 74898 || !c6994qI.j()) {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        } else {
                            iVar2 = iVar;
                        }
                        if (i13 != 0) {
                            h11 = new S1.H(7, false, false);
                        } else {
                            h11 = h10;
                        }
                        if (i15 != 0) {
                            hVar4 = null;
                        }
                        int i20 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                        O0.i iVar4 = iVar2;
                        S1.H h13 = h11;
                        C6442l.d(onDismissRequest, iVar4, h13, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i20, 0);
                        h12 = h13;
                        iVar3 = iVar4;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar;
                        h12 = h10;
                    }
                    hVar5 = hVar4;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
                    }
                }
                i12 |= 24576;
                hVar4 = hVar2;
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar3)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i21 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar5 = iVar2;
                    S1.H h14 = h11;
                    C6442l.d(onDismissRequest, iVar5, h14, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i21, 0);
                    h12 = h14;
                    iVar3 = iVar5;
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i22 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar6 = iVar2;
                    S1.H h15 = h11;
                    C6442l.d(onDismissRequest, iVar6, h15, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i22, 0);
                    h12 = h15;
                    iVar3 = iVar6;
                }
                hVar5 = hVar4;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
                }
            }
            i12 |= BR.showDescription;
            h10 = h3;
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(hVar)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    hVar4 = hVar2;
                    if (c6994qI.C(hVar4)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar3)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i23 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar7 = iVar2;
                    S1.H h16 = h11;
                    C6442l.d(onDismissRequest, iVar7, h16, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i23, 0);
                    h12 = h16;
                    iVar3 = iVar7;
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i24 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar8 = iVar2;
                    S1.H h17 = h11;
                    C6442l.d(onDismissRequest, iVar8, h17, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i24, 0);
                    h12 = h17;
                    iVar3 = iVar8;
                }
                hVar5 = hVar4;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
                }
            }
            i12 |= 24576;
            hVar4 = hVar2;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar3)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i25 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar9 = iVar2;
                S1.H h18 = h11;
                C6442l.d(onDismissRequest, iVar9, h18, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i25, 0);
                h12 = h18;
                iVar3 = iVar9;
            } else {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i26 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar10 = iVar2;
                S1.H h19 = h11;
                C6442l.d(onDismissRequest, iVar10, h19, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i26, 0);
                h12 = h19;
                iVar3 = iVar10;
            }
            hVar5 = hVar4;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
            }
        }
        i12 |= 48;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                h10 = h3;
                if (c6994qI.O(h10)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(hVar)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    hVar4 = hVar2;
                    if (c6994qI.C(hVar4)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar3)) {
                        i17 = 131072;
                    } else {
                        i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i27 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar11 = iVar2;
                    S1.H h110 = h11;
                    C6442l.d(onDismissRequest, iVar11, h110, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i27, 0);
                    h12 = h110;
                    iVar3 = iVar11;
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    } else {
                        iVar2 = iVar;
                    }
                    if (i13 != 0) {
                        h11 = new S1.H(7, false, false);
                    } else {
                        h11 = h10;
                    }
                    if (i15 != 0) {
                        hVar4 = null;
                    }
                    int i28 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                    O0.i iVar12 = iVar2;
                    S1.H h111 = h11;
                    C6442l.d(onDismissRequest, iVar12, h111, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i28, 0);
                    h12 = h111;
                    iVar3 = iVar12;
                }
                hVar5 = hVar4;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
                }
            }
            i12 |= 24576;
            hVar4 = hVar2;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar3)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i29 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar13 = iVar2;
                S1.H h112 = h11;
                C6442l.d(onDismissRequest, iVar13, h112, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i29, 0);
                h12 = h112;
                iVar3 = iVar13;
            } else {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i210 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar14 = iVar2;
                S1.H h113 = h11;
                C6442l.d(onDismissRequest, iVar14, h113, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i210, 0);
                h12 = h113;
                iVar3 = iVar14;
            }
            hVar5 = hVar4;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
            }
        }
        i12 |= BR.showDescription;
        h10 = h3;
        if ((i10 & 3072) == 0) {
            if (c6994qI.C(hVar)) {
                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i12 |= i18;
        }
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                hVar4 = hVar2;
                if (c6994qI.C(hVar4)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar3)) {
                    i17 = 131072;
                } else {
                    i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i211 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar15 = iVar2;
                S1.H h114 = h11;
                C6442l.d(onDismissRequest, iVar15, h114, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i211, 0);
                h12 = h114;
                iVar3 = iVar15;
            } else {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                } else {
                    iVar2 = iVar;
                }
                if (i13 != 0) {
                    h11 = new S1.H(7, false, false);
                } else {
                    h11 = h10;
                }
                if (i15 != 0) {
                    hVar4 = null;
                }
                int i212 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
                O0.i iVar16 = iVar2;
                S1.H h115 = h11;
                C6442l.d(onDismissRequest, iVar16, h115, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i212, 0);
                h12 = h115;
                iVar3 = iVar16;
            }
            hVar5 = hVar4;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
            }
        }
        i12 |= 24576;
        hVar4 = hVar2;
        if ((196608 & i10) == 0) {
            if (c6994qI.C(hVar3)) {
                i17 = 131072;
            } else {
                i17 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((74899 & i12) == 74898) {
            if (i19 != 0) {
                iVar2 = O0.i.a.f14365a;
            } else {
                iVar2 = iVar;
            }
            if (i13 != 0) {
                h11 = new S1.H(7, false, false);
            } else {
                h11 = h10;
            }
            if (i15 != 0) {
                hVar4 = null;
            }
            int i213 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
            O0.i iVar17 = iVar2;
            S1.H h116 = h11;
            C6442l.d(onDismissRequest, iVar17, h116, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i213, 0);
            h12 = h116;
            iVar3 = iVar17;
        } else {
            if (i19 != 0) {
                iVar2 = O0.i.a.f14365a;
            } else {
                iVar2 = iVar;
            }
            if (i13 != 0) {
                h11 = new S1.H(7, false, false);
            } else {
                h11 = h10;
            }
            if (i15 != 0) {
                hVar4 = null;
            }
            int i214 = (i12 & 896) | (i12 & 14) | 3072 | (i12 & 112);
            O0.i iVar18 = iVar2;
            S1.H h117 = h11;
            C6442l.d(onDismissRequest, iVar18, h117, H0.i.c(2141516456, true, new C4114o(hVar, hVar4, hVar3), c6994qI), c6994qI, i214, 0);
            h12 = h117;
            iVar3 = iVar18;
        }
        hVar5 = hVar4;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3189u(onDismissRequest, iVar3, h12, hVar, hVar5, hVar3, i10, i11);
        }
    }
}
