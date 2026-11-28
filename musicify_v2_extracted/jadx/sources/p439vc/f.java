package p439vc;

import Gj.A;
import Nj.G;
import X2.r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1", f = "RecommendationsWidget.kt", l = {58, 68, 71}, m = "invokeSuspend")
public final class f extends i implements p<G, Continuation<? super MediaEntity>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f77615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f77617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f77618d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1$3$1", f = "RecommendationsWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f77619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f77620b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Recommendation recommendation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f77620b = recommendation;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f77620b, continuation);
            aVar.f77619a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String canonicalKind;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f77619a;
            q qVar = q.f77654c;
            qVar.getClass();
            O2.e.a<String> aVar3 = q.f77655d;
            Recommendation recommendation = this.f77620b;
            aVar2.h(aVar3, a2.d(recommendation));
            Attributes attributes = recommendation.getAttributes();
            if (attributes != null && (canonicalKind = attributes.getCanonicalKind()) != null) {
                qVar.getClass();
                aVar2.h(q.f77656e, canonicalKind);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, r rVar, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f77617c = context;
        this.f77618d = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f77617c, this.f77618d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaEntity> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Recommendation recommendation;
        a aVar;
        Object obj2;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f77616b;
        r rVar = this.f77618d;
        Context context = this.f77617c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f77616b = 1;
            obj = p287ni.a.g(context, rVar, this);
            if (obj != aVar2) {
            }
            return aVar2;
        }
        if (i10 == 1) {
            p020ai.r.b(obj);
        } else {
            if (i10 == 2) {
                p020ai.r.b(obj);
                recommendation = (Recommendation) obj;
                if (recommendation != null) {
                    g gVar = g.f77621c;
                    aVar = new a(recommendation, null);
                    this.f77615a = obj;
                    this.f77616b = 3;
                    if (p287ni.a.l(context, rVar, aVar, this) != aVar2) {
                        obj2 = obj;
                    }
                    return aVar2;
                }
                return (MediaEntity) obj;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f77615a;
            p020ai.r.b(obj);
        }
        obj = obj2;
        return (MediaEntity) obj;
        O2.e eVar = (O2.e) obj;
        q qVar = q.f77654c;
        qVar.getClass();
        String str = (String) eVar.c(q.f77655d);
        String str2 = (String) eVar.c(q.f77656e);
        if (str != null) {
            if (A.Q(str)) {
                str = null;
            }
            if (str != null) {
                g gVar2 = g.f77621c;
                MediaEntity mediaEntityA = a2.a(str);
                if (mediaEntityA != null) {
                    return mediaEntityA;
                }
            }
        }
        this.f77616b = 2;
        obj = qVar.k(str2, this);
        if (obj != aVar2) {
            recommendation = (Recommendation) obj;
            if (recommendation != null) {
                g gVar3 = g.f77621c;
                aVar = new a(recommendation, null);
                this.f77615a = obj;
                this.f77616b = 3;
                if (p287ni.a.l(context, rVar, aVar, this) != aVar2) {
                    obj2 = obj;
                    obj = obj2;
                }
            }
            return (MediaEntity) obj;
        }
        return aVar2;
    }
}
