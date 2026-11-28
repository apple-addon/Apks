package Z2;

import X2.C2699a;
import X2.C2703e;
import X2.InterfaceC2705g;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public static final void a(ArrayList arrayList) {
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                X2.k kVar = (X2.k) it.next();
                if (kVar instanceof Q) {
                    ((Q) kVar).getClass();
                }
            }
        }
    }

    public static final void b(RemoteViews remoteViews, o1 o1Var, C2788x0 c2788x0, ArrayList arrayList) {
        int i10 = 0;
        for (Object obj : p042bi.v.G0(arrayList, 10)) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            d(remoteViews, o1Var.b(c2788x0, i10), (X2.k) obj);
            i10 = i11;
        }
    }

    public static final String c(long j10) {
        if (j10 == 9205357640488583168L) {
            return "Unspecified";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) O1.f.g(O1.h.c(j10)));
        sb2.append('x');
        sb2.append((Object) O1.f.g(O1.h.b(j10)));
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:255:0x05ee  */
    public static final void d(RemoteViews remoteViews, o1 o1Var, X2.k kVar) {
        G0 g10;
        int i10;
        G0 g11;
        boolean z10;
        RemoteViews remoteViews2;
        if (kVar instanceof p135g3.n) {
            p135g3.n nVar = (p135g3.n) kVar;
            G0 g12 = G0.Box;
            int size = nVar.f25531c.size();
            X2.s sVar = nVar.f58572d;
            C4987a c4987a = nVar.f58573e;
            C2788x0 c2788x0B = D0.b(remoteViews, o1Var, g12, size, sVar, new C4987a.C0691a(c4987a.f58552a), new C4987a.b(c4987a.f58553b));
            C2787x.a(o1Var, remoteViews, nVar.f58572d, c2788x0B);
            ArrayList<X2.k> arrayList = nVar.f25531c;
            for (X2.k kVar2 : arrayList) {
                kVar2.c(kVar2.a().d(new C2742a(nVar.f58573e)));
            }
            b(remoteViews, o1Var, c2788x0B, arrayList);
            return;
        }
        int i11 = 16;
        if (kVar instanceof X2.l) {
            X2.l lVar = (X2.l) kVar;
            if (Build.VERSION.SDK_INT < 31) {
                throw new IllegalStateException("Buttons in Android R and below are emulated using a EmittableBox containing the text.");
            }
            C2788x0 c2788x0C = D0.c(remoteViews, o1Var, G0.Button, lVar.f25521d);
            p093e3.d.a(remoteViews, o1Var, c2788x0C.f27924a, lVar.f25532a, lVar.f25533b, lVar.f25534c, 16);
            float f10 = 16;
            X2.s sVarA = H.a(lVar.f25521d.d(new U(lVar.f25522e)), f10);
            lVar.f25521d = sVarA;
            if (sVarA.b(null, c1.f27739a) == null) {
                float f11 = 8;
                lVar.f25521d = lVar.f25521d.d(new p135g3.u(p135g3.t.e(f10), p135g3.t.e(f11), p135g3.t.e(f10), p135g3.t.e(f11), 9));
            }
            C2787x.a(o1Var, remoteViews, lVar.f25521d, c2788x0C);
            return;
        }
        int i12 = 8388613;
        if (kVar instanceof p135g3.p) {
            p135g3.p pVar = (p135g3.p) kVar;
            C2788x0 c2788x0B2 = D0.b(remoteViews, o1Var, (Build.VERSION.SDK_INT < 31 || !X0.a(pVar.f58577d)) ? G0.Row : G0.RadioRow, pVar.f25531c.size(), pVar.f58577d, null, new C4987a.b(pVar.f58579f));
            int i13 = pVar.f58578e;
            int i14 = pVar.f58579f;
            if (i13 == 0) {
                i12 = 8388611;
            } else if (i13 != 2) {
                if (i13 == 1) {
                    i12 = 1;
                } else {
                    C4987a.C0691a.b(i13);
                    i12 = 8388611;
                }
            }
            if (i14 == 0) {
                i11 = 48;
            } else if (i14 == 2) {
                i11 = 80;
            } else if (i14 != 1) {
                C4987a.b.b(i14);
                i11 = 48;
            }
            remoteViews.setInt(c2788x0B2.f27924a, "setGravity", i12 | i11);
            C2787x.a(o1.a(o1Var, 0, null, null, null, 0L, 0, null, 61439), remoteViews, pVar.f58577d, c2788x0B2);
            ArrayList arrayList2 = pVar.f25531c;
            b(remoteViews, o1Var, c2788x0B2, arrayList2);
            if (X0.a(pVar.f58577d)) {
                a(arrayList2);
                return;
            }
            return;
        }
        if (kVar instanceof p135g3.o) {
            p135g3.o oVar = (p135g3.o) kVar;
            C2788x0 c2788x0B3 = D0.b(remoteViews, o1Var, (Build.VERSION.SDK_INT < 31 || !X0.a(oVar.f58574d)) ? G0.Column : G0.RadioColumn, oVar.f25531c.size(), oVar.f58574d, new C4987a.C0691a(oVar.f58576f), null);
            int i15 = oVar.f58576f;
            int i16 = oVar.f58575e;
            if (i15 == 0) {
                i12 = 8388611;
            } else if (i15 != 2) {
                if (i15 == 1) {
                    i12 = 1;
                } else {
                    C4987a.C0691a.b(i15);
                    i12 = 8388611;
                }
            }
            if (i16 == 0) {
                i11 = 48;
            } else if (i16 == 2) {
                i11 = 80;
            } else if (i16 != 1) {
                C4987a.b.b(i16);
                i11 = 48;
            }
            remoteViews.setInt(c2788x0B3.f27924a, "setGravity", i12 | i11);
            C2787x.a(o1.a(o1Var, 0, null, null, null, 0L, 0, null, 61439), remoteViews, oVar.f58574d, c2788x0B3);
            ArrayList arrayList3 = oVar.f25531c;
            b(remoteViews, o1Var, c2788x0B3, arrayList3);
            if (X0.a(oVar.f58574d)) {
                a(arrayList3);
                return;
            }
            return;
        }
        if (kVar instanceof p236l3.a) {
            p236l3.a aVar = (p236l3.a) kVar;
            C2788x0 c2788x0C2 = D0.c(remoteViews, o1Var, G0.Text, aVar.f63407d);
            p093e3.d.a(remoteViews, o1Var, c2788x0C2.f27924a, aVar.f25532a, aVar.f25533b, aVar.f25534c, 48);
            C2787x.a(o1Var, remoteViews, aVar.f63407d, c2788x0C2);
            return;
        }
        boolean z11 = kVar instanceof p027b3.c;
        C4987a c4987a2 = C4987a.f58548e;
        if (z11) {
            p027b3.c cVar = (p027b3.c) kVar;
            if (cVar.f25531c.size() != 1 || !kotlin.jvm.internal.l.c(cVar.f25528d, c4987a2)) {
                throw new IllegalArgumentException("Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
            }
            d(remoteViews, o1Var, (X2.k) p042bi.v.b0(cVar.f25531c));
            return;
        }
        boolean z12 = kVar instanceof p027b3.a;
        long j10 = o1Var.f27850j;
        C2792z0 c2792z0 = o1Var.f27844d;
        boolean z13 = o1Var.f27846f;
        Context context = o1Var.f27841a;
        if (z12) {
            p027b3.a aVar2 = (p027b3.a) kVar;
            C2788x0 c2788x0C3 = D0.c(remoteViews, o1Var, G0.List, aVar2.f35001d);
            if (z13) {
                throw new IllegalStateException("Glance does not support nested list views.");
            }
            PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(), 184549384, null);
            int i17 = c2788x0C3.f27924a;
            remoteViews.setPendingIntentTemplate(i17, activity);
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            o1 o1VarA = o1.a(o1Var, 0, null, null, null, 0L, i17, null, 64479);
            boolean z14 = false;
            int i18 = 0;
            for (Object obj : aVar2.f25531c) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                X2.k kVar3 = (X2.k) obj;
                kotlin.jvm.internal.l.e(kVar3, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem");
                long j11 = ((p027b3.c) kVar3).f35004f;
                RemoteViews remoteViewsE = e(o1.a(o1VarA, 0, new AtomicInteger(1048576), null, null, 0L, i18, null, 64447), Bd.c.l(kVar3), c2792z0.a(kVar3));
                arrayList4.add(Long.valueOf(j11));
                arrayList5.add(remoteViewsE);
                z14 = z14 || j11 > -4611686018427387904L;
                i18 = i19;
            }
            int size2 = D0.f27629c;
            if (size2 < 1) {
                ArrayList arrayList6 = new ArrayList(p042bi.p.A(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList6.add(Integer.valueOf(((RemoteViews) it.next()).getLayoutId()));
                }
                size2 = p042bi.v.U(arrayList6).size();
            }
            C2782u0.a(remoteViews, o1Var, i17, c(j10), new Y0(p042bi.v.N0(arrayList4), (RemoteViews[]) arrayList5.toArray(new RemoteViews[0]), z14, Math.max(size2, 1)));
            C2787x.a(o1Var, remoteViews, aVar2.f35001d, c2788x0C3);
            return;
        }
        if (kVar instanceof L) {
            L l = (L) kVar;
            if (l.f25531c.isEmpty()) {
                remoteViews2 = l.f27660f;
                if (remoteViews2 == null) {
                    kotlin.jvm.internal.l.m("remoteViews");
                    throw null;
                }
            } else {
                if (l.f27659e == -1) {
                    throw new IllegalStateException("To add children to an `AndroidRemoteViews`, its `containerViewId` must be set.");
                }
                RemoteViews remoteViews3 = l.f27660f;
                if (remoteViews3 == null) {
                    kotlin.jvm.internal.l.m("remoteViews");
                    throw null;
                }
                RemoteViews remoteViews4 = new RemoteViews(remoteViews3);
                remoteViews4.removeAllViews(l.f27659e);
                int i20 = 0;
                for (Object obj2 : l.f25531c) {
                    int i21 = i20 + 1;
                    if (i20 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    X2.k kVar4 = (X2.k) obj2;
                    Z0 z0A = D0.a(o1Var, kVar4.a(), i20);
                    o1 o1VarC = o1Var.c(z0A);
                    RemoteViews remoteViews5 = z0A.f27715a;
                    d(remoteViews5, o1VarC, kVar4);
                    int i22 = l.f27659e;
                    if (Build.VERSION.SDK_INT >= 31) {
                        b1.a(remoteViews4, i22, remoteViews5, i20);
                    } else {
                        remoteViews4.addView(i22, remoteViews5);
                    }
                    i20 = i21;
                }
                remoteViews2 = remoteViews4;
            }
            C2788x0 c2788x0C4 = D0.c(remoteViews, o1Var, G0.Frame, l.f27658d);
            C2787x.a(o1Var, remoteViews, l.f27658d, c2788x0C4);
            int i23 = c2788x0C4.f27924a;
            remoteViews.removeAllViews(i23);
            if (Build.VERSION.SDK_INT >= 31) {
                b1.a(remoteViews, i23, remoteViews2, 0);
                return;
            } else {
                remoteViews.addView(i23, remoteViews2);
                return;
            }
        }
        if (kVar instanceof M) {
            M m10 = (M) kVar;
            int i24 = Build.VERSION.SDK_INT;
            D0.c(remoteViews, o1Var, i24 >= 31 ? G0.CheckBox : G0.CheckBoxBackport, m10.f27662d);
            if (i24 >= 31) {
                p093e3.a.a(remoteViews, Re.M.f(remoteViews, o1Var, R.id.checkBox, 0, 12));
                throw null;
            }
            int iF = Re.M.f(remoteViews, o1Var, R.id.checkBoxIcon, 0, 12);
            Re.M.f(remoteViews, o1Var, R.id.checkBoxText, 0, 12);
            remoteViews.setBoolean(iF, "setEnabled", false);
            throw null;
        }
        if (kVar instanceof p135g3.q) {
            p135g3.q qVar = (p135g3.q) kVar;
            C2787x.a(o1Var, remoteViews, qVar.f58580a, D0.c(remoteViews, o1Var, G0.Frame, qVar.f58580a));
            return;
        }
        if (kVar instanceof T) {
            T t9 = (T) kVar;
            int i25 = Build.VERSION.SDK_INT;
            C2788x0 c2788x0C5 = D0.c(remoteViews, o1Var, i25 >= 31 ? G0.Swtch : G0.SwtchBackport, t9.f27683d);
            if (i25 >= 31) {
                p093e3.a.a(remoteViews, c2788x0C5.f27924a);
                throw null;
            }
            Re.M.f(remoteViews, o1Var, R.id.switchText, 0, 12);
            int iF2 = Re.M.f(remoteViews, o1Var, R.id.switchThumb, 0, 12);
            int iF3 = Re.M.f(remoteViews, o1Var, R.id.switchTrack, 0, 12);
            remoteViews.setBoolean(iF2, "setEnabled", false);
            remoteViews.setBoolean(iF3, "setEnabled", false);
            throw null;
        }
        if (kVar instanceof X2.n) {
            X2.n nVar2 = (X2.n) kVar;
            boolean zC = X2.D.c(nVar2);
            int i26 = nVar2.f25527e;
            if (i26 == 0) {
                g11 = zC ? G0.ImageCropDecorative : G0.ImageCrop;
            } else if (i26 == 1) {
                g11 = zC ? G0.ImageFitDecorative : G0.ImageFit;
            } else if (i26 == 2) {
                g11 = zC ? G0.ImageFillBoundsDecorative : G0.ImageFillBounds;
            } else {
                p135g3.m.a(i26);
                g11 = G0.ImageFit;
            }
            C2788x0 c2788x0C6 = D0.c(remoteViews, o1Var, g11, nVar2.f25523a);
            X2.E e10 = nVar2.f25524b;
            boolean z15 = e10 instanceof C2699a;
            int i27 = c2788x0C6.f27924a;
            if (z15) {
                remoteViews.setImageViewResource(i27, ((C2699a) e10).f25505a);
            } else if (e10 instanceof C2703e) {
                remoteViews.setImageViewBitmap(i27, ((C2703e) e10).f25511a);
            } else if (e10 instanceof p1) {
                ((p1) e10).getClass();
                remoteViews.setImageViewUri(i27, null);
            } else {
                if (!(e10 instanceof X2.v)) {
                    throw new IllegalArgumentException("An unsupported ImageProvider type was used.");
                }
                ((X2.v) e10).getClass();
                remoteViews.setImageViewIcon(i27, null);
            }
            InterfaceC2705g interfaceC2705g = nVar2.f25525c;
            if (interfaceC2705g != null) {
                if (interfaceC2705g instanceof X2.F) {
                    int i28 = Build.VERSION.SDK_INT;
                    p254m3.a aVar3 = ((X2.F) interfaceC2705g).f25504a;
                    if (i28 < 31) {
                        remoteViews.setInt(i27, "setColorFilter", F3.m.L(aVar3.a(context)));
                    } else if (aVar3 instanceof p114f3.c) {
                        p114f3.c cVar2 = (p114f3.c) aVar3;
                        B2.d.f(remoteViews, i27, "setColorFilter", F3.m.L(cVar2.f57869a), F3.m.L(cVar2.f57870b));
                    } else if (aVar3 instanceof p254m3.d) {
                        B2.d.d(remoteViews, i27, "setColorFilter", ((p254m3.d) aVar3).f65083a);
                    } else {
                        remoteViews.setInt(i27, "setColorFilter", F3.m.L(aVar3.a(context)));
                    }
                } else {
                    if (!(interfaceC2705g instanceof m1)) {
                        throw new IllegalArgumentException("An unsupported ColorFilter was used.");
                    }
                    if (Build.VERSION.SDK_INT <= 30) {
                        int iL = F3.m.L(F3.m.c(context.getColor(((m1) interfaceC2705g).f27823a.f65083a)));
                        remoteViews.setInt(i27, "setColorFilter", iL);
                        remoteViews.setInt(i27, "setImageAlpha", Color.alpha(iL));
                    } else {
                        new Throwable();
                    }
                }
            }
            Float f12 = nVar2.f25526d;
            if (f12 != null) {
                remoteViews.setInt(i27, "setImageAlpha", p425ui.j.h((int) Math.rint(p425ui.j.g(f12.floatValue(), 0.0f, 1.0f) * 255), 0, 255));
            }
            C2787x.a(o1Var, remoteViews, nVar2.f25523a, c2788x0C6);
            if (nVar2.f25527e != 1) {
                z10 = false;
            } else {
                p135g3.E e11 = (p135g3.E) nVar2.f25523a.b(null, p093e3.b.f57095a);
                p254m3.b bVar = e11 != null ? e11.f58545a : null;
                m3.b.e eVar = m3.b.e.f65081a;
                if (!kotlin.jvm.internal.l.c(bVar, eVar)) {
                    p135g3.r rVar = (p135g3.r) nVar2.f25523a.b(null, p093e3.c.f57096a);
                    if (!kotlin.jvm.internal.l.c(rVar != null ? rVar.f58581a : null, eVar)) {
                        z10 = false;
                    }
                }
                z10 = true;
            }
            remoteViews.setBoolean(i27, "setAdjustViewBounds", z10);
            return;
        }
        if (kVar instanceof P) {
            P p8 = (P) kVar;
            C2788x0 c2788x0C7 = D0.c(remoteViews, o1Var, G0.LinearProgressIndicator, p8.f27672a);
            int i29 = c2788x0C7.f27924a;
            remoteViews.setProgressBar(i29, 100, (int) (0.0f * 100), false);
            if (Build.VERSION.SDK_INT >= 31) {
                p254m3.c cVar3 = p8.f27673b;
                if (cVar3 != null) {
                    B2.d.h(remoteViews, i29, "setProgressTintList", ColorStateList.valueOf(F3.m.L(cVar3.f65082a)));
                } else {
                    Objects.toString(cVar3);
                }
                p254m3.c cVar4 = p8.f27674c;
                if (cVar4 != null) {
                    B2.d.h(remoteViews, i29, "setProgressBackgroundTintList", ColorStateList.valueOf(F3.m.L(cVar4.f65082a)));
                } else {
                    Objects.toString(cVar4);
                }
            }
            C2787x.a(o1Var, remoteViews, p8.f27672a, c2788x0C7);
            return;
        }
        if (kVar instanceof N) {
            N n10 = (N) kVar;
            C2788x0 c2788x0C8 = D0.c(remoteViews, o1Var, G0.CircularProgressIndicator, n10.f27667a);
            int i30 = c2788x0C8.f27924a;
            remoteViews.setProgressBar(i30, 0, 0, true);
            if (Build.VERSION.SDK_INT >= 31) {
                p254m3.c cVar5 = n10.f27668b;
                if (cVar5 != null) {
                    B2.d.h(remoteViews, i30, "setIndeterminateTintList", ColorStateList.valueOf(F3.m.L(cVar5.f65082a)));
                } else {
                    Objects.toString(cVar5);
                }
            }
            C2787x.a(o1Var, remoteViews, n10.f27667a, c2788x0C8);
            return;
        }
        if (!(kVar instanceof p027b3.d)) {
            if (kVar instanceof p027b3.f) {
                p027b3.f fVar = (p027b3.f) kVar;
                if (fVar.f25531c.size() != 1 || !kotlin.jvm.internal.l.c(fVar.f25528d, c4987a2)) {
                    throw new IllegalArgumentException("Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
                }
                d(remoteViews, o1Var, (X2.k) p042bi.v.b0(fVar.f25531c));
                return;
            }
            if (kVar instanceof Q) {
                Q q2 = (Q) kVar;
                int i31 = Build.VERSION.SDK_INT;
                C2788x0 c2788x0C9 = D0.c(remoteViews, o1Var, i31 >= 31 ? G0.RadioButton : G0.RadioButtonBackport, q2.f27676d);
                if (i31 >= 31) {
                    p093e3.a.a(remoteViews, c2788x0C9.f27924a);
                    throw null;
                }
                Re.M.f(remoteViews, o1Var, R.id.radioText, 0, 12);
                remoteViews.setBoolean(Re.M.f(remoteViews, o1Var, R.id.radioIcon, 0, 12), "setEnabled", false);
                throw null;
            }
            if (!(kVar instanceof S)) {
                throw new IllegalArgumentException("Unknown element type " + kVar.getClass().getCanonicalName());
            }
            S s10 = (S) kVar;
            int size3 = s10.f25531c.size();
            ArrayList arrayList7 = s10.f25531c;
            if (size3 > 1) {
                throw new IllegalArgumentException(("Size boxes can only have at most one child " + arrayList7.size() + ". The normalization of the composition tree failed.").toString());
            }
            X2.k kVar5 = (X2.k) p042bi.v.d0(arrayList7);
            if (kVar5 != null) {
                d(remoteViews, o1Var, kVar5);
                return;
            }
            return;
        }
        p027b3.d dVar = (p027b3.d) kVar;
        b3.g.b bVar2 = dVar.f35006e;
        if (kotlin.jvm.internal.l.c(bVar2, new b3.g.b(1))) {
            g10 = G0.VerticalGridOneColumn;
        } else if (kotlin.jvm.internal.l.c(bVar2, new b3.g.b(2))) {
            g10 = G0.VerticalGridTwoColumns;
        } else if (kotlin.jvm.internal.l.c(bVar2, new b3.g.b(3))) {
            g10 = G0.VerticalGridThreeColumns;
        } else if (kotlin.jvm.internal.l.c(bVar2, new b3.g.b(4))) {
            g10 = G0.VerticalGridFourColumns;
        } else {
            g10 = kotlin.jvm.internal.l.c(bVar2, new b3.g.b(5)) ? G0.VerticalGridFiveColumns : G0.VerticalGridAutoFit;
        }
        C2788x0 c2788x0C10 = D0.c(remoteViews, o1Var, g10, dVar.f35005d);
        if (z13) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        b3.g.b bVar3 = dVar.f35006e;
        if (bVar3 != null && (1 > (i10 = bVar3.f35008a) || i10 >= 6)) {
            throw new IllegalArgumentException("Only counts from 1 to 5 are supported.");
        }
        PendingIntent activity2 = PendingIntent.getActivity(context, 0, new Intent(), 184549384, null);
        int i32 = c2788x0C10.f27924a;
        remoteViews.setPendingIntentTemplate(i32, activity2);
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        o1 o1VarA2 = o1.a(o1Var, 0, null, null, null, 0L, i32, null, 64479);
        boolean z16 = false;
        int i33 = 0;
        for (Object obj3 : dVar.f25531c) {
            int i34 = i33 + 1;
            if (i33 < 0) {
                p042bi.o.z();
                throw null;
            }
            X2.k kVar6 = (X2.k) obj3;
            kotlin.jvm.internal.l.e(kVar6, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem");
            RemoteViews remoteViewsE2 = e(o1.a(o1VarA2, 0, new AtomicInteger(1048576), null, null, 0L, i33, null, 64447), Bd.c.l(kVar6), c2792z0.a(kVar6));
            arrayList8.add(0L);
            arrayList9.add(remoteViewsE2);
            i33 = i34;
            z16 = true;
        }
        int size4 = D0.f27629c;
        if (size4 < 1) {
            ArrayList arrayList10 = new ArrayList(p042bi.p.A(arrayList9, 10));
            Iterator it2 = arrayList9.iterator();
            while (it2.hasNext()) {
                arrayList10.add(Integer.valueOf(((RemoteViews) it2.next()).getLayoutId()));
            }
            size4 = p042bi.v.U(arrayList10).size();
        }
        C2782u0.a(remoteViews, o1Var, i32, c(j10), new Y0(p042bi.v.N0(arrayList8), (RemoteViews[]) arrayList9.toArray(new RemoteViews[0]), z16, Math.max(size4, 1)));
        int i35 = Build.VERSION.SDK_INT;
        C2787x.a(o1Var, remoteViews, dVar.f35005d, c2788x0C10);
    }

    public static final RemoteViews e(o1 o1Var, List<? extends X2.k> list, int i10) {
        List<? extends X2.k> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!(((X2.k) it.next()) instanceof S)) {
                    X2.k kVar = (X2.k) p042bi.v.z0(list);
                    Z0 z0A = D0.a(o1Var, kVar.a(), i10);
                    o1 o1VarC = o1Var.c(z0A);
                    RemoteViews remoteViews = z0A.f27715a;
                    d(remoteViews, o1VarC, kVar);
                    return remoteViews;
                }
            }
        }
        Object objB0 = p042bi.v.b0(list);
        kotlin.jvm.internal.l.e(objB0, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        k1 k1Var = ((S) objB0).f27681e;
        List<? extends X2.k> list3 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list3, 10));
        for (X2.k kVar2 : list3) {
            kotlin.jvm.internal.l.e(kVar2, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            S s10 = (S) kVar2;
            long j10 = s10.f27680d;
            Z0 z0A2 = D0.a(o1Var, s10.a(), i10);
            o1 o1VarA = o1.a(o1Var.b(z0A2.f27716b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), j10, 0, null, 64703);
            RemoteViews remoteViews2 = z0A2.f27715a;
            d(remoteViews2, o1VarA, kVar2);
            arrayList.add(new Pair(new SizeF(O1.h.c(j10), O1.h.b(j10)), remoteViews2));
        }
        if (k1Var instanceof k1.c) {
            return (RemoteViews) ((Pair) p042bi.v.z0(arrayList)).getSecond();
        }
        if (!(k1Var instanceof k1.b) && !kotlin.jvm.internal.l.c(k1Var, k1.a.f27794a)) {
            throw new p020ai.n();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C2754g.a(p042bi.H.y(arrayList));
        }
        if (arrayList.size() != 1 && arrayList.size() != 2) {
            throw new IllegalArgumentException("unsupported views size");
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add((RemoteViews) ((Pair) it2.next()).getSecond());
        }
        int size = arrayList2.size();
        if (size == 1) {
            return (RemoteViews) arrayList2.get(0);
        }
        if (size == 2) {
            return new RemoteViews((RemoteViews) arrayList2.get(0), (RemoteViews) arrayList2.get(1));
        }
        throw new IllegalArgumentException("There must be between 1 and 2 views.");
    }

    public static final RemoteViews f(Context context, int i10, a1 a1Var, C2792z0 c2792z0, int i11, ComponentName componentName, C2780t0 c2780t0) {
        return e(new o1(context, i10, context.getResources().getConfiguration().getLayoutDirection() == 1, c2792z0, -1, false, new AtomicInteger(-1), new C2788x0(0, 0, null, 7), new AtomicBoolean(false), 9205357640488583168L, -1, false, null, componentName, c2780t0), a1Var.f25531c, i11);
    }
}
