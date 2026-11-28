package p196J4;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2740m {

    /* JADX INFO: renamed from: A */
    public static final String f8815A;

    /* JADX INFO: renamed from: B */
    public static final String f8816B;

    /* JADX INFO: renamed from: C */
    public static final String f8817C;

    /* JADX INFO: renamed from: o */
    public static final String f8818o;

    /* JADX INFO: renamed from: p */
    public static final String f8819p;

    /* JADX INFO: renamed from: q */
    public static final String f8820q;

    /* JADX INFO: renamed from: r */
    public static final String f8821r;

    /* JADX INFO: renamed from: s */
    public static final String f8822s;

    /* JADX INFO: renamed from: t */
    public static final String f8823t;

    /* JADX INFO: renamed from: u */
    public static final String f8824u;

    /* JADX INFO: renamed from: v */
    public static final String f8825v;

    /* JADX INFO: renamed from: w */
    public static final String f8826w;

    /* JADX INFO: renamed from: x */
    public static final String f8827x;

    /* JADX INFO: renamed from: y */
    public static final String f8828y;

    /* JADX INFO: renamed from: z */
    public static final String f8829z;

    /* JADX INFO: renamed from: a */
    public final int f8830a;

    /* JADX INFO: renamed from: b */
    public final int f8831b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2770r f8832c;

    /* JADX INFO: renamed from: d */
    public final PendingIntent f8833d;

    /* JADX INFO: renamed from: e */
    public final C2781s4 f8834e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC25705F.a f8835f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC25705F.a f8836g;

    /* JADX INFO: renamed from: h */
    public final Bundle f8837h;

    /* JADX INFO: renamed from: i */
    public final Bundle f8838i;

    /* JADX INFO: renamed from: j */
    public final C2745m4 f8839j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6765E<C2698f> f8840k;

    /* JADX INFO: renamed from: l */
    public final AbstractC6765E<C2698f> f8841l;

    /* JADX INFO: renamed from: m */
    public final MediaSession.Token f8842m;

    /* JADX INFO: renamed from: n */
    public final C6809l0 f8843n;

    /* JADX INFO: renamed from: J4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Binder {
        public a() {
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f8818o = Integer.toString(0, 36);
        f8819p = Integer.toString(1, 36);
        f8820q = Integer.toString(2, 36);
        f8821r = Integer.toString(9, 36);
        f8822s = Integer.toString(14, 36);
        f8823t = Integer.toString(13, 36);
        f8824u = Integer.toString(3, 36);
        f8825v = Integer.toString(4, 36);
        f8826w = Integer.toString(5, 36);
        f8827x = Integer.toString(6, 36);
        f8828y = Integer.toString(11, 36);
        f8829z = Integer.toString(7, 36);
        f8815A = Integer.toString(8, 36);
        f8816B = Integer.toString(10, 36);
        f8817C = Integer.toString(12, 36);
    }

    public C2740m(int i10, int i11, InterfaceC2770r interfaceC2770r, PendingIntent pendingIntent, AbstractC6765E abstractC6765E, AbstractC6765E abstractC6765E2, C6809l0 c6809l0, C2781s4 c2781s4, InterfaceC25705F.a aVar, InterfaceC25705F.a aVar2, Bundle bundle, Bundle bundle2, C2745m4 c2745m4, MediaSession.Token token) {
        this.f8830a = i10;
        this.f8831b = i11;
        this.f8832c = interfaceC2770r;
        this.f8833d = pendingIntent;
        this.f8840k = abstractC6765E;
        this.f8841l = abstractC6765E2;
        this.f8843n = c6809l0;
        this.f8834e = c2781s4;
        this.f8835f = aVar;
        this.f8836g = aVar2;
        this.f8837h = bundle;
        this.f8838i = bundle2;
        this.f8839j = c2745m4;
        this.f8842m = token;
    }

    /* JADX INFO: renamed from: a */
    public static C2740m m4497a(Bundle bundle) {
        C6809l0 c6809l0M9128g;
        C6809l0 c6809l0M9128g2;
        C6809l0 c6809l0M9128g3;
        InterfaceC2770r interfaceC2770r;
        IBinder binder = bundle.getBinder(f8816B);
        if (binder instanceof a) {
            return C2740m.this;
        }
        int i10 = bundle.getInt(f8818o, 0);
        int i11 = bundle.getInt(f8815A, 0);
        IBinder binder2 = bundle.getBinder(f8819p);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f8820q);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f8821r);
        if (parcelableArrayList != null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                bundle2.getClass();
                aVar.m9111c(C2698f.m4361i(i11, bundle2));
            }
            c6809l0M9128g = aVar.m9128g();
        } else {
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            c6809l0M9128g = C6809l0.f23112e;
        }
        C6809l0 c6809l0 = c6809l0M9128g;
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f8822s);
        if (parcelableArrayList2 != null) {
            AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
            for (int i13 = 0; i13 < parcelableArrayList2.size(); i13++) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i13);
                bundle3.getClass();
                aVar2.m9111c(C2698f.m4361i(i11, bundle3));
            }
            c6809l0M9128g2 = aVar2.m9128g();
        } else {
            AbstractC6765E.b bVar4 = AbstractC6765E.f22962b;
            c6809l0M9128g2 = C6809l0.f23112e;
        }
        C6809l0 c6809l1 = c6809l0M9128g2;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f8823t);
        if (parcelableArrayList3 != null) {
            AbstractC6765E.b bVar5 = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar3 = new AbstractC6765E.a();
            for (int i14 = 0; i14 < parcelableArrayList3.size(); i14++) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i14);
                bundle4.getClass();
                aVar3.m9111c(C2698f.m4361i(i11, bundle4));
            }
            c6809l0M9128g3 = aVar3.m9128g();
        } else {
            AbstractC6765E.b bVar6 = AbstractC6765E.f22962b;
            c6809l0M9128g3 = C6809l0.f23112e;
        }
        C6809l0 c6809l2 = c6809l0M9128g3;
        Bundle bundle5 = bundle.getBundle(f8824u);
        C2781s4 c2781s4M4616a = bundle5 == null ? C2781s4.f9108b : C2781s4.m4616a(bundle5);
        Bundle bundle6 = bundle.getBundle(f8826w);
        InterfaceC25705F.a aVarM32076b = bundle6 == null ? InterfaceC25705F.a.f88375b : InterfaceC25705F.a.m32076b(bundle6);
        Bundle bundle7 = bundle.getBundle(f8825v);
        InterfaceC25705F.a aVarM32076b2 = bundle7 == null ? InterfaceC25705F.a.f88375b : InterfaceC25705F.a.m32076b(bundle7);
        Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f8827x));
        Bundle bundleM1000n2 = C0519d0.m1000n(bundle.getBundle(f8828y));
        Bundle bundle8 = bundle.getBundle(f8829z);
        C2745m4 c2745m4M4499r = bundle8 == null ? C2745m4.f8857H : C2745m4.m4499r(i11, bundle8);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f8817C);
        Bundle bundle9 = bundleM1000n2;
        int i15 = InterfaceC2770r.a.f9084f;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2770r)) {
            InterfaceC2770r.a.C25969a c25969a = new InterfaceC2770r.a.C25969a();
            c25969a.f9085f = iBinder;
            interfaceC2770r = c25969a;
        } else {
            interfaceC2770r = (InterfaceC2770r) iInterfaceQueryLocalInterface;
        }
        if (bundleM1000n == null) {
            bundleM1000n = Bundle.EMPTY;
        }
        Bundle bundle10 = bundleM1000n;
        if (bundle9 == null) {
            bundle9 = Bundle.EMPTY;
        }
        return new C2740m(i10, i11, interfaceC2770r, pendingIntent, c6809l0, c6809l1, c6809l2, c2781s4M4616a, aVarM32076b2, aVarM32076b, bundle10, bundle9, c2745m4M4499r, token);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Bundle m4498b(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f8818o, this.f8830a);
        bundle.putBinder(f8819p, this.f8832c.asBinder());
        bundle.putParcelable(f8820q, this.f8833d);
        AbstractC6765E<C2698f> abstractC6765E = this.f8840k;
        boolean zIsEmpty = abstractC6765E.isEmpty();
        String str = f8821r;
        if (!zIsEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC6765E.size());
            Iterator<C2698f> it = abstractC6765E.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m4371o(i10));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        AbstractC6765E<C2698f> abstractC6765E2 = this.f8841l;
        if (!abstractC6765E2.isEmpty()) {
            if (i10 >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(abstractC6765E2.size());
                Iterator<C2698f> it2 = abstractC6765E2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().m4371o(i10));
                }
                bundle.putParcelableArrayList(f8822s, arrayList2);
            } else {
                C6809l0 c6809l0M4362j = C2698f.m4362j(abstractC6765E2, true, true, 9);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(c6809l0M4362j.f23114d);
                AbstractC6765E.b bVarListIterator = c6809l0M4362j.listIterator(0);
                while (bVarListIterator.hasNext()) {
                    arrayList3.add(((C2698f) bVarListIterator.next()).m4371o(i10));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        C6809l0 c6809l0 = this.f8843n;
        if (!c6809l0.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(c6809l0.f23114d);
            AbstractC6765E.b bVarListIterator2 = c6809l0.listIterator(0);
            while (bVarListIterator2.hasNext()) {
                arrayList4.add(((C2698f) bVarListIterator2.next()).m4371o(i10));
            }
            bundle.putParcelableArrayList(f8823t, arrayList4);
        }
        bundle.putBundle(f8824u, this.f8834e.m4617b());
        InterfaceC25705F.a aVar = this.f8835f;
        bundle.putBundle(f8825v, aVar.m32078c());
        InterfaceC25705F.a aVar2 = this.f8836g;
        bundle.putBundle(f8826w, aVar2.m32078c());
        bundle.putBundle(f8827x, this.f8837h);
        bundle.putBundle(f8828y, this.f8838i);
        bundle.putBundle(f8829z, this.f8839j.m4516q(C2733k4.m4488d(aVar, aVar2), false, false).m4518t(i10));
        bundle.putInt(f8815A, this.f8831b);
        MediaSession.Token token = this.f8842m;
        if (token != null) {
            bundle.putParcelable(f8817C, token);
        }
        return bundle;
    }
}
