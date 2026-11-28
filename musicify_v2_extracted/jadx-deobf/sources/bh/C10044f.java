package bh;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kg.C19945f;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19995z;
import p082Dg.C0857a;
import p104Eg.C1097b;
import p215K2.C3111b;
import p215K2.InterfaceC3125i;
import p236L2.C3441b;
import p276N2.C3806c;
import p296O2.AbstractC4310e;
import p296O2.C4311f;
import p352Qg.InterfaceC4796g;
import p534Zg.C8318b;
import p534Zg.C8335s;
import p534Zg.C8340x;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import se.C23192f;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: bh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10044f {

    /* JADX INFO: renamed from: c */
    public static final b f36742c = new b();

    /* JADX INFO: renamed from: d */
    public static final C3806c f36743d = C1097b.m1805e(C8335s.f28948b, new C3441b(a.f36746a), null, 12);

    /* JADX INFO: renamed from: a */
    public final C0857a f36744a;

    /* JADX INFO: renamed from: b */
    public final C10040b f36745b;

    /* JADX INFO: renamed from: bh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C3111b, AbstractC4310e> {

        /* JADX INFO: renamed from: a */
        public static final a f36746a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final AbstractC4310e invoke(C3111b c3111b) {
            C3111b ex = c3111b;
            C19981l.m26525g(ex, "ex");
            if (Build.VERSION.SDK_INT >= 33) {
                C19981l.m26524f(Process.myProcessName(), "myProcessName()");
            } else if (Application.getProcessName() == null) {
                C23192f.m29490a();
            }
            return C4311f.m6541a();
        }
    }

    /* JADX INFO: renamed from: bh.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f36747a = {C19965G.f64588a.mo26500h(new C19995z("dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", b.class))};
    }

    public C10044f(C19945f c19945f, InterfaceC18310e interfaceC18310e, InterfaceC18310e interfaceC18310e2, InterfaceC4796g interfaceC4796g) throws PackageManager.NameNotFoundException {
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        C19981l.m26524f(context, "firebaseApp.applicationContext");
        C8340x.f28982a.getClass();
        C8318b c8318bM10868a = C8340x.m10868a(c19945f);
        C0857a c0857a = new C0857a(context);
        C10042d c10042d = new C10042d(c8318bM10868a, interfaceC18310e);
        f36742c.getClass();
        C10040b c10040b = new C10040b(interfaceC18310e2, interfaceC4796g, c8318bM10868a, c10042d, (InterfaceC3125i) f36743d.m5777a(context, b.f36747a[0]));
        this.f36744a = c0857a;
        this.f36745b = c10040b;
    }

    /* JADX INFO: renamed from: a */
    public final double m14310a() {
        Bundle bundle = (Bundle) this.f36744a.f2867a;
        Double dValueOf = bundle.containsKey("firebase_sessions_sampling_rate") ? Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate")) : null;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        C10043e c10043e = this.f36745b.m14307b().f36758b;
        if (c10043e == null) {
            C19981l.m26531m("sessionConfigs");
            throw null;
        }
        Double d10 = c10043e.f36738b;
        if (d10 != null) {
            double dDoubleValue2 = d10.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r5.m14308d(r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14311b(AbstractC18775c abstractC18775c) {
        C10045g c10045g;
        if (abstractC18775c instanceof C10045g) {
            c10045g = (C10045g) abstractC18775c;
            int i10 = c10045g.f36751d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10045g.f36751d = i10 - Integer.MIN_VALUE;
            } else {
                c10045g = new C10045g(this, abstractC18775c);
            }
        } else {
            c10045g = new C10045g(this, abstractC18775c);
        }
        Object obj = c10045g.f36749b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10045g.f36751d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c10045g.f36748a = this;
            c10045g.f36751d = 1;
            this.f36744a.getClass();
            if (Unit.f64582a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c10045g.f36748a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        C10040b c10040b = this.f36745b;
        c10045g.f36748a = null;
        c10045g.f36751d = 2;
    }
}
