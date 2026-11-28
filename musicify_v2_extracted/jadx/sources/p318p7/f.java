package p318p7;

import Nj.C1699g;
import Nj.G;
import Nj.J0;
import androidx.paging.e0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends e0<MediaEntity> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f68153f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<MediaEntity> f68154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p413u3.a f68155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J0 f68156e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistSearchPositionalPagingDataSource$loadInitial$1", f = "PlaylistSearchPositionalPagingDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e0.a<MediaEntity> f68158b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e0.a<MediaEntity> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68158b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new a(this.f68158b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            f fVar = f.this;
            fVar.f68154c.size();
            ArrayList arrayListO0 = v.O0(fVar.f68154c);
            this.f68158b.a(arrayListO0.size(), arrayListO0);
            return Unit.f62964a;
        }
    }

    public f(List entities, p413u3.a scope) {
        l.g(entities, "entities");
        l.g(scope, "scope");
        this.f68154c = entities;
        this.f68155d = scope;
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<MediaEntity> aVar) {
        J0 j10;
        J0 j11 = this.f68156e;
        if (j11 != null && j11.isActive() && (j10 = this.f68156e) != null) {
            j10.a(null);
        }
        this.f68156e = C1699g.c(this.f68155d, null, null, new a(aVar, null), 3);
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<MediaEntity> cVar) {
    }
}
