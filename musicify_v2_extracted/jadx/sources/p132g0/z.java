package p132g0;

import Aa.f;
import Ba.A;
import F.H;
import M.c;
import Nj.G;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library.fragments.C3622e;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p024b0.EnumC3015j1;
import p055c9.b;
import p068d0.a;
import p090e0.d;
import p233l0.b1;
import p233l0.m1;
import p251m0.q;
import p308oi.l;
import p308oi.p;
import p311p0.C5642z;
import p506z0.InterfaceC6988n;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58452a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f58453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58454c;

    public /* synthetic */ z(B b10, Drawable drawable, int i10) {
        this.f58453b = b10;
        this.f58454c = drawable;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58452a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(49);
                Drawable drawable = (Drawable) this.f58454c;
                ((B) this.f58453b).a(drawable, (InterfaceC6988n) obj, iM);
                break;
            default:
                a aVar = (a) obj;
                final Context context = (Context) obj2;
                final q qVar = (q) this.f58453b;
                boolean zM = qVar.m();
                m1 m1Var = qVar.f64740a;
                CharSequence charSequence = m1Var.d().f61738c;
                W w = new W(m1Var.d().f61739d);
                final G g10 = (G) this.f58454c;
                C5642z.a(aVar, context, zM, charSequence, w, qVar.f64747h, new l() { // from class: m0.F
                    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        boolean z10;
                        a aVar2 = (a) obj3;
                        aVar2.a();
                        EnumC3015j1 enumC3015j1 = EnumC3015j1.Cut;
                        q qVar2 = qVar;
                        boolean z11 = (W.d(qVar2.f64740a.d().f61739d) || !qVar2.m() || qVar2.f64744e) ? false : true;
                        f fVar = null;
                        G g11 = new G(qVar2, null);
                        G g12 = g10;
                        b bVar = new b(g12, g11);
                        L l = L.None;
                        Context context2 = context;
                        Resources resources = context2.getResources();
                        C3622e c3622e = new C3622e(bVar, fVar, qVar2, l);
                        H<p090e0.b> h3 = aVar2.f56508a;
                        if (z11) {
                            h3.g(new d(enumC3015j1.e(), resources.getString(enumC3015j1.g()), enumC3015j1.a(), c3622e));
                        }
                        EnumC3015j1 enumC3015j2 = EnumC3015j1.Copy;
                        boolean z12 = (W.d(qVar2.f64740a.d().f61739d) || qVar2.f64744e) ? false : true;
                        b bVar2 = new b(g12, new H(qVar2, null));
                        Resources resources2 = context2.getResources();
                        C3622e c3622e2 = new C3622e(bVar2, fVar, qVar2, l);
                        if (z12) {
                            h3.g(new d(enumC3015j2.e(), resources2.getString(enumC3015j2.g()), enumC3015j2.a(), c3622e2));
                        }
                        EnumC3015j1 enumC3015j3 = EnumC3015j1.Paste;
                        if (qVar2.m()) {
                            if (!qVar2.f64763z.f64677c) {
                                Q9.f fVar2 = qVar2.f64752n;
                                z10 = (fVar2 != null ? c.a((b1) fVar2.f15749b) : null) != null && qVar2.f64763z.f64676b;
                            }
                        }
                        b bVar3 = new b(g12, new I(qVar2, null));
                        Resources resources3 = context2.getResources();
                        C3622e c3622e3 = new C3622e(bVar3, fVar, qVar2, l);
                        if (z10) {
                            h3.g(new d(enumC3015j3.e(), resources3.getString(enumC3015j3.g()), enumC3015j3.a(), c3622e3));
                        }
                        EnumC3015j1 enumC3015j4 = EnumC3015j1.SelectAll;
                        m1 m1Var2 = qVar2.f64740a;
                        boolean z13 = W.e(m1Var2.d().f61739d) != m1Var2.d().f61738c.length();
                        L l10 = L.Selection;
                        f fVar3 = new f(qVar2, 14);
                        A a10 = new A(qVar2, 10);
                        Resources resources4 = context2.getResources();
                        C3622e c3622e4 = new C3622e(a10, fVar3, qVar2, l10);
                        if (z13) {
                            h3.g(new d(enumC3015j4.e(), resources4.getString(enumC3015j4.g()), enumC3015j4.a(), c3622e4));
                        }
                        EnumC3015j1 enumC3015j5 = EnumC3015j1.Autofill;
                        boolean z14 = qVar2.m() && W.d(qVar2.f64740a.d().f61739d);
                        G5.d dVar = new G5.d(qVar2, 9);
                        Resources resources5 = context2.getResources();
                        C3622e c3622e5 = new C3622e(dVar, fVar, qVar2, l);
                        if (z14) {
                            h3.g(new d(enumC3015j5.e(), resources5.getString(enumC3015j5.g()), enumC3015j5.a(), c3622e5));
                        }
                        aVar2.a();
                        return Unit.f62964a;
                    }
                });
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ z(q qVar, G g10) {
        this.f58453b = qVar;
        this.f58454c = g10;
    }
}
