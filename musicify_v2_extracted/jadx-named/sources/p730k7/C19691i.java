package p730k7;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0322j0;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p295O1.C4303q;
import p368Rb.C5056b;
import p368Rb.C5057c;
import p389Sb.C5966U4;
import p389Sb.C6027d;
import p419U0.C6544d;
import p438V0.C7017y;
import p539a0.C8365h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19691i {
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26274a(final C6544d c6544d, final InterfaceC21222a<Unit> onDismiss, final C20704w c20704w, final String message, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        long jM9469b;
        C5056b c5056bM7358a;
        float f10;
        final InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onDismiss, "onDismiss");
        C19981l.m26525g(message, "message");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(823710825);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c6544d) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c20704w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(message) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i13 = i11 & 16;
        if (i13 == 0) {
            if ((i10 & 24576) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i12 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.tooltip_classical_title);
                jM9469b = C7017y.f23611h;
                c5056bM7358a = C5057c.m7358a(c25613qMo31819i);
                if (c5056bM7358a != null) {
                    if (c5056bM7358a.f17207a) {
                        f10 = C0322j0.f1127c;
                    } else {
                        f10 = C0322j0.f1126b;
                    }
                    jM9469b = C7017y.m9469b(c5056bM7358a.f17208b, f10);
                }
                C6027d.m8392a(c6544d, onDismiss, strM6520s, message, interfaceC4280i2, new C5966U4(c20704w, jM9469b), null, new C4294h(C1151k0.m1879b(C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_width), C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_height))), C8365h.f29043a, c25613qMo31819i, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
            } else {
                c25613qMo31819i.mo31803I();
            }
            interfaceC4280i3 = interfaceC4280i2;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k7.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C6544d c6544d2 = c6544d;
                        C20704w c20704w2 = c20704w;
                        InterfaceC4280i interfaceC4280i4 = interfaceC4280i3;
                        C19691i.m26274a(c6544d2, onDismiss, c20704w2, message, interfaceC4280i4, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 24576;
        interfaceC4280i2 = interfaceC4280i;
        if ((i12 & 9363) == 9362) {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.tooltip_classical_title);
            jM9469b = C7017y.f23611h;
            c5056bM7358a = C5057c.m7358a(c25613qMo31819i);
            if (c5056bM7358a != null) {
                if (c5056bM7358a.f17207a) {
                    f10 = C0322j0.f1127c;
                } else {
                    f10 = C0322j0.f1126b;
                }
                jM9469b = C7017y.m9469b(c5056bM7358a.f17208b, f10);
            }
            C6027d.m8392a(c6544d, onDismiss, strM6520s2, message, interfaceC4280i2, new C5966U4(c20704w, jM9469b), null, new C4294h(C1151k0.m1879b(C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_width), C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_height))), C8365h.f29043a, c25613qMo31819i, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
        } else {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            String strM6520s3 = C4303q.m6520s(c25613qMo31819i, R.string.tooltip_classical_title);
            jM9469b = C7017y.f23611h;
            c5056bM7358a = C5057c.m7358a(c25613qMo31819i);
            if (c5056bM7358a != null) {
                if (c5056bM7358a.f17207a) {
                    f10 = C0322j0.f1127c;
                } else {
                    f10 = C0322j0.f1126b;
                }
                jM9469b = C7017y.m9469b(c5056bM7358a.f17208b, f10);
            }
            C6027d.m8392a(c6544d, onDismiss, strM6520s3, message, interfaceC4280i2, new C5966U4(c20704w, jM9469b), null, new C4294h(C1151k0.m1879b(C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_width), C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_image_height))), C8365h.f29043a, c25613qMo31819i, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
        }
        interfaceC4280i3 = interfaceC4280i2;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k7.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6544d c6544d2 = c6544d;
                    C20704w c20704w2 = c20704w;
                    InterfaceC4280i interfaceC4280i4 = interfaceC4280i3;
                    C19691i.m26274a(c6544d2, onDismiss, c20704w2, message, interfaceC4280i4, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
