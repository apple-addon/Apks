package p041bh;

import K2.InterfaceC1581i;
import Nj.C1699g;
import Nj.G;
import O2.e;
import O2.j;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p108ei.f;
import p150gi.c;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f36191c = O2.h.a("firebase_sessions_enabled");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Double> f36192d = new e.a<>("firebase_sessions_sampling_rate");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Integer> f36193e = O2.h.b("firebase_sessions_restart_timeout");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<Integer> f36194f = O2.h.b("firebase_sessions_cache_duration");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<Long> f36195g = O2.h.c("firebase_sessions_cache_updated_time");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1581i<e> f36196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f36197b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", l = {46}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f36198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36199b;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            h hVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f36199b;
            if (i10 == 0) {
                r.b(obj);
                h hVar2 = h.this;
                InterfaceC1832g<e> data = hVar2.f36196a.getData();
                this.f36198a = hVar2;
                this.f36199b = 1;
                Object objV = Q0.v(data, this);
                if (objV == aVar) {
                    return aVar;
                }
                obj = objV;
                hVar = hVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = this.f36198a;
                r.b(obj);
            }
            h.a(hVar, ((e) obj).e());
            return Unit.f62964a;
        }
    }

    public h(InterfaceC1581i<e> interfaceC1581i) throws Throwable {
        this.f36196a = interfaceC1581i;
        C1699g.d(f.f57341a, new a(null));
    }

    public static final void a(h hVar, e eVar) {
        hVar.getClass();
        hVar.f36197b = new e((Boolean) eVar.c(f36191c), (Double) eVar.c(f36192d), (Integer) eVar.c(f36193e), (Integer) eVar.c(f36194f), (Long) eVar.c(f36195g));
    }

    public final boolean b() {
        Integer num;
        e eVar = this.f36197b;
        if (eVar == null) {
            l.m("sessionConfigs");
            throw null;
        }
        if (eVar != null) {
            Long l = eVar.f36180e;
            return l == null || (num = eVar.f36179d) == null || (System.currentTimeMillis() - l.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) >= ((long) num.intValue());
        }
        l.m("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(e.a aVar, Object obj, c cVar) {
        i iVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f36203c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f36203c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj2 = iVar.f36201a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f36203c;
        try {
            if (i11 == 0) {
                r.b(obj2);
                InterfaceC1581i<e> interfaceC1581i = this.f36196a;
                j jVar = new j(obj, aVar, this, null);
                iVar.f36203c = 1;
                if (j.f(interfaceC1581i, jVar, iVar) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj2);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return Unit.f62964a;
    }
}
