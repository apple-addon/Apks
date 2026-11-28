package p116F7;

import ai.C8537n;
import ai.C8541r;
import android.os.Looper;
import bi.C10083v;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p029B7.C0264i;
import p029B7.InterfaceC0262g;
import p029B7.InterfaceC0263h;
import p073D7.InterfaceC0798d;
import p073D7.InterfaceC0809o;
import p073D7.InterfaceC0815u;
import p095E7.C1010g;
import p095E7.C1021r;
import p095E7.C1022s;
import p211Jj.InterfaceC2940a;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4854b;
import p355Qj.C4855b0;
import p355Qj.C4873k0;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p890u3.C23408a;
import p902ui.C23539j;

/* JADX INFO: renamed from: F7.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1341x {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f4038p = 0;

    /* JADX INFO: renamed from: a */
    public final C23408a f4039a;

    /* JADX INFO: renamed from: b */
    public final BaseCollectionViewModel f4040b;

    /* JADX INFO: renamed from: c */
    public final C1010g f4041c = C1010g.f3225a;

    /* JADX INFO: renamed from: d */
    public final C1021r f4042d;

    /* JADX INFO: renamed from: e */
    public final C1317K f4043e;

    /* JADX INFO: renamed from: f */
    public final C4875l0 f4044f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f4045g;

    /* JADX INFO: renamed from: h */
    public final C4901y0 f4046h;

    /* JADX INFO: renamed from: i */
    public final C4875l0 f4047i;

    /* JADX INFO: renamed from: j */
    public final C4873k0 f4048j;

    /* JADX INFO: renamed from: k */
    public final ConcurrentHashMap.KeySetView<InterfaceC23302c, Boolean> f4049k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f4050l;

    /* JADX INFO: renamed from: m */
    public final C4854b f4051m;

    /* JADX INFO: renamed from: n */
    public final ConcurrentHashMap<String, InterfaceC4124r0> f4052n;

    /* JADX INFO: renamed from: o */
    public boolean f4053o;

    /* JADX INFO: renamed from: F7.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4054a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.SERVICE_OUT_OF_STORAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.SERVICE_PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.SERVICE_DOWNLOAD_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.SERVICE_DOWNLOADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23303d.SERVICE_CONNECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC23303d.START.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC23303d.CANCEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC23303d.ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f4054a = iArr;
        }
    }

    /* JADX INFO: renamed from: F7.x$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$registerTrackProgress$1", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ float f4055a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f4057c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4057c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C1341x.this.new b(this.f4057c, continuation);
            bVar.f4055a = ((Number) obj).floatValue();
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Float f10, Continuation<? super Unit> continuation) {
            return ((b) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C4901y0 c4901y0;
            Object value;
            InterfaceC2940a interfaceC2940aMo4776S;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            float f10 = this.f4055a;
            C1341x c1341x = C1341x.this;
            ConcurrentHashMap<String, InterfaceC4124r0> concurrentHashMap = c1341x.f4052n;
            String str = this.f4057c;
            if (concurrentHashMap.containsKey(str)) {
                float fM29134b = C22829a.m29134b(C23539j.m29859g(f10, 0.0f, 1.0f) * 100) / 100.0f;
                C1317K c1317k = c1341x.f4043e;
                c1317k.getClass();
                do {
                    c4901y0 = c1317k.f4000a;
                    value = c4901y0.getValue();
                    interfaceC2940aMo4776S = (InterfaceC2940a) value;
                    InterfaceC0815u.a aVar = (InterfaceC0815u.a) interfaceC2940aMo4776S.get(str);
                    if (aVar != null) {
                        InterfaceC0815u.a aVarM1461a = InterfaceC0815u.a.m1461a(aVar, null, Float.valueOf(fM29134b), false, false, false, false, 61);
                        if (!C19981l.m26521c(aVarM1461a, aVar)) {
                            interfaceC2940aMo4776S = interfaceC2940aMo4776S.mo4776S(str, aVarM1461a);
                        }
                    }
                } while (!c4901y0.compareAndSet(value, interfaceC2940aMo4776S));
            }
            return Unit.f64582a;
        }
    }

    public C1341x(C23408a c23408a, BaseCollectionViewModel baseCollectionViewModel) {
        this.f4039a = c23408a;
        this.f4040b = baseCollectionViewModel;
        C1021r c1021r = new C1021r(c23408a, new C1342y(this, null), new C1335r(this, 0));
        this.f4042d = c1021r;
        C1317K c1317k = new C1317K();
        this.f4043e = c1317k;
        this.f4044f = c1317k.f4001b;
        this.f4045g = C12357a.m16317m();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C0264i(0));
        this.f4046h = c4901y0M7132a;
        this.f4047i = C12947Q0.m16676f(c4901y0M7132a);
        this.f4048j = c1021r.f3254e;
        this.f4049k = ConcurrentHashMap.newKeySet();
        this.f4051m = C12947Q0.m16678h(new C1307A(this, null));
        this.f4052n = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final boolean m2254a(InterfaceC0798d action) {
        boolean z10;
        InterfaceC0798d interfaceC0798d;
        InterfaceC0263h interfaceC0263h;
        InterfaceC0263h interfaceC0263h2;
        C19981l.m26525g(action, "action");
        if (!C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("dispatchContainer must be called on the main thread");
        }
        InterfaceC0263h current = ((C0264i) this.f4047i.f16334a.getValue()).f942b;
        InterfaceC0263h interfaceC0263h3 = null;
        while (true) {
            C4901y0 c4901y0 = this.f4046h;
            Object value = c4901y0.getValue();
            C0264i c0264iM520a = (C0264i) value;
            if (c0264iM520a.f944d != null) {
                z10 = false;
                interfaceC0798d = action;
            } else {
                C1010g.f3225a.getClass();
                C19981l.m26525g(current, "current");
                if (action.equals(InterfaceC0798d.a.f2683a)) {
                    if (current.equals(InterfaceC0263h.e.f940a)) {
                        interfaceC0263h = InterfaceC0263h.c.f938a;
                        interfaceC0263h2 = interfaceC0263h;
                    } else {
                        interfaceC0263h2 = null;
                    }
                } else if (action.equals(InterfaceC0798d.d.f2686a)) {
                    if (current.equals(InterfaceC0263h.c.f938a) || current.equals(InterfaceC0263h.a.f936a) || current.equals(InterfaceC0263h.b.f937a)) {
                        interfaceC0263h = InterfaceC0263h.d.f939a;
                        interfaceC0263h2 = interfaceC0263h;
                    } else {
                        if (!current.equals(InterfaceC0263h.e.f940a) && !current.equals(InterfaceC0263h.d.f939a)) {
                            throw new C8537n();
                        }
                        interfaceC0263h2 = null;
                    }
                } else if (action.equals(InterfaceC0798d.b.f2684a)) {
                    if (current.equals(InterfaceC0263h.c.f938a)) {
                        interfaceC0263h = InterfaceC0263h.b.f937a;
                        interfaceC0263h2 = interfaceC0263h;
                    } else {
                        interfaceC0263h2 = null;
                    }
                } else {
                    if (!action.equals(InterfaceC0798d.c.f2685a)) {
                        throw new C8537n();
                    }
                    if (current.equals(InterfaceC0263h.a.f936a) || current.equals(InterfaceC0263h.b.f937a)) {
                        interfaceC0263h = InterfaceC0263h.c.f938a;
                        interfaceC0263h2 = interfaceC0263h;
                    } else {
                        if (!current.equals(InterfaceC0263h.e.f940a) && !current.equals(InterfaceC0263h.c.f938a) && !current.equals(InterfaceC0263h.d.f939a)) {
                            throw new C8537n();
                        }
                        interfaceC0263h2 = null;
                    }
                }
                if (interfaceC0263h2 == null) {
                    z10 = false;
                    interfaceC0798d = action;
                } else {
                    interfaceC0798d = action;
                    c0264iM520a = C0264i.m520a(c0264iM520a, null, null, interfaceC0263h2, interfaceC0798d, false, false, 51);
                    z10 = true;
                    interfaceC0263h3 = interfaceC0263h2;
                }
            }
            if (c4901y0.compareAndSet(value, c0264iM520a)) {
                interfaceC0798d.toString();
                Objects.toString(current);
                Objects.toString(interfaceC0263h3);
                if (z10) {
                    m2258e();
                }
                return z10;
            }
            action = interfaceC0798d;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2255b(EnumC23303d enumC23303d) {
        Objects.toString(enumC23303d);
        if (enumC23303d != EnumC23303d.START && !this.f4050l) {
            Objects.toString(enumC23303d);
            return;
        }
        MediaEntity mediaEntityCurrentContainer = this.f4040b.currentContainer();
        C1022s.f3256a.getClass();
        C1022s.m1738b(mediaEntityCurrentContainer, enumC23303d);
        switch (a.f4054a[enumC23303d.ordinal()]) {
            case 8:
                this.f4050l = true;
                m2261h(InterfaceC0262g.b.f932a);
                m2260g(InterfaceC0798d.b.f2684a);
                break;
            case 9:
                this.f4050l = false;
                m2261h(InterfaceC0262g.a.f931a);
                C1022s.m1737a(mediaEntityCurrentContainer, enumC23303d);
                m2264k();
                m2256c();
                m2263j();
                break;
            case 10:
            case 11:
                this.f4050l = false;
                m2261h(InterfaceC0262g.d.f934a);
                C1022s.m1737a(mediaEntityCurrentContainer, enumC23303d);
                m2264k();
                m2256c();
                m2263j();
                break;
        }
        m2258e();
    }

    /* JADX INFO: renamed from: c */
    public final void m2256c() {
        InterfaceC0798d interfaceC0798d = ((C0264i) this.f4046h.getValue()).f944d;
        if (C19981l.m26521c(interfaceC0798d, InterfaceC0798d.c.f2685a) || C19981l.m26521c(interfaceC0798d, InterfaceC0798d.b.f2684a)) {
            m2260g(interfaceC0798d);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2257d(String id2) {
        C4901y0 c4901y0;
        Object value;
        InterfaceC2940a interfaceC2940aMo4776S;
        MediaEntity itemById = this.f4040b.getItemById(id2);
        if (itemById == null) {
            return;
        }
        this.f4041c.getClass();
        InterfaceC0809o interfaceC0809oM1734b = C1010g.m1734b(itemById);
        Objects.toString(interfaceC0809oM1734b);
        C1317K c1317k = this.f4043e;
        c1317k.getClass();
        C19981l.m26525g(id2, "id");
        do {
            c4901y0 = c1317k.f4000a;
            value = c4901y0.getValue();
            interfaceC2940aMo4776S = (InterfaceC2940a) value;
            InterfaceC0815u.a aVar = (InterfaceC0815u.a) interfaceC2940aMo4776S.get(id2);
            if (aVar != null) {
                InterfaceC0815u.a aVarM1461a = InterfaceC0815u.a.m1461a(aVar, interfaceC0809oM1734b, null, false, false, false, false, 62);
                if (!C19981l.m26521c(aVarM1461a, aVar)) {
                    interfaceC2940aMo4776S = interfaceC2940aMo4776S.mo4776S(id2, aVarM1461a);
                }
            }
        } while (!c4901y0.compareAndSet(value, interfaceC2940aMo4776S));
    }

    /* JADX INFO: renamed from: e */
    public final void m2258e() {
        InterfaceC0263h interfaceC0263h;
        Object value;
        C0264i c0264iM520a;
        Object value2;
        BaseCollectionViewModel baseCollectionViewModel = this.f4040b;
        Pair<Integer, Integer> libraryItemCounts = baseCollectionViewModel.getLibraryItemCounts();
        int iIntValue = libraryItemCounts.component1().intValue();
        int iIntValue2 = libraryItemCounts.component2().intValue();
        int iLaunchMode = baseCollectionViewModel.launchMode();
        C4901y0 c4901y0 = this.f4046h;
        boolean z10 = ((C0264i) c4901y0.getValue()).f946f;
        C1010g c1010g = this.f4041c;
        if (z10) {
            c1010g.getClass();
            if (C1010g.m1733a(iLaunchMode, iIntValue, iIntValue2)) {
                do {
                    value2 = c4901y0.getValue();
                } while (!c4901y0.compareAndSet(value2, C0264i.m520a((C0264i) value2, null, null, null, null, false, false, 31)));
            }
        }
        InterfaceC0262g downloadState = ((C0264i) c4901y0.getValue()).f941a;
        boolean z11 = ((C0264i) c4901y0.getValue()).f946f;
        c1010g.getClass();
        C19981l.m26525g(downloadState, "downloadState");
        boolean zM1733a = C1010g.m1733a(iLaunchMode, iIntValue, iIntValue2);
        downloadState.toString();
        if (!z11 && !zM1733a) {
            interfaceC0263h = InterfaceC0263h.e.f940a;
        } else if (downloadState.equals(InterfaceC0262g.b.f932a)) {
            interfaceC0263h = InterfaceC0263h.b.f937a;
        } else if (downloadState.equals(InterfaceC0262g.a.f931a)) {
            interfaceC0263h = InterfaceC0263h.a.f936a;
        } else if (downloadState.equals(InterfaceC0262g.c.f933a)) {
            interfaceC0263h = InterfaceC0263h.d.f939a;
        } else {
            if (!downloadState.equals(InterfaceC0262g.d.f934a) && !downloadState.equals(InterfaceC0262g.e.f935a)) {
                throw new C8537n();
            }
            interfaceC0263h = InterfaceC0263h.c.f938a;
        }
        InterfaceC0263h interfaceC0263h2 = interfaceC0263h;
        do {
            value = c4901y0.getValue();
            c0264iM520a = (C0264i) value;
            if (!C19981l.m26521c(c0264iM520a.f942b, interfaceC0263h2)) {
                c0264iM520a = C0264i.m520a(c0264iM520a, null, interfaceC0263h2, null, null, false, false, 61);
            }
        } while (!c4901y0.compareAndSet(value, c0264iM520a));
    }

    /* JADX INFO: renamed from: f */
    public final void m2259f(MediaEntity mediaEntity) {
        Long persistentId;
        String id2 = mediaEntity.getId();
        if (id2 == null || (persistentId = mediaEntity.getPersistentId()) == null) {
            return;
        }
        long jLongValue = persistentId.longValue();
        if (jLongValue == 0) {
            return;
        }
        ConcurrentHashMap<String, InterfaceC4124r0> concurrentHashMap = this.f4052n;
        if (concurrentHashMap.containsKey(id2)) {
            return;
        }
        mediaEntity.getTitle();
        concurrentHashMap.put(id2, C12947Q0.m16664B(new C4855b0(C12947Q0.m16678h(new C1314H(this, jLongValue, null)), new b(id2, null)), this.f4039a));
    }

    /* JADX INFO: renamed from: g */
    public final void m2260g(InterfaceC0798d interfaceC0798d) {
        C4901y0 c4901y0;
        Object value;
        C0264i c0264iM520a;
        Objects.toString(interfaceC0798d);
        do {
            c4901y0 = this.f4046h;
            value = c4901y0.getValue();
            c0264iM520a = (C0264i) value;
            if (C19981l.m26521c(c0264iM520a.f944d, interfaceC0798d)) {
                c0264iM520a = C0264i.m520a(c0264iM520a, null, null, null, null, false, false, 51);
            }
        } while (!c4901y0.compareAndSet(value, c0264iM520a));
    }

    /* JADX INFO: renamed from: h */
    public final void m2261h(InterfaceC0262g interfaceC0262g) {
        InterfaceC0262g interfaceC0262g2;
        while (true) {
            C4901y0 c4901y0 = this.f4046h;
            Object value = c4901y0.getValue();
            C0264i c0264iM520a = (C0264i) value;
            if (C19981l.m26521c(c0264iM520a.f941a, interfaceC0262g)) {
                interfaceC0262g2 = interfaceC0262g;
            } else {
                interfaceC0262g2 = interfaceC0262g;
                c0264iM520a = C0264i.m520a(c0264iM520a, interfaceC0262g2, null, null, null, false, false, 62);
            }
            if (c4901y0.compareAndSet(value, c0264iM520a)) {
                return;
            } else {
                interfaceC0262g = interfaceC0262g2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2262i(boolean z10) {
        boolean z11;
        while (true) {
            C4901y0 c4901y0 = this.f4046h;
            Object value = c4901y0.getValue();
            C0264i c0264iM520a = (C0264i) value;
            if (c0264iM520a.f945e == z10) {
                z11 = z10;
            } else {
                z11 = z10;
                c0264iM520a = C0264i.m520a(c0264iM520a, null, null, null, null, z11, false, 47);
            }
            if (c4901y0.compareAndSet(value, c0264iM520a)) {
                return;
            } else {
                z10 = z11;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2263j() {
        ConcurrentHashMap<String, InterfaceC4124r0> concurrentHashMap = this.f4052n;
        concurrentHashMap.size();
        Set<String> setKeySet = concurrentHashMap.keySet();
        C19981l.m26524f(setKeySet, "<get-keys>(...)");
        Set setM14433R0 = C10083v.m14433R0(setKeySet);
        Collection<InterfaceC4124r0> collectionValues = concurrentHashMap.values();
        C19981l.m26524f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC4124r0) it.next()).mo6132a(null);
        }
        concurrentHashMap.clear();
        C1338u c1338u = new C1338u(0);
        this.f4043e.m2253a(setM14433R0, c1338u);
    }

    /* JADX INFO: renamed from: k */
    public final void m2264k() {
        this.f4043e.m2253a(null, new C1340w(this, 0));
    }
}
