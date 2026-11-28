package com.apple.applemediaservices.onboardingkit;

import K.A0;
import V0.r;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.onboardingkit.assets.R;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"LV0/y;", TtmlNode.ATTR_TTS_COLOR, "LO0/i;", "modifier", "LO0/c;", "alignment", "Lm1/k;", "contentScale", "", "PrivacyIcon-euL9pac", "(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V", "PrivacyIcon", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyIconKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: PrivacyIcon-euL9pac, reason: not valid java name */
    public static final void m172PrivacyIconeuL9pac(final long j10, O0.i iVar, O0.c cVar, InterfaceC5453k interfaceC5453k, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        O0.c cVar2;
        int i14;
        int i15;
        InterfaceC5453k interfaceC5453k2;
        int i16;
        O0.i iVar3;
        O0.c cVar3;
        InterfaceC5453k interfaceC5453k3;
        final O0.i iVar4;
        final O0.c cVar4;
        final InterfaceC5453k interfaceC5453k4;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-1246311646);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.f(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    cVar2 = cVar;
                    if (c6994qI.O(cVar2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        interfaceC5453k2 = interfaceC5453k;
                        if (c6994qI.O(interfaceC5453k2)) {
                            i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                        if (i17 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar3 = O0.c.a.f14343e;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k3 = interfaceC5453k2;
                        }
                        int i18 = i12 << 3;
                        O0.i iVar5 = iVar3;
                        A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar5, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i18 & 896) | 56 | (i18 & 7168) | (i18 & 57344), 32);
                        iVar4 = iVar5;
                        cVar4 = cVar3;
                        interfaceC5453k4 = interfaceC5453k3;
                    } else {
                        c6994qI.I();
                        iVar4 = iVar2;
                        cVar4 = cVar2;
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                int i19 = i10;
                                int i20 = i11;
                                return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i19, i20, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 3072;
                interfaceC5453k2 = interfaceC5453k;
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i19 = i12 << 3;
                    O0.i iVar6 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar6, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i19 & 896) | 56 | (i19 & 7168) | (i19 & 57344), 32);
                    iVar4 = iVar6;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i110 = i12 << 3;
                    O0.i iVar7 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar7, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i110 & 896) | 56 | (i110 & 7168) | (i110 & 57344), 32);
                    iVar4 = iVar7;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i111 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i111, i20, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            cVar2 = cVar;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i111 = i12 << 3;
                    O0.i iVar8 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar8, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i111 & 896) | 56 | (i111 & 7168) | (i111 & 57344), 32);
                    iVar4 = iVar8;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i112 = i12 << 3;
                    O0.i iVar9 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar9, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i112 & 896) | 56 | (i112 & 7168) | (i112 & 57344), 32);
                    iVar4 = iVar9;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i113 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i113, i20, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            interfaceC5453k2 = interfaceC5453k;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i113 = i12 << 3;
                O0.i iVar10 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar10, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i113 & 896) | 56 | (i113 & 7168) | (i113 & 57344), 32);
                iVar4 = iVar10;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i114 = i12 << 3;
                O0.i iVar11 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar11, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i114 & 896) | 56 | (i114 & 7168) | (i114 & 57344), 32);
                iVar4 = iVar11;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i115 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i115, i20, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                cVar2 = cVar;
                if (c6994qI.O(cVar2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i115 = i12 << 3;
                    O0.i iVar12 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar12, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i115 & 896) | 56 | (i115 & 7168) | (i115 & 57344), 32);
                    iVar4 = iVar12;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    if (i17 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar3 = O0.c.a.f14343e;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k3 = interfaceC5453k2;
                    }
                    int i116 = i12 << 3;
                    O0.i iVar13 = iVar3;
                    A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar13, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i116 & 896) | 56 | (i116 & 7168) | (i116 & 57344), 32);
                    iVar4 = iVar13;
                    cVar4 = cVar3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i117 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i117, i20, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            interfaceC5453k2 = interfaceC5453k;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i117 = i12 << 3;
                O0.i iVar14 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar14, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i117 & 896) | 56 | (i117 & 7168) | (i117 & 57344), 32);
                iVar4 = iVar14;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i118 = i12 << 3;
                O0.i iVar15 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar15, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i118 & 896) | 56 | (i118 & 7168) | (i118 & 57344), 32);
                iVar4 = iVar15;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i119 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i119, i20, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        cVar2 = cVar;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                interfaceC5453k2 = interfaceC5453k;
                if (c6994qI.O(interfaceC5453k2)) {
                    i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i119 = i12 << 3;
                O0.i iVar16 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar16, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i119 & 896) | 56 | (i119 & 7168) | (i119 & 57344), 32);
                iVar4 = iVar16;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                if (i17 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    cVar3 = O0.c.a.f14343e;
                } else {
                    cVar3 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k3 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k3 = interfaceC5453k2;
                }
                int i1110 = i12 << 3;
                O0.i iVar17 = iVar3;
                A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar17, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i1110 & 896) | 56 | (i1110 & 7168) | (i1110 & 57344), 32);
                iVar4 = iVar17;
                cVar4 = cVar3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i1111 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i1111, i20, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC5453k2 = interfaceC5453k;
        if ((i12 & 1171) == 1170) {
            if (i17 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                cVar3 = O0.c.a.f14343e;
            } else {
                cVar3 = cVar2;
            }
            if (i15 != 0) {
                interfaceC5453k3 = InterfaceC5453k.a.f64980b;
            } else {
                interfaceC5453k3 = interfaceC5453k2;
            }
            int i1111 = i12 << 3;
            O0.i iVar18 = iVar3;
            A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar18, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i1111 & 896) | 56 | (i1111 & 7168) | (i1111 & 57344), 32);
            iVar4 = iVar18;
            cVar4 = cVar3;
            interfaceC5453k4 = interfaceC5453k3;
        } else {
            if (i17 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                cVar3 = O0.c.a.f14343e;
            } else {
                cVar3 = cVar2;
            }
            if (i15 != 0) {
                interfaceC5453k3 = InterfaceC5453k.a.f64980b;
            } else {
                interfaceC5453k3 = interfaceC5453k2;
            }
            int i1112 = i12 << 3;
            O0.i iVar19 = iVar3;
            A0.a(p411u1.c.a(R.drawable.ic_privacy_icon, c6994qI, 0), "Privacy Icon", iVar19, cVar3, interfaceC5453k3, 0.0f, new r(j10, 5), c6994qI, (i1112 & 896) | 56 | (i1112 & 7168) | (i1112 & 57344), 32);
            iVar4 = iVar19;
            cVar4 = cVar3;
            interfaceC5453k4 = interfaceC5453k3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i1113 = i10;
                    int i20 = i11;
                    return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, iVar4, cVar4, interfaceC5453k4, i1113, i20, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyIcon_euL9pac$lambda$0(long j10, O0.i iVar, O0.c cVar, InterfaceC5453k interfaceC5453k, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        m172PrivacyIconeuL9pac(j10, iVar, cVar, interfaceC5453k, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
