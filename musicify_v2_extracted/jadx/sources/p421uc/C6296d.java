package p421uc;

import Gj.A;
import Nj.G;
import Nj.K;
import X2.r;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: renamed from: uc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1", f = "RecentlyPlayedWidget.kt", l = {50, 59, 63}, m = "invokeSuspend")
public final class C6296d extends i implements p<G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f76592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f76594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f76595d;

    /* JADX INFO: renamed from: uc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1$3$1", f = "RecentlyPlayedWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f76596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<MediaEntity> f76597b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76597b = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f76597b, continuation);
            aVar.f76596a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f76596a;
            J.f76574c.getClass();
            aVar2.h(J.f76576e, a2.e(this.f76597b));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6296d(Context context, r rVar, Continuation<? super C6296d> continuation) {
        super(2, continuation);
        this.f76594c = context;
        this.f76595d = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6296d(this.f76594c, this.f76595d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((C6296d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        List list;
        Object obj2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f76593b;
        r rVar = this.f76595d;
        Context context = this.f76594c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f76593b = 1;
            obj = p287ni.a.g(context, rVar, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            p020ai.r.b(obj);
        } else {
            if (i10 == 2) {
                p020ai.r.b(obj);
                List list2 = (List) obj;
                list = list2;
                if (list == null && !list.isEmpty()) {
                    C6297e c6297e = C6297e.f76598c;
                    a aVar2 = new a(list2, null);
                    this.f76592a = obj;
                    this.f76593b = 3;
                    if (p287ni.a.l(context, rVar, aVar2, this) != aVar) {
                        obj2 = obj;
                    }
                    return aVar;
                }
                K.c(Log.e(C6297e.f76599d, "initialData network request failed, no data"));
                return (List) obj;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f76592a;
            p020ai.r.b(obj);
        }
        obj = obj2;
        return (List) obj;
        J j10 = J.f76574c;
        j10.getClass();
        String str = (String) ((O2.e) obj).c(J.f76576e);
        if (str != null) {
            if (A.Q(str)) {
                str = null;
            }
            if (str != null) {
                C6297e c6297e2 = C6297e.f76598c;
                List<MediaEntity> listC = a2.c(str);
                if (listC != null) {
                    return listC;
                }
            }
        }
        this.f76593b = 2;
        obj = j10.k(false, this);
        if (obj != aVar) {
            List list3 = (List) obj;
            list = list3;
            if (list == null) {
            }
            K.c(Log.e(C6297e.f76599d, "initialData network request failed, no data"));
            return (List) obj;
        }
        return aVar;
    }
}
