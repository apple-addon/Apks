package p281nc;

import Gj.A;
import Nj.G;
import X2.r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.charts.ChartsWidget$provideGlance$initialData$1", f = "ChartsWidget.kt", l = {58, 68, 71}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super MediaEntity>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f65811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f65813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f65814d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.charts.ChartsWidget$provideGlance$initialData$1$3$1", f = "ChartsWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f65815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f65816b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65816b = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f65816b, continuation);
            aVar.f65815a = obj;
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
            O2.a aVar2 = (O2.a) this.f65815a;
            m mVar = m.f65847c;
            mVar.getClass();
            O2.e.a<String> aVar3 = m.f65848d;
            MediaEntity mediaEntity = this.f65816b;
            aVar2.h(aVar3, a2.d(mediaEntity));
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                mVar.getClass();
                aVar2.h(m.f65849e, id2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, r rVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f65813c = context;
        this.f65814d = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f65813c, this.f65814d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaEntity> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        MediaEntity mediaEntity;
        a aVar;
        Object obj2;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f65812b;
        r rVar = this.f65814d;
        Context context = this.f65813c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f65812b = 1;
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
                mediaEntity = (MediaEntity) obj;
                if (mediaEntity != null) {
                    d dVar = d.f65817c;
                    aVar = new a(mediaEntity, null);
                    this.f65811a = obj;
                    this.f65812b = 3;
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
            obj2 = this.f65811a;
            p020ai.r.b(obj);
        }
        obj = obj2;
        return (MediaEntity) obj;
        O2.e eVar = (O2.e) obj;
        m mVar = m.f65847c;
        mVar.getClass();
        String str = (String) eVar.c(m.f65848d);
        String str2 = (String) eVar.c(m.f65849e);
        if (str != null) {
            if (A.Q(str)) {
                str = null;
            }
            if (str != null) {
                d dVar2 = d.f65817c;
                MediaEntity mediaEntityA = a2.a(str);
                if (mediaEntityA != null) {
                    return mediaEntityA;
                }
            }
        }
        this.f65812b = 2;
        obj = mVar.m(str2, this);
        if (obj != aVar2) {
            mediaEntity = (MediaEntity) obj;
            if (mediaEntity != null) {
                d dVar3 = d.f65817c;
                aVar = new a(mediaEntity, null);
                this.f65811a = obj;
                this.f65812b = 3;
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
