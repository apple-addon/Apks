package p648g0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library.fragments.C12745e;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p010Aa.C0100f;
import p032Ba.C0278A;
import p108F.C1181H;
import p135G5.C1548d;
import p252M.C3565c;
import p292Nj.InterfaceC4052G;
import p345Q9.C4762f;
import p558b0.EnumC9691j1;
import p580c9.C10161b;
import p591d0.C18029a;
import p610e0.AbstractC18217b;
import p610e0.C18219d;
import p740l0.C20052b1;
import p740l0.C20085m1;
import p756m0.C20448q;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21372z;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: g0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18620z implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60003a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f60004b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f60005c;

    public /* synthetic */ C18620z(C18592B c18592b, Drawable drawable, int i10) {
        this.f60004b = c18592b;
        this.f60005c = drawable;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60003a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(49);
                Drawable drawable = (Drawable) this.f60005c;
                ((C18592B) this.f60004b).m24726a(drawable, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                C18029a c18029a = (C18029a) obj;
                final Context context = (Context) obj2;
                final C20448q c20448q = (C20448q) this.f60004b;
                boolean zM26971m = c20448q.m26971m();
                C20085m1 c20085m1 = c20448q.f66388a;
                CharSequence charSequence = c20085m1.m26627d().f63340c;
                C25664W c25664w = new C25664W(c20085m1.m26627d().f63341d);
                final InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f60005c;
                C21372z.m28137a(c18029a, context, zM26971m, charSequence, c25664w, c20448q.f66395h, new InterfaceC21233l() { // from class: m0.F
                    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        boolean z10;
                        C18029a c18029a2 = (C18029a) obj3;
                        c18029a2.m24017a();
                        EnumC9691j1 enumC9691j1 = EnumC9691j1.Cut;
                        C20448q c20448q2 = c20448q;
                        boolean z11 = (C25664W.m31988d(c20448q2.f66388a.m26627d().f63341d) || !c20448q2.m26971m() || c20448q2.f66392e) ? false : true;
                        C0100f c0100f = null;
                        C20426G c20426g = new C20426G(c20448q2, null);
                        InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                        C10161b c10161b = new C10161b(interfaceC4052G2, c20426g);
                        EnumC20431L enumC20431L = EnumC20431L.None;
                        Context context2 = context;
                        Resources resources = context2.getResources();
                        C12745e c12745e = new C12745e(c10161b, c0100f, c20448q2, enumC20431L);
                        C1181H<AbstractC18217b> c1181h = c18029a2.f58005a;
                        if (z11) {
                            c1181h.m2024g(new C18219d(enumC9691j1.m14026e(), resources.getString(enumC9691j1.m14027g()), enumC9691j1.m14025a(), c12745e));
                        }
                        EnumC9691j1 enumC9691j2 = EnumC9691j1.Copy;
                        boolean z12 = (C25664W.m31988d(c20448q2.f66388a.m26627d().f63341d) || c20448q2.f66392e) ? false : true;
                        C10161b c10161b2 = new C10161b(interfaceC4052G2, new C20427H(c20448q2, null));
                        Resources resources2 = context2.getResources();
                        C12745e c12745e2 = new C12745e(c10161b2, c0100f, c20448q2, enumC20431L);
                        if (z12) {
                            c1181h.m2024g(new C18219d(enumC9691j2.m14026e(), resources2.getString(enumC9691j2.m14027g()), enumC9691j2.m14025a(), c12745e2));
                        }
                        EnumC9691j1 enumC9691j3 = EnumC9691j1.Paste;
                        if (c20448q2.m26971m()) {
                            if (!c20448q2.f66413z.f66325c) {
                                C4762f c4762f = c20448q2.f66401n;
                                z10 = (c4762f != null ? C3565c.m5479a((C20052b1) c4762f.f15945b) : null) != null && c20448q2.f66413z.f66324b;
                            }
                        }
                        C10161b c10161b3 = new C10161b(interfaceC4052G2, new C20428I(c20448q2, null));
                        Resources resources3 = context2.getResources();
                        C12745e c12745e3 = new C12745e(c10161b3, c0100f, c20448q2, enumC20431L);
                        if (z10) {
                            c1181h.m2024g(new C18219d(enumC9691j3.m14026e(), resources3.getString(enumC9691j3.m14027g()), enumC9691j3.m14025a(), c12745e3));
                        }
                        EnumC9691j1 enumC9691j4 = EnumC9691j1.SelectAll;
                        C20085m1 c20085m2 = c20448q2.f66388a;
                        boolean z13 = C25664W.m31989e(c20085m2.m26627d().f63341d) != c20085m2.m26627d().f63340c.length();
                        EnumC20431L enumC20431L2 = EnumC20431L.Selection;
                        C0100f c0100f2 = new C0100f(c20448q2, 14);
                        C0278A c0278a = new C0278A(c20448q2, 10);
                        Resources resources4 = context2.getResources();
                        C12745e c12745e4 = new C12745e(c0278a, c0100f2, c20448q2, enumC20431L2);
                        if (z13) {
                            c1181h.m2024g(new C18219d(enumC9691j4.m14026e(), resources4.getString(enumC9691j4.m14027g()), enumC9691j4.m14025a(), c12745e4));
                        }
                        EnumC9691j1 enumC9691j5 = EnumC9691j1.Autofill;
                        boolean z14 = c20448q2.m26971m() && C25664W.m31988d(c20448q2.f66388a.m26627d().f63341d);
                        C1548d c1548d = new C1548d(c20448q2, 9);
                        Resources resources5 = context2.getResources();
                        C12745e c12745e5 = new C12745e(c1548d, c0100f, c20448q2, enumC20431L);
                        if (z14) {
                            c1181h.m2024g(new C18219d(enumC9691j5.m14026e(), resources5.getString(enumC9691j5.m14027g()), enumC9691j5.m14025a(), c12745e5));
                        }
                        c18029a2.m24017a();
                        return Unit.f64582a;
                    }
                });
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C18620z(C20448q c20448q, InterfaceC4052G interfaceC4052G) {
        this.f60004b = c20448q;
        this.f60005c = interfaceC4052G;
    }
}
