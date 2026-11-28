package tc;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ni.C20883a;
import p149Gj.C1708A;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p480X2.InterfaceC7615r;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: renamed from: tc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.radio.RadioWidget$provideGlance$initialData$1", m24904f = "RadioWidget.kt", m24905l = {52, 57, 60}, m24906m = "invokeSuspend")
public final class C23317c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f77967a;

    /* JADX INFO: renamed from: b */
    public int f77968b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f77969c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7615r f77970d;

    /* JADX INFO: renamed from: tc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.radio.RadioWidget$provideGlance$initialData$1$3$1", m24904f = "RadioWidget.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f77971a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<MediaEntity> f77972b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f77972b = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f77972b, continuation);
            aVar.f77971a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f77971a;
            C23321g.f77983c.getClass();
            c4306a.m6537h(C23321g.f77985e, C25000a2.m31162e(this.f77972b));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23317c(Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C23317c> continuation) {
        super(2, continuation);
        this.f77969c = context;
        this.f77970d = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23317c(this.f77969c, this.f77970d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((C23317c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        List list;
        Object obj2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f77968b;
        InterfaceC7615r interfaceC7615r = this.f77970d;
        Context context = this.f77969c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f77968b = 1;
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
                List list2 = (List) obj;
                list = list2;
                if (list == null && !list.isEmpty()) {
                    C23318d c23318d = C23318d.f77973c;
                    a aVar = new a(list2, null);
                    this.f77967a = obj;
                    this.f77968b = 3;
                    if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                        obj2 = obj;
                    }
                    return enumC18475a;
                }
                C4060K.m6151c(Log.e(C23318d.f77974d, "initialData query failed, no data"));
                return (List) obj;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f77967a;
            C8541r.m11034b(obj);
        }
        obj = obj2;
        return (List) obj;
        C23321g c23321g = C23321g.f77983c;
        c23321g.getClass();
        String str = (String) ((AbstractC4310e) obj).mo6534c(C23321g.f77985e);
        if (str != null) {
            if (C1708A.m2860Q(str)) {
                str = null;
            }
            if (str != null) {
                C23318d c23318d2 = C23318d.f77973c;
                List<MediaEntity> listM31160c = C25000a2.m31160c(str);
                if (listM31160c != null) {
                    return listM31160c;
                }
            }
        }
        this.f77968b = 2;
        obj = c23321g.m29628j(this);
        if (obj != enumC18475a) {
            List list3 = (List) obj;
            list = list3;
            if (list == null) {
            }
            C4060K.m6151c(Log.e(C23318d.f77974d, "initialData query failed, no data"));
            return (List) obj;
        }
        return enumC18475a;
    }
}
