package p713jb;

import ai.C8541r;
import android.content.Context;
import android.net.ConnectivityManager;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import com.apple.android.music.storeapi.stores.BagInMemoryStore;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p003A3.RunnableC0046a;
import p161Hb.C1917e;
import p161Hb.C1920h;
import p292Nj.C4125s;
import p292Nj.InterfaceC4123r;
import p306Oc.C4446c;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p852rb.C22942a;

/* JADX INFO: renamed from: jb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19485j {

    /* JADX INFO: renamed from: c */
    public InterfaceC18310e f62643c;

    /* JADX INFO: renamed from: a */
    public final String f62641a = C19485j.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final BagInMemoryStore f62642b = new BagInMemoryStore();

    /* JADX INFO: renamed from: d */
    public final ArrayList f62644d = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: jb.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: V1 */
        public static final a f62645V1;

        /* JADX INFO: renamed from: V2 */
        public static final a f62646V2;

        static {
            a aVar = new a("V1", 0);
            f62645V1 = aVar;
            a aVar2 = new a("V2", 1);
            f62646V2 = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C19485j() {
        C19484i c19484i = C19484i.f62639a;
        RunnableC0046a runnableC0046a = new RunnableC0046a(this, 5);
        c19484i.getClass();
        C19484i.f62640b.add(runnableC0046a);
    }

    /* JADX INFO: renamed from: a */
    public final Object m25840a(C20307b.a aVar, a aVar2, AbstractC18775c abstractC18775c) throws Throwable {
        Throwable th2;
        Bag bagM6170c;
        Bag bagM6170c2;
        BagKey bagKeyFromCurrent = BagKey.INSTANCE.fromCurrent();
        synchronized (this) {
            try {
                InterfaceC4123r<Bag> interfaceC4123rBagForKey = this.f62642b.bagForKey(bagKeyFromCurrent);
                boolean z10 = true;
                if (interfaceC4123rBagForKey != null) {
                    try {
                        if (interfaceC4123rBagForKey.mo6136z() && (bagM6170c = interfaceC4123rBagForKey.m6170c()) != null && bagM6170c.expired() && aVar != C20307b.a.AllowsExpiredBag) {
                            interfaceC4123rBagForKey = null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (interfaceC4123rBagForKey != null && interfaceC4123rBagForKey.mo6136z() && (bagM6170c2 = interfaceC4123rBagForKey.m6170c()) != null && bagM6170c2.expired()) {
                    C20307b.a aVar3 = C20307b.a.None;
                }
                InterfaceC4123r<Bag> c4125s = aVar != C20307b.a.IgnoresCache ? interfaceC4123rBagForKey : null;
                if (c4125s == null) {
                    Objects.toString(bagKeyFromCurrent);
                    this.f62643c = abstractC18775c.getContext();
                    c4125s = new C4125s<>();
                    this.f62642b.cacheBag(c4125s, bagKeyFromCurrent);
                } else {
                    z10 = false;
                }
                boolean z11 = z10;
                InterfaceC4123r<Bag> interfaceC4123r = c4125s;
                Unit unit = Unit.f64582a;
                return z11 ? m25842c(interfaceC4123r, bagKeyFromCurrent, aVar, aVar2, abstractC18775c) : m25841b(interfaceC4123r, abstractC18775c);
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m25841b(InterfaceC4123r interfaceC4123r, AbstractC18775c abstractC18775c) {
        C19487l c19487l;
        C19485j c19485j;
        boolean z10;
        if (abstractC18775c instanceof C19487l) {
            c19487l = (C19487l) abstractC18775c;
            int i10 = c19487l.f62655e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19487l.f62655e = i10 - Integer.MIN_VALUE;
            } else {
                c19487l = new C19487l(this, abstractC18775c);
            }
        } else {
            c19487l = new C19487l(this, abstractC18775c);
        }
        Object obj = c19487l.f62653c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19487l.f62655e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            boolean zMo6136z = interfaceC4123r.mo6136z();
            c19487l.f62651a = this;
            c19487l.f62652b = zMo6136z;
            c19487l.f62655e = 1;
            Object objMo6171l = interfaceC4123r.mo6171l(c19487l);
            if (objMo6171l == enumC18475a) {
                return enumC18475a;
            }
            c19485j = this;
            z10 = zMo6136z;
            obj = objMo6171l;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c19487l.f62652b;
            c19485j = c19487l.f62651a;
            C8541r.m11034b(obj);
        }
        Bag bag = (Bag) obj;
        bag.setSource(z10 ? Bag.Source.Cache : Bag.Source.NetworkInFlight);
        String str = c19485j.f62641a;
        bag.toString();
        if (z10) {
        }
        return bag;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r10 == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25842c(InterfaceC4123r interfaceC4123r, BagKey bagKey, C20307b.a aVar, a aVar2, AbstractC18775c abstractC18775c) throws Exception {
        C19488m c19488m;
        Bag bag;
        if (abstractC18775c instanceof C19488m) {
            c19488m = (C19488m) abstractC18775c;
            int i10 = c19488m.f62661f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19488m.f62661f = i10 - Integer.MIN_VALUE;
            } else {
                c19488m = new C19488m(this, abstractC18775c);
            }
        } else {
            c19488m = new C19488m(this, abstractC18775c);
        }
        Object objM3218a = c19488m.f62659d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19488m.f62661f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM3218a);
                if (aVar2 == a.f62645V1) {
                    PrivateStoreApi.Companion companion = PrivateStoreApi.INSTANCE;
                    c19488m.f62656a = this;
                    c19488m.f62657b = interfaceC4123r;
                    c19488m.f62658c = bagKey;
                    c19488m.f62661f = 1;
                    objM3218a = C1917e.m3217b(c19488m);
                    if (objM3218a == enumC18475a) {
                    }
                    bag = (Bag) objM3218a;
                } else {
                    PrivateStoreApi.Companion companion2 = PrivateStoreApi.INSTANCE;
                    c19488m.f62656a = this;
                    c19488m.f62657b = interfaceC4123r;
                    c19488m.f62658c = bagKey;
                    c19488m.f62661f = 2;
                    objM3218a = C1920h.m3218a(aVar, c19488m);
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                bagKey = c19488m.f62658c;
                interfaceC4123r = c19488m.f62657b;
                this = c19488m.f62656a;
                C8541r.m11034b(objM3218a);
                bag = (Bag) objM3218a;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bagKey = c19488m.f62658c;
                interfaceC4123r = c19488m.f62657b;
                this = c19488m.f62656a;
                C8541r.m11034b(objM3218a);
                bag = (Bag) objM3218a;
            }
            this.getClass();
            Objects.toString(bag);
            if (interfaceC4123r != null) {
                interfaceC4123r.m6253u(bag);
            }
            BagKey bagKeyFromCurrent = BagKey.INSTANCE.fromCurrent();
            BagInMemoryStore bagInMemoryStore = this.f62642b;
            if (bagInMemoryStore.bagForKey(bagKeyFromCurrent) == null && interfaceC4123r != null) {
                bagInMemoryStore.cacheBag(interfaceC4123r, bagKeyFromCurrent);
            }
            Context context = (Context) C4446c.m6770h().m26776a().f2300a;
            Iterator it = this.f62644d.iterator();
            while (it.hasNext()) {
                ((InterfaceC21237p) it.next()).invoke(bag, context);
            }
            return bag;
        } catch (Exception e10) {
            String str = this.f62641a;
            if ((e10 instanceof C22942a) && ((Boolean) C4446c.m6770h().f65934e.getValue()).booleanValue()) {
                Object systemService = ((Context) C4446c.m6770h().m26776a().f2300a).getSystemService("connectivity");
                C19981l.m26523e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                connectivityManager.registerDefaultNetworkCallback(new C19486k(connectivityManager, this));
            }
            if (interfaceC4123r != null) {
                interfaceC4123r.mo6252t(e10);
            }
            synchronized (this) {
                this.f62642b.remove(bagKey);
                Unit unit = Unit.f64582a;
                throw e10;
            }
        }
    }
}
