package vc;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ni.C20883a;
import p149Gj.C1708A;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p480X2.InterfaceC7615r;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: renamed from: vc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1", m24904f = "RecommendationsWidget.kt", m24905l = {58, 68, 71}, m24906m = "invokeSuspend")
public final class C23727f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaEntity>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f79374a;

    /* JADX INFO: renamed from: b */
    public int f79375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f79376c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7615r f79377d;

    /* JADX INFO: renamed from: vc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1$3$1", m24904f = "RecommendationsWidget.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f79378a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f79379b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Recommendation recommendation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f79379b = recommendation;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f79379b, continuation);
            aVar.f79378a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String canonicalKind;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f79378a;
            C23738q c23738q = C23738q.f79413c;
            c23738q.getClass();
            AbstractC4310e.a<String> aVar = C23738q.f79414d;
            Recommendation recommendation = this.f79379b;
            c4306a.m6537h(aVar, C25000a2.m31161d(recommendation));
            Attributes attributes = recommendation.getAttributes();
            if (attributes != null && (canonicalKind = attributes.getCanonicalKind()) != null) {
                c23738q.getClass();
                c4306a.m6537h(C23738q.f79415e, canonicalKind);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23727f(Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C23727f> continuation) {
        super(2, continuation);
        this.f79376c = context;
        this.f79377d = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23727f(this.f79376c, this.f79377d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaEntity> continuation) {
        return ((C23727f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Recommendation recommendation;
        a aVar;
        Object obj2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f79375b;
        InterfaceC7615r interfaceC7615r = this.f79377d;
        Context context = this.f79376c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f79375b = 1;
            obj = C20883a.m27450g(context, interfaceC7615r, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 == 2) {
                C8541r.m11034b(obj);
                recommendation = (Recommendation) obj;
                if (recommendation != null) {
                    C23728g c23728g = C23728g.f79380c;
                    aVar = new a(recommendation, null);
                    this.f79374a = obj;
                    this.f79375b = 3;
                    if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                        obj2 = obj;
                    }
                    return enumC18475a;
                }
                return (MediaEntity) obj;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f79374a;
            C8541r.m11034b(obj);
        }
        obj = obj2;
        return (MediaEntity) obj;
        AbstractC4310e abstractC4310e = (AbstractC4310e) obj;
        C23738q c23738q = C23738q.f79413c;
        c23738q.getClass();
        String str = (String) abstractC4310e.mo6534c(C23738q.f79414d);
        String str2 = (String) abstractC4310e.mo6534c(C23738q.f79415e);
        if (str != null) {
            if (C1708A.m2860Q(str)) {
                str = null;
            }
            if (str != null) {
                C23728g c23728g2 = C23728g.f79380c;
                MediaEntity mediaEntityM31158a = C25000a2.m31158a(str);
                if (mediaEntityM31158a != null) {
                    return mediaEntityM31158a;
                }
            }
        }
        this.f79375b = 2;
        obj = c23738q.m30085k(str2, this);
        if (obj != enumC18475a) {
            recommendation = (Recommendation) obj;
            if (recommendation != null) {
                C23728g c23728g3 = C23728g.f79380c;
                aVar = new a(recommendation, null);
                this.f79374a = obj;
                this.f79375b = 3;
                if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                    obj2 = obj;
                    obj = obj2;
                }
            }
            return (MediaEntity) obj;
        }
        return enumC18475a;
    }
}
