package com.apple.applemediaservices.onboardingkit;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.assets.C15692R;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import p212K.C2942A0;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p438V0.C7010r;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m26487d2 = {"LV0/y;", TtmlNode.ATTR_TTS_COLOR, "LO0/i;", "modifier", "LO0/c;", "alignment", "Lm1/k;", "contentScale", "", "PrivacyIcon-euL9pac", "(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V", "PrivacyIcon", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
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
    public static final void m32477PrivacyIconeuL9pac(final long j10, InterfaceC4280i interfaceC4280i, InterfaceC4274c interfaceC4274c, InterfaceC20527k interfaceC20527k, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        InterfaceC4274c interfaceC4274c2;
        int i14;
        int i15;
        InterfaceC20527k interfaceC20527k2;
        int i16;
        InterfaceC4280i interfaceC4280i3;
        InterfaceC4274c interfaceC4274c3;
        InterfaceC20527k interfaceC20527k3;
        final InterfaceC4280i interfaceC4280i4;
        final InterfaceC4274c interfaceC4274c4;
        final InterfaceC20527k interfaceC20527k4;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1246311646);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC4274c2 = interfaceC4274c;
                    if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        interfaceC20527k2 = interfaceC20527k;
                        if (c25613qMo31819i.mo31809O(interfaceC20527k2)) {
                            i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                        if (i17 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                        } else {
                            interfaceC4274c3 = interfaceC4274c2;
                        }
                        if (i15 != 0) {
                            interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                        } else {
                            interfaceC20527k3 = interfaceC20527k2;
                        }
                        int i18 = i12 << 3;
                        InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                        C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i5, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i18 & 896) | 56 | (i18 & 7168) | (i18 & 57344), 32);
                        interfaceC4280i4 = interfaceC4280i5;
                        interfaceC4274c4 = interfaceC4274c3;
                        interfaceC20527k4 = interfaceC20527k3;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC4280i4 = interfaceC4280i2;
                        interfaceC4274c4 = interfaceC4274c2;
                        interfaceC20527k4 = interfaceC20527k2;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                int i19 = i10;
                                int i20 = i11;
                                return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i19, i20, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 3072;
                interfaceC20527k2 = interfaceC20527k;
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i19 = i12 << 3;
                    InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i6, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i19 & 896) | 56 | (i19 & 7168) | (i19 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i6;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                } else {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i110 = i12 << 3;
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i7, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i110 & 896) | 56 | (i110 & 7168) | (i110 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i7;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i111 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i111, i20, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC4274c2 = interfaceC4274c;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC20527k2 = interfaceC20527k;
                    if (c25613qMo31819i.mo31809O(interfaceC20527k2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i111 = i12 << 3;
                    InterfaceC4280i interfaceC4280i8 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i8, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i111 & 896) | 56 | (i111 & 7168) | (i111 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i8;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                } else {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i112 = i12 << 3;
                    InterfaceC4280i interfaceC4280i9 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i9, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i112 & 896) | 56 | (i112 & 7168) | (i112 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i9;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i113 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i113, i20, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            interfaceC20527k2 = interfaceC20527k;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i113 = i12 << 3;
                InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i10, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i113 & 896) | 56 | (i113 & 7168) | (i113 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i10;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            } else {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i114 = i12 << 3;
                InterfaceC4280i interfaceC4280i11 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i11, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i114 & 896) | 56 | (i114 & 7168) | (i114 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i11;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i115 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i115, i20, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4274c2 = interfaceC4274c;
                if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC20527k2 = interfaceC20527k;
                    if (c25613qMo31819i.mo31809O(interfaceC20527k2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i115 = i12 << 3;
                    InterfaceC4280i interfaceC4280i12 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i12, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i115 & 896) | 56 | (i115 & 7168) | (i115 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i12;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                } else {
                    if (i17 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i15 != 0) {
                        interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                    } else {
                        interfaceC20527k3 = interfaceC20527k2;
                    }
                    int i116 = i12 << 3;
                    InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                    C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i13, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i116 & 896) | 56 | (i116 & 7168) | (i116 & 57344), 32);
                    interfaceC4280i4 = interfaceC4280i13;
                    interfaceC4274c4 = interfaceC4274c3;
                    interfaceC20527k4 = interfaceC20527k3;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i117 = i10;
                            int i20 = i11;
                            return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i117, i20, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            interfaceC20527k2 = interfaceC20527k;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i117 = i12 << 3;
                InterfaceC4280i interfaceC4280i14 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i14, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i117 & 896) | 56 | (i117 & 7168) | (i117 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i14;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            } else {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i118 = i12 << 3;
                InterfaceC4280i interfaceC4280i15 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i15, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i118 & 896) | 56 | (i118 & 7168) | (i118 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i15;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i119 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i119, i20, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4274c2 = interfaceC4274c;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                interfaceC20527k2 = interfaceC20527k;
                if (c25613qMo31819i.mo31809O(interfaceC20527k2)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i119 = i12 << 3;
                InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i16, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i119 & 896) | 56 | (i119 & 7168) | (i119 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i16;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            } else {
                if (i17 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14524e;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i15 != 0) {
                    interfaceC20527k3 = InterfaceC20527k.a.f66631b;
                } else {
                    interfaceC20527k3 = interfaceC20527k2;
                }
                int i1110 = i12 << 3;
                InterfaceC4280i interfaceC4280i17 = interfaceC4280i3;
                C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i17, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i1110 & 896) | 56 | (i1110 & 7168) | (i1110 & 57344), 32);
                interfaceC4280i4 = interfaceC4280i17;
                interfaceC4274c4 = interfaceC4274c3;
                interfaceC20527k4 = interfaceC20527k3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i1111 = i10;
                        int i20 = i11;
                        return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i1111, i20, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC20527k2 = interfaceC20527k;
        if ((i12 & 1171) == 1170) {
            if (i17 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                interfaceC4274c3 = InterfaceC4274c.a.f14524e;
            } else {
                interfaceC4274c3 = interfaceC4274c2;
            }
            if (i15 != 0) {
                interfaceC20527k3 = InterfaceC20527k.a.f66631b;
            } else {
                interfaceC20527k3 = interfaceC20527k2;
            }
            int i1111 = i12 << 3;
            InterfaceC4280i interfaceC4280i18 = interfaceC4280i3;
            C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i18, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i1111 & 896) | 56 | (i1111 & 7168) | (i1111 & 57344), 32);
            interfaceC4280i4 = interfaceC4280i18;
            interfaceC4274c4 = interfaceC4274c3;
            interfaceC20527k4 = interfaceC20527k3;
        } else {
            if (i17 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                interfaceC4274c3 = InterfaceC4274c.a.f14524e;
            } else {
                interfaceC4274c3 = interfaceC4274c2;
            }
            if (i15 != 0) {
                interfaceC20527k3 = InterfaceC20527k.a.f66631b;
            } else {
                interfaceC20527k3 = interfaceC20527k2;
            }
            int i1112 = i12 << 3;
            InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
            C2942A0.m4779a(C23398c.m29691a(C15692R.drawable.ic_privacy_icon, c25613qMo31819i, 0), "Privacy Icon", interfaceC4280i19, interfaceC4274c3, interfaceC20527k3, 0.0f, new C7010r(j10, 5), c25613qMo31819i, (i1112 & 896) | 56 | (i1112 & 7168) | (i1112 & 57344), 32);
            interfaceC4280i4 = interfaceC4280i19;
            interfaceC4274c4 = interfaceC4274c3;
            interfaceC20527k4 = interfaceC20527k3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i1113 = i10;
                    int i20 = i11;
                    return PrivacyIconKt.PrivacyIcon_euL9pac$lambda$0(j10, interfaceC4280i4, interfaceC4274c4, interfaceC20527k4, i1113, i20, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyIcon_euL9pac$lambda$0(long j10, InterfaceC4280i interfaceC4280i, InterfaceC4274c interfaceC4274c, InterfaceC20527k interfaceC20527k, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        m32477PrivacyIconeuL9pac(j10, interfaceC4280i, interfaceC4274c, interfaceC20527k, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
