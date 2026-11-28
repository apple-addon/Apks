package p196J4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p987z3.BinderC25730i;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: J4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2788u<V> {

    /* JADX INFO: renamed from: g */
    public static final String f9126g;

    /* JADX INFO: renamed from: h */
    public static final String f9127h;

    /* JADX INFO: renamed from: i */
    public static final String f9128i;

    /* JADX INFO: renamed from: j */
    public static final String f9129j;

    /* JADX INFO: renamed from: k */
    public static final String f9130k;

    /* JADX INFO: renamed from: l */
    public static final String f9131l;

    /* JADX INFO: renamed from: a */
    public final int f9132a;

    /* JADX INFO: renamed from: b */
    public final long f9133b;

    /* JADX INFO: renamed from: c */
    public final V f9134c;

    /* JADX INFO: renamed from: d */
    public final int f9135d;

    /* JADX INFO: renamed from: e */
    public final AbstractServiceC2541A1.a f9136e;

    /* JADX INFO: renamed from: f */
    public final C2787t4 f9137f;

    static {
        int i10 = C0519d0.f1713a;
        f9126g = Integer.toString(0, 36);
        f9127h = Integer.toString(1, 36);
        f9128i = Integer.toString(2, 36);
        f9129j = Integer.toString(3, 36);
        f9130k = Integer.toString(4, 36);
        f9131l = Integer.toString(5, 36);
    }

    public C2788u(int i10, long j10, AbstractServiceC2541A1.a aVar, C2787t4 c2787t4, V v9, int i11) {
        this.f9132a = i10;
        this.f9133b = j10;
        this.f9136e = aVar;
        this.f9137f = c2787t4;
        this.f9134c = v9;
        this.f9135d = i11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[LOOP:0: B:28:0x0065->B:30:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX INFO: renamed from: a */
    public static C2788u m4645a(int i10, Bundle bundle) {
        C2787t4 c2787t4;
        C2787t4 c2787t5;
        int i11;
        String str;
        Bundle bundle2;
        IBinder binder;
        AbstractC6765E<Bundle> abstractC6765EM32136a;
        AbstractC6765E.a aVar;
        int i12 = bundle.getInt(f9126g, 0);
        long j10 = bundle.getLong(f9127h, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f9128i);
        Object objM32159b = null;
        AbstractServiceC2541A1.a aVarM4058a = bundle3 == null ? null : AbstractServiceC2541A1.a.m4058a(bundle3);
        Bundle bundle4 = bundle.getBundle(f9131l);
        if (bundle4 == null) {
            if (i12 != 0) {
                c2787t5 = new C2787t4(i12);
            } else {
                c2787t4 = null;
            }
            i11 = bundle.getInt(f9130k);
            if (i11 != 1) {
                str = f9129j;
                if (i11 != 2) {
                    bundle2 = bundle.getBundle(str);
                    if (bundle2 != null) {
                        objM32159b = C25744w.m32159b(i10, bundle2);
                    }
                } else if (i11 != 3) {
                    binder = bundle.getBinder(str);
                    if (binder != null) {
                        abstractC6765EM32136a = BinderC25730i.m32136a(binder);
                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                        aVar = new AbstractC6765E.a();
                        for (int i13 = 0; i13 < abstractC6765EM32136a.size(); i13++) {
                            Bundle bundle5 = abstractC6765EM32136a.get(i13);
                            bundle5.getClass();
                            aVar.m9111c(C25744w.m32159b(i10, bundle5));
                        }
                        objM32159b = aVar.m9128g();
                    }
                } else if (i11 != 4) {
                    throw new IllegalStateException();
                }
            }
            return new C2788u(i12, j10, aVarM4058a, c2787t4, objM32159b, i11);
        }
        c2787t5 = C2787t4.m4643a(bundle4);
        c2787t4 = c2787t5;
        i11 = bundle.getInt(f9130k);
        if (i11 != 1) {
            str = f9129j;
            if (i11 != 2) {
                bundle2 = bundle.getBundle(str);
                if (bundle2 != null) {
                    objM32159b = C25744w.m32159b(i10, bundle2);
                }
            } else if (i11 != 3) {
                binder = bundle.getBinder(str);
                if (binder != null) {
                    abstractC6765EM32136a = BinderC25730i.m32136a(binder);
                    AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                    aVar = new AbstractC6765E.a();
                    while (i13 < abstractC6765EM32136a.size()) {
                        Bundle bundle6 = abstractC6765EM32136a.get(i13);
                        bundle6.getClass();
                        aVar.m9111c(C25744w.m32159b(i10, bundle6));
                    }
                    objM32159b = aVar.m9128g();
                }
            } else if (i11 != 4) {
                throw new IllegalStateException();
            }
        }
        return new C2788u(i12, j10, aVarM4058a, c2787t4, objM32159b, i11);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: b */
    public static <V> C2788u<V> m4646b(int i10) {
        C2787t4 c2787t4 = new C2787t4("no error message provided", i10, Bundle.EMPTY);
        return new C2788u<>(c2787t4.f9123a, SystemClock.elapsedRealtime(), null, c2787t4, null, 4);
    }

    /* JADX INFO: renamed from: c */
    public static C2788u<C25744w> m4647c(C25744w c25744w, AbstractServiceC2541A1.a aVar) {
        m4649e(c25744w);
        return new C2788u<>(0, SystemClock.elapsedRealtime(), aVar, null, c25744w, 2);
    }

    /* JADX INFO: renamed from: d */
    public static C2788u<AbstractC6765E<C25744w>> m4648d(List<C25744w> list, AbstractServiceC2541A1.a aVar) {
        Iterator<C25744w> it = list.iterator();
        while (it.hasNext()) {
            m4649e(it.next());
        }
        return new C2788u<>(0, SystemClock.elapsedRealtime(), aVar, null, AbstractC6765E.m9125y(list), 3);
    }

    /* JADX INFO: renamed from: e */
    public static void m4649e(C25744w c25744w) {
        C1255m.m2199m("mediaId must not be empty", !TextUtils.isEmpty(c25744w.f88925a));
        C25746y c25746y = c25744w.f88928d;
        C1255m.m2199m("mediaMetadata must specify isBrowsable", c25746y.f89127r != null);
        C1255m.m2199m("mediaMetadata must specify isPlayable", c25746y.f89128s != null);
    }
}
