package p475xa;

import H.C1151a;
import I.C1275y0;
import J3.B;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.e0;
import com.apple.android.music.common.T0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends e0<MediaEntity> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83691j = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, String> f83693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<T0<Unit>> f83694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p413u3.a f83695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f83696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set<Integer> f83697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f83698i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
    }

    /* JADX INFO: renamed from: xa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0887b extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1", f = "PathRoomPositionalDataSource.kt", l = {81}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f83700b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f83702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ e0.d f83703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ e0.c<MediaEntity> f83704f;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1$1", f = "PathRoomPositionalDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements l<Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f83705a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e0.c<MediaEntity> f83706b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f83707c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e0.d f83708d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String f83709e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, e0.c<MediaEntity> cVar, int i10, e0.d dVar, String str, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f83705a = bVar;
                this.f83706b = cVar;
                this.f83707c = i10;
                this.f83708d = dVar;
                this.f83709e = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f83705a, this.f83706b, this.f83707c, this.f83708d, this.f83709e, continuation);
            }

            @Override // p308oi.l
            public final Object invoke(Continuation<? super Integer> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                int i10 = this.f83707c;
                Integer num = new Integer(i10);
                int i11 = this.f83708d.f32720b;
                Integer num2 = new Integer(i11);
                String str = this.f83709e;
                b bVar = this.f83705a;
                bVar.j(this.f83706b, bVar.k(false, num, num2, str));
                StringBuilder sb2 = new StringBuilder("loadRange(): success for ");
                B.e(sb2, bVar.f83692c, "   offset: ", i10, "   limit: ");
                sb2.append(i11);
                return new Integer(Log.i("b", sb2.toString()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, e0.d dVar, e0.c<MediaEntity> cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f83702d = str;
            this.f83703e = dVar;
            this.f83704f = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = b.this.new c(this.f83702d, this.f83703e, this.f83704f, continuation);
            cVar.f83700b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            String queryParameter;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f83699a;
            e0.d dVar = this.f83703e;
            b bVar = b.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f83700b;
                try {
                    String str = this.f83702d;
                    try {
                        if (str == null) {
                            bVar.getClass();
                            throw new a("No `next` Uri available. End of paged data reached.");
                        }
                        try {
                            queryParameter = Uri.parse(str).getQueryParameter(bVar.f83696g ? "offset[contents]" : "offset");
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
                        int i12 = dVar.f32719a;
                        int i13 = i11 < i12 ? i12 : i11;
                        b bVar2 = b.this;
                        a aVar2 = new a(bVar2, this.f83704f, i13, dVar, this.f83702d, null);
                        this.f83700b = g11;
                        this.f83699a = 1;
                        if (b.i(bVar2, 10, 1000L, 16000L, 2.0f, aVar2, this) == aVar) {
                            return aVar;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        g10 = g11;
                        StringBuilder sbH = C1151a.h("loadRange(): Error on last retry attempt for ", bVar.f83692c, "   offset: ");
                        sbH.append(dVar.f32719a);
                        sbH.append("   limit: ");
                        sbH.append(dVar.f32720b);
                        H.c(g10, sbH.toString(), new C0887b(e));
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                g10 = g11;
                StringBuilder sbH2 = C1151a.h("loadRange(): Error on last retry attempt for ", bVar.f83692c, "   offset: ");
                sbH2.append(dVar.f32719a);
                sbH2.append("   limit: ");
                sbH2.append(dVar.f32720b);
                H.c(g10, sbH2.toString(), new C0887b(e));
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f83700b;
                try {
                    r.b(obj);
                } catch (Exception e12) {
                    e = e12;
                    StringBuilder sbH3 = C1151a.h("loadRange(): Error on last retry attempt for ", bVar.f83692c, "   offset: ");
                    sbH3.append(dVar.f32719a);
                    sbH3.append("   limit: ");
                    sbH3.append(dVar.f32720b);
                    H.c(g10, sbH3.toString(), new C0887b(e));
                }
            }
            return Unit.f62964a;
        }
    }

    public b(String str, Map mPathQueryParams, MutableLiveData mPaginationStatusResult, p413u3.a mRetryScope, boolean z10) {
        kotlin.jvm.internal.l.g(mPathQueryParams, "mPathQueryParams");
        kotlin.jvm.internal.l.g(mPaginationStatusResult, "mPaginationStatusResult");
        kotlin.jvm.internal.l.g(mRetryScope, "mRetryScope");
        this.f83692c = str;
        this.f83693d = mPathQueryParams;
        this.f83694e = mPaginationStatusResult;
        this.f83695f = mRetryScope;
        this.f83696g = z10;
        this.f83697h = Collections.synchronizedSet(new LinkedHashSet());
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(p475xa.b r17, int r18, long r19, long r21, float r23, xa.b.c.a r24, p150gi.c r25) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p475xa.b.i(xa.b, int, long, long, float, xa.b$c$a, gi.c):java.lang.Object");
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<MediaEntity> aVar) {
        aVar.b(0, k(true, null, Integer.valueOf(bVar.f32717c), null));
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<MediaEntity> cVar) {
        String str = this.f83698i;
        p413u3.a aVar = this.f83695f;
        Xj.c cVar2 = Y.f13596a;
        C1699g.c(aVar, Xj.b.f26480b, null, new c(str, dVar, cVar, null), 2).G(new C1275y0(this, 4, cVar));
    }

    public final <T> void j(e0.c<T> cVar, List<? extends T> list) {
        Set<Integer> mInvokedRangeCallbacks = this.f83697h;
        kotlin.jvm.internal.l.f(mInvokedRangeCallbacks, "mInvokedRangeCallbacks");
        synchronized (mInvokedRangeCallbacks) {
            try {
                if (this.f83697h.contains(Integer.valueOf(cVar.hashCode()))) {
                    cVar.hashCode();
                } else {
                    cVar.hashCode();
                    this.f83697h.add(Integer.valueOf(cVar.hashCode()));
                    cVar.a(list);
                    Unit unit = Unit.f62964a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
    public final ArrayList k(boolean z10, Integer num, Integer num2, String str) throws Exception {
        boolean z11 = !z10 && this.f83696g;
        if (!z11) {
            str = this.f83692c;
        }
        String str2 = str;
        if (str2 == null) {
            throw new IllegalArgumentException((z11 ? "cursorSnapshot MUST be non-null before attempting a paginated load. The previous load did not populate a next-page cursor." : "path MUST be set to a non-null value first before attempting to load the result!").toString());
        }
        p475xa.c cVar = new p475xa.c(str2, z10, this);
        F f10 = new F();
        f10.f62969a = new ArrayList();
        Xj.c cVar2 = Y.f13596a;
        C1699g.d(Xj.b.f26480b.plus(cVar), new d(str2, z11, this, num, num2, z10, f10, null));
        Iterable iterable = (Iterable) f10.f62969a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((MediaEntity) obj).getAttributes() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
