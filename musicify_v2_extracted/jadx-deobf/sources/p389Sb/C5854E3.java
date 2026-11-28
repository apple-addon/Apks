package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p293O.C4249s0;
import p294O0.InterfaceC4280i;
import p296O2.C4315j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p437V.C6924Z;
import p437V.C6930c0;
import p437V.C6936h;
import p437V.InterfaceC6927b;
import p466W8.EnumC7426c;
import p568bc.C9927l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.E3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5854E3 {
    /* JADX INFO: renamed from: a */
    public static final void m8327a(final InterfaceC4280i interfaceC4280i, final EnumC7426c enumC7426c, final List entities, String str, final InterfaceC21233l interfaceC21233l, final InterfaceC21238q onLockupClicked, final InterfaceC21237p onLockupLongClicked, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        String str2;
        int i12;
        boolean z10;
        C5559T0 c5559t0M6555j;
        String str3;
        final String str4;
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(502265478);
        int i13 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(enumC7426c) ? 32 : 16) | (c25613qMo31819i.mo31797C(entities) ? 256 : 128);
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str2 = str;
        } else {
            str2 = str;
            i12 = i13 | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i15 = (c25613qMo31819i.mo31809O(c5559t0) ? 8388608 : 4194304) | i12 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? 1048576 : 524288);
        if ((4793491 & i15) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str4 = str2;
        } else {
            if (i14 != 0) {
                str2 = null;
            }
            C6924Z c6924zM9323a = C6930c0.m9323a(c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17224c;
            int i16 = (int) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(enumC7426c, c25613qMo31819i, Integer.valueOf((i15 >> 3) & 14)).f25133c;
            c25613qMo31819i.mo31810P(-1258698406);
            if (interfaceC21233l != null) {
                c25613qMo31819i.mo31810P(-365482057);
                c5559t0M6555j = C5550O0.m8144b(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36376h, 2);
                c25613qMo31819i.m31917Y(false);
                z10 = false;
            } else {
                c25613qMo31819i.mo31810P(-365143196);
                float f10 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b;
                float f11 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36376h;
                C5559T0 c5559t1 = new C5559T0(f10, f11, f10, f11);
                z10 = false;
                c25613qMo31819i.m31917Y(false);
                c5559t0M6555j = c5559t1;
            }
            c25613qMo31819i.mo31810P(-1258697300);
            if (c5559t0 != null) {
                c5559t0M6555j = C4315j.m6555j(c5559t0M6555j, c5559t0, c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(z10);
            InterfaceC6927b.a aVar = new InterfaceC6927b.a(i16);
            C5584e.k kVar = C5584e.f18972a;
            C5584e.j jVarM8186g = C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36373e);
            C5584e.j jVarM8186g2 = C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36376h);
            c25613qMo31819i.mo31810P(-1258679631);
            boolean zMo31797C = ((57344 & i15) == 16384) | c25613qMo31819i.mo31797C(entities) | ((i15 & 7168) == 2048) | ((458752 & i15) == 131072) | ((3670016 & i15) == 1048576);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                String str5 = str2;
                C4249s0 c4249s0 = new C4249s0(1, str5, interfaceC21233l, entities, onLockupClicked, onLockupLongClicked);
                str3 = str5;
                c25613qMo31819i.mo31830t(c4249s0);
                objMo31795A = c4249s0;
            } else {
                str3 = str2;
            }
            c25613qMo31819i.m31917Y(false);
            C6936h.m9324a(aVar, interfaceC4280i, c6924zM9323a, c5559t0M6555j, jVarM8186g2, jVarM8186g, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, (i15 << 3) & 112, 912);
            str4 = str3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(enumC7426c, entities, str4, interfaceC21233l, onLockupClicked, onLockupLongClicked, c5559t0, i10, i11) { // from class: Sb.C3

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ EnumC7426c f19635b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ List f19636c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f19637d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f19638e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21238q f19639f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21237p f19640g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C5559T0 f19641h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f19642j;

                {
                    this.f19642j = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    EnumC7426c enumC7426c2 = this.f19635b;
                    C5559T0 c5559t2 = this.f19641h;
                    int i17 = this.f19642j;
                    C5854E3.m8327a(this.f19634a, enumC7426c2, this.f19636c, this.f19637d, this.f19638e, this.f19639f, this.f19640g, c5559t2, (InterfaceC25604n) obj, iM16738m, i17);
                    return Unit.f64582a;
                }
            };
        }
    }
}
