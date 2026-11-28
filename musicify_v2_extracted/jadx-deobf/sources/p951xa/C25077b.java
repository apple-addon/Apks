package p951xa;

import ai.C8541r;
import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9315e0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p170I.C2165y0;
import p195J3.C2446B;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p890u3.C23408a;

/* JADX INFO: renamed from: xa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25077b extends AbstractC9315e0<MediaEntity> {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f85545j = 0;

    /* JADX INFO: renamed from: c */
    public final String f85546c;

    /* JADX INFO: renamed from: d */
    public Map<String, String> f85547d;

    /* JADX INFO: renamed from: e */
    public final MutableLiveData<C11590T0<Unit>> f85548e;

    /* JADX INFO: renamed from: f */
    public final C23408a f85549f;

    /* JADX INFO: renamed from: g */
    public final boolean f85550g;

    /* JADX INFO: renamed from: h */
    public final Set<Integer> f85551h;

    /* JADX INFO: renamed from: i */
    public volatile String f85552i;

    /* JADX INFO: renamed from: xa.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
    }

    /* JADX INFO: renamed from: xa.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Exception {
    }

    /* JADX INFO: renamed from: xa.b$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1", m24904f = "PathRoomPositionalDataSource.kt", m24905l = {81}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f85553a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f85554b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f85556d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC9315e0.d f85557e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f85558f;

        /* JADX INFO: renamed from: xa.b$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1$1", m24904f = "PathRoomPositionalDataSource.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C25077b f85559a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC9315e0.c<MediaEntity> f85560b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f85561c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC9315e0.d f85562d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f85563e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C25077b c25077b, AbstractC9315e0.c<MediaEntity> cVar, int i10, AbstractC9315e0.d dVar, String str, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f85559a = c25077b;
                this.f85560b = cVar;
                this.f85561c = i10;
                this.f85562d = dVar;
                this.f85563e = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f85559a, this.f85560b, this.f85561c, this.f85562d, this.f85563e, continuation);
            }

            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Continuation<? super Integer> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                int i10 = this.f85561c;
                Integer num = new Integer(i10);
                int i11 = this.f85562d.f33217b;
                Integer num2 = new Integer(i11);
                String str = this.f85563e;
                C25077b c25077b = this.f85559a;
                c25077b.m31176j(this.f85560b, c25077b.m31177k(false, num, num2, str));
                StringBuilder sb2 = new StringBuilder("loadRange(): success for ");
                C2446B.m3850e(sb2, c25077b.f85546c, "   offset: ", i10, "   limit: ");
                sb2.append(i11);
                return new Integer(Log.i("b", sb2.toString()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AbstractC9315e0.d dVar, AbstractC9315e0.c<MediaEntity> cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f85556d = str;
            this.f85557e = dVar;
            this.f85558f = cVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C25077b.this.new c(this.f85556d, this.f85557e, this.f85558f, continuation);
            cVar.f85554b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            String queryParameter;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f85553a;
            AbstractC9315e0.d dVar = this.f85557e;
            C25077b c25077b = C25077b.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f85554b;
                try {
                    String str = this.f85556d;
                    try {
                        if (str == null) {
                            c25077b.getClass();
                            throw new a("No `next` Uri available. End of paged data reached.");
                        }
                        try {
                            queryParameter = Uri.parse(str).getQueryParameter(c25077b.f85550g ? "offset[contents]" : "offset");
                        } catch (Exception unused) {
                            queryParameter = null;
                        }
                        int i11 = -1;
                        if (queryParameter != null) {
                            try {
                                i11 = Integer.parseInt(queryParameter);
                            } catch (NumberFormatException unused2) {
                            }
                        }
                        int i12 = dVar.f33216a;
                        int i13 = i11 < i12 ? i12 : i11;
                        C25077b c25077b2 = C25077b.this;
                        a aVar = new a(c25077b2, this.f85558f, i13, dVar, this.f85556d, null);
                        this.f85554b = interfaceC4052G2;
                        this.f85553a = 1;
                        if (C25077b.m31175i(c25077b2, 10, 1000L, 16000L, 2.0f, aVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        interfaceC4052G = interfaceC4052G2;
                        StringBuilder sbM3022h = C1787a.m3022h("loadRange(): Error on last retry attempt for ", c25077b.f85546c, "   offset: ");
                        sbM3022h.append(dVar.f33216a);
                        sbM3022h.append("   limit: ");
                        sbM3022h.append(dVar.f33217b);
                        C4054H.m6144c(interfaceC4052G, sbM3022h.toString(), new b(e));
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                interfaceC4052G = interfaceC4052G2;
                StringBuilder sbM3022h2 = C1787a.m3022h("loadRange(): Error on last retry attempt for ", c25077b.f85546c, "   offset: ");
                sbM3022h2.append(dVar.f33216a);
                sbM3022h2.append("   limit: ");
                sbM3022h2.append(dVar.f33217b);
                C4054H.m6144c(interfaceC4052G, sbM3022h2.toString(), new b(e));
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f85554b;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception e12) {
                    e = e12;
                    StringBuilder sbM3022h3 = C1787a.m3022h("loadRange(): Error on last retry attempt for ", c25077b.f85546c, "   offset: ");
                    sbM3022h3.append(dVar.f33216a);
                    sbM3022h3.append("   limit: ");
                    sbM3022h3.append(dVar.f33217b);
                    C4054H.m6144c(interfaceC4052G, sbM3022h3.toString(), new b(e));
                }
            }
            return Unit.f64582a;
        }
    }

    public C25077b(String str, Map mPathQueryParams, MutableLiveData mPaginationStatusResult, C23408a mRetryScope, boolean z10) {
        C19981l.m26525g(mPathQueryParams, "mPathQueryParams");
        C19981l.m26525g(mPaginationStatusResult, "mPaginationStatusResult");
        C19981l.m26525g(mRetryScope, "mRetryScope");
        this.f85546c = str;
        this.f85547d = mPathQueryParams;
        this.f85548e = mPaginationStatusResult;
        this.f85549f = mRetryScope;
        this.f85550g = z10;
        this.f85551h = Collections.synchronizedSet(new LinkedHashSet());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:42|26|(1:47)) */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        r15 = r12;
        r12 = r3;
        r3 = r15;
        r15 = r7;
        r8 = r1;
        r1 = r10;
        r7 = r11;
        r11 = r9;
        r9 = r15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c2 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m31175i(C25077b c25077b, int i10, long j10, long j11, float f10, c.a aVar, AbstractC18775c abstractC18775c) {
        C25080e c25080e;
        C19963E c19963e;
        C25080e c25080e2;
        int i11;
        int i12;
        long j12;
        float f11;
        InterfaceC21233l interfaceC21233l;
        InterfaceC21233l interfaceC21233l2;
        C19963E c19963e2;
        long j13;
        float f12;
        int i13;
        int i14;
        Exception e10;
        Object objInvoke;
        long jM29135c;
        c25077b.getClass();
        if (abstractC18775c instanceof C25080e) {
            c25080e = (C25080e) abstractC18775c;
            int i15 = c25080e.f85582j;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c25080e.f85582j = i15 - Integer.MIN_VALUE;
            } else {
                c25080e = new C25080e(c25077b, abstractC18775c);
            }
        } else {
            c25080e = new C25080e(c25077b, abstractC18775c);
        }
        Object obj = c25080e.f85580g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i16 = c25080e.f85582j;
        if (i16 != 0) {
            if (i16 == 1) {
                i14 = c25080e.f85579f;
                i13 = c25080e.f85578e;
                f12 = c25080e.f85575b;
                j13 = c25080e.f85574a;
                c19963e2 = c25080e.f85577d;
                interfaceC21233l2 = c25080e.f85576c;
                try {
                    C8541r.m11034b(obj);
                    return obj;
                } catch (Exception e11) {
                    e10 = e11;
                }
            } else {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                i14 = c25080e.f85579f;
                i13 = c25080e.f85578e;
                f12 = c25080e.f85575b;
                j13 = c25080e.f85574a;
                c19963e2 = c25080e.f85577d;
                interfaceC21233l2 = c25080e.f85576c;
                C8541r.m11034b(obj);
                long j14 = j13;
                c25080e2 = c25080e;
                f11 = f12;
                c19963e = c19963e2;
                i11 = i13;
                j12 = j14;
                jM29135c = C22829a.m29135c(c19963e.f64586a * f11);
                if (jM29135c > j12) {
                    jM29135c = j12;
                }
                c19963e.f64586a = jM29135c;
                int i17 = i14 + 1;
                interfaceC21233l = interfaceC21233l2;
                i12 = i17;
            }
            C19965G.f64588a.mo26494b(e10.getClass()).mo26515i();
            long j15 = c19963e2.f64586a;
            c25080e.f85576c = interfaceC21233l2;
            c25080e.f85577d = c19963e2;
            c25080e.f85574a = j13;
            c25080e.f85575b = f12;
            c25080e.f85578e = i13;
            c25080e.f85579f = i14;
            c25080e.f85582j = 2;
            if (C4075S.m6178b(j15, c25080e) == enumC18475a) {
                return enumC18475a;
            }
            long j16 = j13;
            c25080e2 = c25080e;
            f11 = f12;
            c19963e = c19963e2;
            i11 = i13;
            j12 = j16;
            jM29135c = C22829a.m29135c(c19963e.f64586a * f11);
            if (jM29135c > j12) {
                jM29135c = j12;
            }
            c19963e.f64586a = jM29135c;
            int i18 = i14 + 1;
            interfaceC21233l = interfaceC21233l2;
            i12 = i18;
        } else {
            C8541r.m11034b(obj);
            C19963E c19963e3 = new C19963E();
            c19963e3.f64586a = j10;
            c19963e = c19963e3;
            c25080e2 = c25080e;
            i11 = i10 - 1;
            i12 = 0;
            j12 = j11;
            f11 = f10;
            interfaceC21233l = aVar;
        }
        if (i12 < i11) {
            c25080e2.f85576c = interfaceC21233l;
            c25080e2.f85577d = c19963e;
            c25080e2.f85574a = j12;
            c25080e2.f85575b = f11;
            c25080e2.f85578e = i11;
            c25080e2.f85579f = i12;
            c25080e2.f85582j = 1;
            objInvoke = interfaceC21233l.invoke(c25080e2);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            c25080e2.f85576c = null;
            c25080e2.f85577d = null;
            c25080e2.f85582j = 3;
            objInvoke = interfaceC21233l.invoke(c25080e2);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        }
        return objInvoke;
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<MediaEntity> aVar) {
        aVar.mo13196b(0, m31177k(true, null, Integer.valueOf(bVar.f33214c), null));
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<MediaEntity> cVar) {
        String str = this.f85552i;
        C23408a c23408a = this.f85549f;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408a, ExecutorC7857b.f26834b, null, new c(str, dVar, cVar, null), 2).mo6129G(new C2165y0(this, 4, cVar));
    }

    /* JADX INFO: renamed from: j */
    public final <T> void m31176j(AbstractC9315e0.c<T> cVar, List<? extends T> list) {
        Set<Integer> mInvokedRangeCallbacks = this.f85551h;
        C19981l.m26524f(mInvokedRangeCallbacks, "mInvokedRangeCallbacks");
        synchronized (mInvokedRangeCallbacks) {
            try {
                if (this.f85551h.contains(Integer.valueOf(cVar.hashCode()))) {
                    cVar.hashCode();
                } else {
                    cVar.hashCode();
                    this.f85551h.add(Integer.valueOf(cVar.hashCode()));
                    cVar.mo13197a(list);
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
    /* JADX INFO: renamed from: k */
    public final ArrayList m31177k(boolean z10, Integer num, Integer num2, String str) throws Exception {
        boolean z11 = !z10 && this.f85550g;
        if (!z11) {
            str = this.f85546c;
        }
        String str2 = str;
        if (str2 == null) {
            throw new IllegalArgumentException((z11 ? "cursorSnapshot MUST be non-null before attempting a paginated load. The previous load did not populate a next-page cursor." : "path MUST be set to a non-null value first before attempting to load the result!").toString());
        }
        C25078c c25078c = new C25078c(str2, z10, this);
        C19964F c19964f = new C19964F();
        c19964f.f64587a = new ArrayList();
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6222d(ExecutorC7857b.f26834b.plus(c25078c), new C25079d(str2, z11, this, num, num2, z10, c19964f, null));
        Iterable iterable = (Iterable) c19964f.f64587a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((MediaEntity) obj).getAttributes() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
