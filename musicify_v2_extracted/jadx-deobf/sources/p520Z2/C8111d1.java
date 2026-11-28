package p520Z2;

import ai.C8537n;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.SizeF;
import android.widget.RemoteViews;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p024B2.C0224d;
import p035Bd.C0354c;
import p112F3.C1255m;
import p295O1.C4292f;
import p295O1.C4294h;
import p371Re.C5173M;
import p480X2.C7593D;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7602e;
import p480X2.C7609l;
import p480X2.C7611n;
import p480X2.C7619v;
import p480X2.InterfaceC7594E;
import p480X2.InterfaceC7604g;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p561b3.AbstractC9764g;
import p561b3.C9758a;
import p561b3.C9760c;
import p561b3.C9761d;
import p561b3.C9763f;
import p613e3.C18232a;
import p613e3.C18233b;
import p613e3.C18234c;
import p613e3.C18235d;
import p632f3.C18385c;
import p651g3.C18640E;
import p651g3.C18641a;
import p651g3.C18653m;
import p651g3.C18654n;
import p651g3.C18655o;
import p651g3.C18656p;
import p651g3.C18657q;
import p651g3.C18658r;
import p651g3.C18660t;
import p651g3.C18661u;
import p743l3.C20120a;
import p759m3.AbstractC20570b;
import p759m3.C20571c;
import p759m3.C20572d;
import p759m3.InterfaceC20569a;
import p902ui.C23539j;

/* JADX INFO: renamed from: Z2.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8111d1 {
    /* JADX INFO: renamed from: a */
    public static final void m10630a(ArrayList arrayList) {
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC7608k interfaceC7608k = (InterfaceC7608k) it.next();
                if (interfaceC7608k instanceof C8081Q) {
                    ((C8081Q) interfaceC7608k).getClass();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10631b(RemoteViews remoteViews, C8144o1 c8144o1, C8166x0 c8166x0, ArrayList arrayList) {
        int i10 = 0;
        for (Object obj : C10083v.m14420G0(arrayList, 10)) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            m10633d(remoteViews, c8144o1.m10670b(c8166x0, i10), (InterfaceC7608k) obj);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m10632c(long j10) {
        if (j10 == 9205357640488583168L) {
            return "Unspecified";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) C4292f.m6473g(C4294h.m6477c(j10)));
        sb2.append('x');
        sb2.append((Object) C4292f.m6473g(C4294h.m6476b(j10)));
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:255:0x05ee  */
    /* JADX INFO: renamed from: d */
    public static final void m10633d(RemoteViews remoteViews, C8144o1 c8144o1, InterfaceC7608k interfaceC7608k) {
        EnumC8062G0 enumC8062G0;
        int i10;
        EnumC8062G0 enumC8062G1;
        boolean z10;
        RemoteViews remoteViews2;
        if (interfaceC7608k instanceof C18654n) {
            C18654n c18654n = (C18654n) interfaceC7608k;
            EnumC8062G0 enumC8062G2 = EnumC8062G0.Box;
            int size = c18654n.f25876c.size();
            InterfaceC7616s interfaceC7616s = c18654n.f60127d;
            C18641a c18641a = c18654n.f60128e;
            C8166x0 c8166x0M10606b = C8056D0.m10606b(remoteViews, c8144o1, enumC8062G2, size, interfaceC7616s, new C18641a.a(c18641a.f60107a), new C18641a.b(c18641a.f60108b));
            C8165x.m10685a(c8144o1, remoteViews, c18654n.f60127d, c8166x0M10606b);
            ArrayList<InterfaceC7608k> arrayList = c18654n.f25876c;
            for (InterfaceC7608k interfaceC7608k2 : arrayList) {
                interfaceC7608k2.mo10108c(interfaceC7608k2.mo10106a().mo10110d(new C8100a(c18654n.f60128e)));
            }
            m10631b(remoteViews, c8144o1, c8166x0M10606b, arrayList);
            return;
        }
        int i11 = 16;
        if (interfaceC7608k instanceof C7609l) {
            C7609l c7609l = (C7609l) interfaceC7608k;
            if (Build.VERSION.SDK_INT < 31) {
                throw new IllegalStateException("Buttons in Android R and below are emulated using a EmittableBox containing the text.");
            }
            C8166x0 c8166x0M10607c = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.Button, c7609l.f25866d);
            C18235d.m24249a(remoteViews, c8144o1, c8166x0M10607c.f28319a, c7609l.f25877a, c7609l.f25878b, c7609l.f25879c, 16);
            float f10 = 16;
            InterfaceC7616s interfaceC7616sM10616a = C8063H.m10616a(c7609l.f25866d.mo10110d(new C8088U(c7609l.f25867e)), f10);
            c7609l.f25866d = interfaceC7616sM10616a;
            if (interfaceC7616sM10616a.mo10104b(null, C8108c1.f28131a) == null) {
                float f11 = 8;
                c7609l.f25866d = c7609l.f25866d.mo10110d(new C18661u(C18660t.m24790e(f10), C18660t.m24790e(f11), C18660t.m24790e(f10), C18660t.m24790e(f11), 9));
            }
            C8165x.m10685a(c8144o1, remoteViews, c7609l.f25866d, c8166x0M10607c);
            return;
        }
        int i12 = 8388613;
        if (interfaceC7608k instanceof C18656p) {
            C18656p c18656p = (C18656p) interfaceC7608k;
            C8166x0 c8166x0M10606b2 = C8056D0.m10606b(remoteViews, c8144o1, (Build.VERSION.SDK_INT < 31 || !C8095X0.m10626a(c18656p.f60132d)) ? EnumC8062G0.Row : EnumC8062G0.RadioRow, c18656p.f25876c.size(), c18656p.f60132d, null, new C18641a.b(c18656p.f60134f));
            int i13 = c18656p.f60133e;
            int i14 = c18656p.f60134f;
            if (i13 == 0) {
                i12 = 8388611;
            } else if (i13 != 2) {
                if (i13 == 1) {
                    i12 = 1;
                } else {
                    C18641a.a.m24778b(i13);
                    i12 = 8388611;
                }
            }
            if (i14 == 0) {
                i11 = 48;
            } else if (i14 == 2) {
                i11 = 80;
            } else if (i14 != 1) {
                C18641a.b.m24780b(i14);
                i11 = 48;
            }
            remoteViews.setInt(c8166x0M10606b2.f28319a, "setGravity", i12 | i11);
            C8165x.m10685a(C8144o1.m10669a(c8144o1, 0, null, null, null, 0L, 0, null, 61439), remoteViews, c18656p.f60132d, c8166x0M10606b2);
            ArrayList arrayList2 = c18656p.f25876c;
            m10631b(remoteViews, c8144o1, c8166x0M10606b2, arrayList2);
            if (C8095X0.m10626a(c18656p.f60132d)) {
                m10630a(arrayList2);
                return;
            }
            return;
        }
        if (interfaceC7608k instanceof C18655o) {
            C18655o c18655o = (C18655o) interfaceC7608k;
            C8166x0 c8166x0M10606b3 = C8056D0.m10606b(remoteViews, c8144o1, (Build.VERSION.SDK_INT < 31 || !C8095X0.m10626a(c18655o.f60129d)) ? EnumC8062G0.Column : EnumC8062G0.RadioColumn, c18655o.f25876c.size(), c18655o.f60129d, new C18641a.a(c18655o.f60131f), null);
            int i15 = c18655o.f60131f;
            int i16 = c18655o.f60130e;
            if (i15 == 0) {
                i12 = 8388611;
            } else if (i15 != 2) {
                if (i15 == 1) {
                    i12 = 1;
                } else {
                    C18641a.a.m24778b(i15);
                    i12 = 8388611;
                }
            }
            if (i16 == 0) {
                i11 = 48;
            } else if (i16 == 2) {
                i11 = 80;
            } else if (i16 != 1) {
                C18641a.b.m24780b(i16);
                i11 = 48;
            }
            remoteViews.setInt(c8166x0M10606b3.f28319a, "setGravity", i12 | i11);
            C8165x.m10685a(C8144o1.m10669a(c8144o1, 0, null, null, null, 0L, 0, null, 61439), remoteViews, c18655o.f60129d, c8166x0M10606b3);
            ArrayList arrayList3 = c18655o.f25876c;
            m10631b(remoteViews, c8144o1, c8166x0M10606b3, arrayList3);
            if (C8095X0.m10626a(c18655o.f60129d)) {
                m10630a(arrayList3);
                return;
            }
            return;
        }
        if (interfaceC7608k instanceof C20120a) {
            C20120a c20120a = (C20120a) interfaceC7608k;
            C8166x0 c8166x0M10607c2 = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.Text, c20120a.f65031d);
            C18235d.m24249a(remoteViews, c8144o1, c8166x0M10607c2.f28319a, c20120a.f25877a, c20120a.f25878b, c20120a.f25879c, 48);
            C8165x.m10685a(c8144o1, remoteViews, c20120a.f65031d, c8166x0M10607c2);
            return;
        }
        boolean z11 = interfaceC7608k instanceof C9760c;
        C18641a c18641a2 = C18641a.f60103e;
        if (z11) {
            C9760c c9760c = (C9760c) interfaceC7608k;
            if (c9760c.f25876c.size() != 1 || !C19981l.m26521c(c9760c.f25873d, c18641a2)) {
                throw new IllegalArgumentException("Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
            }
            m10633d(remoteViews, c8144o1, (InterfaceC7608k) C10083v.m14446b0(c9760c.f25876c));
            return;
        }
        boolean z12 = interfaceC7608k instanceof C9758a;
        long j10 = c8144o1.f28243j;
        C8170z0 c8170z0 = c8144o1.f28237d;
        boolean z13 = c8144o1.f28239f;
        Context context = c8144o1.f28234a;
        if (z12) {
            C9758a c9758a = (C9758a) interfaceC7608k;
            C8166x0 c8166x0M10607c3 = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.List, c9758a.f35545d);
            if (z13) {
                throw new IllegalStateException("Glance does not support nested list views.");
            }
            PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(), 184549384, null);
            int i17 = c8166x0M10607c3.f28319a;
            remoteViews.setPendingIntentTemplate(i17, activity);
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            C8144o1 c8144o1M10669a = C8144o1.m10669a(c8144o1, 0, null, null, null, 0L, i17, null, 64479);
            boolean z14 = false;
            int i18 = 0;
            for (Object obj : c9758a.f25876c) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                InterfaceC7608k interfaceC7608k3 = (InterfaceC7608k) obj;
                C19981l.m26523e(interfaceC7608k3, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem");
                long j11 = ((C9760c) interfaceC7608k3).f35548f;
                RemoteViews remoteViewsM10634e = m10634e(C8144o1.m10669a(c8144o1M10669a, 0, new AtomicInteger(1048576), null, null, 0L, i18, null, 64447), C0354c.m568l(interfaceC7608k3), c8170z0.m10689a(interfaceC7608k3));
                arrayList4.add(Long.valueOf(j11));
                arrayList5.add(remoteViewsM10634e);
                z14 = z14 || j11 > -4611686018427387904L;
                i18 = i19;
            }
            int size2 = C8056D0.f28021c;
            if (size2 < 1) {
                ArrayList arrayList6 = new ArrayList(C10077p.m14397A(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList6.add(Integer.valueOf(((RemoteViews) it.next()).getLayoutId()));
                }
                size2 = C10083v.m14438U(arrayList6).size();
            }
            C8160u0.m10679a(remoteViews, c8144o1, i17, m10632c(j10), new C8097Y0(C10083v.m14427N0(arrayList4), (RemoteViews[]) arrayList5.toArray(new RemoteViews[0]), z14, Math.max(size2, 1)));
            C8165x.m10685a(c8144o1, remoteViews, c9758a.f35545d, c8166x0M10607c3);
            return;
        }
        if (interfaceC7608k instanceof C8071L) {
            C8071L c8071l = (C8071L) interfaceC7608k;
            if (c8071l.f25876c.isEmpty()) {
                remoteViews2 = c8071l.f28052f;
                if (remoteViews2 == null) {
                    C19981l.m26531m("remoteViews");
                    throw null;
                }
            } else {
                if (c8071l.f28051e == -1) {
                    throw new IllegalStateException("To add children to an `AndroidRemoteViews`, its `containerViewId` must be set.");
                }
                RemoteViews remoteViews3 = c8071l.f28052f;
                if (remoteViews3 == null) {
                    C19981l.m26531m("remoteViews");
                    throw null;
                }
                RemoteViews remoteViews4 = new RemoteViews(remoteViews3);
                remoteViews4.removeAllViews(c8071l.f28051e);
                int i20 = 0;
                for (Object obj2 : c8071l.f25876c) {
                    int i21 = i20 + 1;
                    if (i20 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    InterfaceC7608k interfaceC7608k4 = (InterfaceC7608k) obj2;
                    C8099Z0 c8099z0M10605a = C8056D0.m10605a(c8144o1, interfaceC7608k4.mo10106a(), i20);
                    C8144o1 c8144o1M10671c = c8144o1.m10671c(c8099z0M10605a);
                    RemoteViews remoteViews5 = c8099z0M10605a.f28107a;
                    m10633d(remoteViews5, c8144o1M10671c, interfaceC7608k4);
                    int i22 = c8071l.f28051e;
                    if (Build.VERSION.SDK_INT >= 31) {
                        C8105b1.m10629a(remoteViews4, i22, remoteViews5, i20);
                    } else {
                        remoteViews4.addView(i22, remoteViews5);
                    }
                    i20 = i21;
                }
                remoteViews2 = remoteViews4;
            }
            C8166x0 c8166x0M10607c4 = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.Frame, c8071l.f28050d);
            C8165x.m10685a(c8144o1, remoteViews, c8071l.f28050d, c8166x0M10607c4);
            int i23 = c8166x0M10607c4.f28319a;
            remoteViews.removeAllViews(i23);
            if (Build.VERSION.SDK_INT >= 31) {
                C8105b1.m10629a(remoteViews, i23, remoteViews2, 0);
                return;
            } else {
                remoteViews.addView(i23, remoteViews2);
                return;
            }
        }
        if (interfaceC7608k instanceof C8073M) {
            C8073M c8073m = (C8073M) interfaceC7608k;
            int i24 = Build.VERSION.SDK_INT;
            C8056D0.m10607c(remoteViews, c8144o1, i24 >= 31 ? EnumC8062G0.CheckBox : EnumC8062G0.CheckBoxBackport, c8073m.f28054d);
            if (i24 >= 31) {
                C18232a.m24248a(remoteViews, C5173M.m7513f(remoteViews, c8144o1, R.id.checkBox, 0, 12));
                throw null;
            }
            int iM7513f = C5173M.m7513f(remoteViews, c8144o1, R.id.checkBoxIcon, 0, 12);
            C5173M.m7513f(remoteViews, c8144o1, R.id.checkBoxText, 0, 12);
            remoteViews.setBoolean(iM7513f, "setEnabled", false);
            throw null;
        }
        if (interfaceC7608k instanceof C18657q) {
            C18657q c18657q = (C18657q) interfaceC7608k;
            C8165x.m10685a(c8144o1, remoteViews, c18657q.f60135a, C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.Frame, c18657q.f60135a));
            return;
        }
        if (interfaceC7608k instanceof C8086T) {
            C8086T c8086t = (C8086T) interfaceC7608k;
            int i25 = Build.VERSION.SDK_INT;
            C8166x0 c8166x0M10607c5 = C8056D0.m10607c(remoteViews, c8144o1, i25 >= 31 ? EnumC8062G0.Swtch : EnumC8062G0.SwtchBackport, c8086t.f28075d);
            if (i25 >= 31) {
                C18232a.m24248a(remoteViews, c8166x0M10607c5.f28319a);
                throw null;
            }
            C5173M.m7513f(remoteViews, c8144o1, R.id.switchText, 0, 12);
            int iM7513f2 = C5173M.m7513f(remoteViews, c8144o1, R.id.switchThumb, 0, 12);
            int iM7513f3 = C5173M.m7513f(remoteViews, c8144o1, R.id.switchTrack, 0, 12);
            remoteViews.setBoolean(iM7513f2, "setEnabled", false);
            remoteViews.setBoolean(iM7513f3, "setEnabled", false);
            throw null;
        }
        if (interfaceC7608k instanceof C7611n) {
            C7611n c7611n = (C7611n) interfaceC7608k;
            boolean zM10095c = C7593D.m10095c(c7611n);
            int i26 = c7611n.f25872e;
            if (i26 == 0) {
                enumC8062G1 = zM10095c ? EnumC8062G0.ImageCropDecorative : EnumC8062G0.ImageCrop;
            } else if (i26 == 1) {
                enumC8062G1 = zM10095c ? EnumC8062G0.ImageFitDecorative : EnumC8062G0.ImageFit;
            } else if (i26 == 2) {
                enumC8062G1 = zM10095c ? EnumC8062G0.ImageFillBoundsDecorative : EnumC8062G0.ImageFillBounds;
            } else {
                C18653m.m24784a(i26);
                enumC8062G1 = EnumC8062G0.ImageFit;
            }
            C8166x0 c8166x0M10607c6 = C8056D0.m10607c(remoteViews, c8144o1, enumC8062G1, c7611n.f25868a);
            InterfaceC7594E interfaceC7594E = c7611n.f25869b;
            boolean z15 = interfaceC7594E instanceof C7598a;
            int i27 = c8166x0M10607c6.f28319a;
            if (z15) {
                remoteViews.setImageViewResource(i27, ((C7598a) interfaceC7594E).f25850a);
            } else if (interfaceC7594E instanceof C7602e) {
                remoteViews.setImageViewBitmap(i27, ((C7602e) interfaceC7594E).f25856a);
            } else if (interfaceC7594E instanceof C8147p1) {
                ((C8147p1) interfaceC7594E).getClass();
                remoteViews.setImageViewUri(i27, null);
            } else {
                if (!(interfaceC7594E instanceof C7619v)) {
                    throw new IllegalArgumentException("An unsupported ImageProvider type was used.");
                }
                ((C7619v) interfaceC7594E).getClass();
                remoteViews.setImageViewIcon(i27, null);
            }
            InterfaceC7604g interfaceC7604g = c7611n.f25870c;
            if (interfaceC7604g != null) {
                if (interfaceC7604g instanceof C7595F) {
                    int i28 = Build.VERSION.SDK_INT;
                    InterfaceC20569a interfaceC20569a = ((C7595F) interfaceC7604g).f25849a;
                    if (i28 < 31) {
                        remoteViews.setInt(i27, "setColorFilter", C1255m.m2187L(interfaceC20569a.mo24551a(context)));
                    } else if (interfaceC20569a instanceof C18385c) {
                        C18385c c18385c = (C18385c) interfaceC20569a;
                        C0224d.m457f(remoteViews, i27, "setColorFilter", C1255m.m2187L(c18385c.f59411a), C1255m.m2187L(c18385c.f59412b));
                    } else if (interfaceC20569a instanceof C20572d) {
                        C0224d.m455d(remoteViews, i27, "setColorFilter", ((C20572d) interfaceC20569a).f66734a);
                    } else {
                        remoteViews.setInt(i27, "setColorFilter", C1255m.m2187L(interfaceC20569a.mo24551a(context)));
                    }
                } else {
                    if (!(interfaceC7604g instanceof C8138m1)) {
                        throw new IllegalArgumentException("An unsupported ColorFilter was used.");
                    }
                    if (Build.VERSION.SDK_INT <= 30) {
                        int iM2187L = C1255m.m2187L(C1255m.m2189c(context.getColor(((C8138m1) interfaceC7604g).f28216a.f66734a)));
                        remoteViews.setInt(i27, "setColorFilter", iM2187L);
                        remoteViews.setInt(i27, "setImageAlpha", Color.alpha(iM2187L));
                    } else {
                        new Throwable();
                    }
                }
            }
            Float f12 = c7611n.f25871d;
            if (f12 != null) {
                remoteViews.setInt(i27, "setImageAlpha", C23539j.m29860h((int) Math.rint(C23539j.m29859g(f12.floatValue(), 0.0f, 1.0f) * 255), 0, 255));
            }
            C8165x.m10685a(c8144o1, remoteViews, c7611n.f25868a, c8166x0M10607c6);
            if (c7611n.f25872e != 1) {
                z10 = false;
            } else {
                C18640E c18640e = (C18640E) c7611n.f25868a.mo10104b(null, C18233b.f58609a);
                AbstractC20570b abstractC20570b = c18640e != null ? c18640e.f60100a : null;
                AbstractC20570b.e eVar = AbstractC20570b.e.f66732a;
                if (!C19981l.m26521c(abstractC20570b, eVar)) {
                    C18658r c18658r = (C18658r) c7611n.f25868a.mo10104b(null, C18234c.f58610a);
                    if (!C19981l.m26521c(c18658r != null ? c18658r.f60136a : null, eVar)) {
                        z10 = false;
                    }
                }
                z10 = true;
            }
            remoteViews.setBoolean(i27, "setAdjustViewBounds", z10);
            return;
        }
        if (interfaceC7608k instanceof C8079P) {
            C8079P c8079p = (C8079P) interfaceC7608k;
            C8166x0 c8166x0M10607c7 = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.LinearProgressIndicator, c8079p.f28064a);
            int i29 = c8166x0M10607c7.f28319a;
            remoteViews.setProgressBar(i29, 100, (int) (0.0f * 100), false);
            if (Build.VERSION.SDK_INT >= 31) {
                C20571c c20571c = c8079p.f28065b;
                if (c20571c != null) {
                    C0224d.m459h(remoteViews, i29, "setProgressTintList", ColorStateList.valueOf(C1255m.m2187L(c20571c.f66733a)));
                } else {
                    Objects.toString(c20571c);
                }
                C20571c c20571c2 = c8079p.f28066c;
                if (c20571c2 != null) {
                    C0224d.m459h(remoteViews, i29, "setProgressBackgroundTintList", ColorStateList.valueOf(C1255m.m2187L(c20571c2.f66733a)));
                } else {
                    Objects.toString(c20571c2);
                }
            }
            C8165x.m10685a(c8144o1, remoteViews, c8079p.f28064a, c8166x0M10607c7);
            return;
        }
        if (interfaceC7608k instanceof C8075N) {
            C8075N c8075n = (C8075N) interfaceC7608k;
            C8166x0 c8166x0M10607c8 = C8056D0.m10607c(remoteViews, c8144o1, EnumC8062G0.CircularProgressIndicator, c8075n.f28059a);
            int i30 = c8166x0M10607c8.f28319a;
            remoteViews.setProgressBar(i30, 0, 0, true);
            if (Build.VERSION.SDK_INT >= 31) {
                C20571c c20571c3 = c8075n.f28060b;
                if (c20571c3 != null) {
                    C0224d.m459h(remoteViews, i30, "setIndeterminateTintList", ColorStateList.valueOf(C1255m.m2187L(c20571c3.f66733a)));
                } else {
                    Objects.toString(c20571c3);
                }
            }
            C8165x.m10685a(c8144o1, remoteViews, c8075n.f28059a, c8166x0M10607c8);
            return;
        }
        if (!(interfaceC7608k instanceof C9761d)) {
            if (interfaceC7608k instanceof C9763f) {
                C9763f c9763f = (C9763f) interfaceC7608k;
                if (c9763f.f25876c.size() != 1 || !C19981l.m26521c(c9763f.f25873d, c18641a2)) {
                    throw new IllegalArgumentException("Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
                }
                m10633d(remoteViews, c8144o1, (InterfaceC7608k) C10083v.m14446b0(c9763f.f25876c));
                return;
            }
            if (interfaceC7608k instanceof C8081Q) {
                C8081Q c8081q = (C8081Q) interfaceC7608k;
                int i31 = Build.VERSION.SDK_INT;
                C8166x0 c8166x0M10607c9 = C8056D0.m10607c(remoteViews, c8144o1, i31 >= 31 ? EnumC8062G0.RadioButton : EnumC8062G0.RadioButtonBackport, c8081q.f28068d);
                if (i31 >= 31) {
                    C18232a.m24248a(remoteViews, c8166x0M10607c9.f28319a);
                    throw null;
                }
                C5173M.m7513f(remoteViews, c8144o1, R.id.radioText, 0, 12);
                remoteViews.setBoolean(C5173M.m7513f(remoteViews, c8144o1, R.id.radioIcon, 0, 12), "setEnabled", false);
                throw null;
            }
            if (!(interfaceC7608k instanceof C8084S)) {
                throw new IllegalArgumentException("Unknown element type " + interfaceC7608k.getClass().getCanonicalName());
            }
            C8084S c8084s = (C8084S) interfaceC7608k;
            int size3 = c8084s.f25876c.size();
            ArrayList arrayList7 = c8084s.f25876c;
            if (size3 > 1) {
                throw new IllegalArgumentException(("Size boxes can only have at most one child " + arrayList7.size() + ". The normalization of the composition tree failed.").toString());
            }
            InterfaceC7608k interfaceC7608k5 = (InterfaceC7608k) C10083v.m14448d0(arrayList7);
            if (interfaceC7608k5 != null) {
                m10633d(remoteViews, c8144o1, interfaceC7608k5);
                return;
            }
            return;
        }
        C9761d c9761d = (C9761d) interfaceC7608k;
        AbstractC9764g.b bVar = c9761d.f35550e;
        if (C19981l.m26521c(bVar, new AbstractC9764g.b(1))) {
            enumC8062G0 = EnumC8062G0.VerticalGridOneColumn;
        } else if (C19981l.m26521c(bVar, new AbstractC9764g.b(2))) {
            enumC8062G0 = EnumC8062G0.VerticalGridTwoColumns;
        } else if (C19981l.m26521c(bVar, new AbstractC9764g.b(3))) {
            enumC8062G0 = EnumC8062G0.VerticalGridThreeColumns;
        } else if (C19981l.m26521c(bVar, new AbstractC9764g.b(4))) {
            enumC8062G0 = EnumC8062G0.VerticalGridFourColumns;
        } else {
            enumC8062G0 = C19981l.m26521c(bVar, new AbstractC9764g.b(5)) ? EnumC8062G0.VerticalGridFiveColumns : EnumC8062G0.VerticalGridAutoFit;
        }
        C8166x0 c8166x0M10607c10 = C8056D0.m10607c(remoteViews, c8144o1, enumC8062G0, c9761d.f35549d);
        if (z13) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        AbstractC9764g.b bVar2 = c9761d.f35550e;
        if (bVar2 != null && (1 > (i10 = bVar2.f35552a) || i10 >= 6)) {
            throw new IllegalArgumentException("Only counts from 1 to 5 are supported.");
        }
        PendingIntent activity2 = PendingIntent.getActivity(context, 0, new Intent(), 184549384, null);
        int i32 = c8166x0M10607c10.f28319a;
        remoteViews.setPendingIntentTemplate(i32, activity2);
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        C8144o1 c8144o1M10669a2 = C8144o1.m10669a(c8144o1, 0, null, null, null, 0L, i32, null, 64479);
        boolean z16 = false;
        int i33 = 0;
        for (Object obj3 : c9761d.f25876c) {
            int i34 = i33 + 1;
            if (i33 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC7608k interfaceC7608k6 = (InterfaceC7608k) obj3;
            C19981l.m26523e(interfaceC7608k6, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem");
            RemoteViews remoteViewsM10634e2 = m10634e(C8144o1.m10669a(c8144o1M10669a2, 0, new AtomicInteger(1048576), null, null, 0L, i33, null, 64447), C0354c.m568l(interfaceC7608k6), c8170z0.m10689a(interfaceC7608k6));
            arrayList8.add(0L);
            arrayList9.add(remoteViewsM10634e2);
            i33 = i34;
            z16 = true;
        }
        int size4 = C8056D0.f28021c;
        if (size4 < 1) {
            ArrayList arrayList10 = new ArrayList(C10077p.m14397A(arrayList9, 10));
            Iterator it2 = arrayList9.iterator();
            while (it2.hasNext()) {
                arrayList10.add(Integer.valueOf(((RemoteViews) it2.next()).getLayoutId()));
            }
            size4 = C10083v.m14438U(arrayList10).size();
        }
        C8160u0.m10679a(remoteViews, c8144o1, i32, m10632c(j10), new C8097Y0(C10083v.m14427N0(arrayList8), (RemoteViews[]) arrayList9.toArray(new RemoteViews[0]), z16, Math.max(size4, 1)));
        int i35 = Build.VERSION.SDK_INT;
        C8165x.m10685a(c8144o1, remoteViews, c9761d.f35549d, c8166x0M10607c10);
    }

    /* JADX INFO: renamed from: e */
    public static final RemoteViews m10634e(C8144o1 c8144o1, List<? extends InterfaceC7608k> list, int i10) {
        List<? extends InterfaceC7608k> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!(((InterfaceC7608k) it.next()) instanceof C8084S)) {
                    InterfaceC7608k interfaceC7608k = (InterfaceC7608k) C10083v.m14470z0(list);
                    C8099Z0 c8099z0M10605a = C8056D0.m10605a(c8144o1, interfaceC7608k.mo10106a(), i10);
                    C8144o1 c8144o1M10671c = c8144o1.m10671c(c8099z0M10605a);
                    RemoteViews remoteViews = c8099z0M10605a.f28107a;
                    m10633d(remoteViews, c8144o1M10671c, interfaceC7608k);
                    return remoteViews;
                }
            }
        }
        Object objM14446b0 = C10083v.m14446b0(list);
        C19981l.m26523e(objM14446b0, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        InterfaceC8132k1 interfaceC8132k1 = ((C8084S) objM14446b0).f28073e;
        List<? extends InterfaceC7608k> list3 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list3, 10));
        for (InterfaceC7608k interfaceC7608k2 : list3) {
            C19981l.m26523e(interfaceC7608k2, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            C8084S c8084s = (C8084S) interfaceC7608k2;
            long j10 = c8084s.f28072d;
            C8099Z0 c8099z0M10605a2 = C8056D0.m10605a(c8144o1, c8084s.mo10106a(), i10);
            C8144o1 c8144o1M10669a = C8144o1.m10669a(c8144o1.m10670b(c8099z0M10605a2.f28108b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), j10, 0, null, 64703);
            RemoteViews remoteViews2 = c8099z0M10605a2.f28107a;
            m10633d(remoteViews2, c8144o1M10669a, interfaceC7608k2);
            arrayList.add(new Pair(new SizeF(C4294h.m6477c(j10), C4294h.m6476b(j10)), remoteViews2));
        }
        if (interfaceC8132k1 instanceof InterfaceC8132k1.c) {
            return (RemoteViews) ((Pair) C10083v.m14470z0(arrayList)).getSecond();
        }
        if (!(interfaceC8132k1 instanceof InterfaceC8132k1.b) && !C19981l.m26521c(interfaceC8132k1, InterfaceC8132k1.a.f28186a)) {
            throw new C8537n();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C8118g.m10645a(C10056H.m14330y(arrayList));
        }
        if (arrayList.size() != 1 && arrayList.size() != 2) {
            throw new IllegalArgumentException("unsupported views size");
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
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

    /* JADX INFO: renamed from: f */
    public static final RemoteViews m10635f(Context context, int i10, C8102a1 c8102a1, C8170z0 c8170z0, int i11, ComponentName componentName, C8158t0 c8158t0) {
        return m10634e(new C8144o1(context, i10, context.getResources().getConfiguration().getLayoutDirection() == 1, c8170z0, -1, false, new AtomicInteger(-1), new C8166x0(0, 0, null, 7), new AtomicBoolean(false), 9205357640488583168L, -1, false, null, componentName, c8158t0), c8102a1.f25876c, i11);
    }
}
