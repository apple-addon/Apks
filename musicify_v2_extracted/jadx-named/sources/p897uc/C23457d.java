package p897uc;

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

/* JADX INFO: renamed from: uc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1", m24904f = "RecentlyPlayedWidget.kt", m24905l = {50, 59, 63}, m24906m = "invokeSuspend")
public final class C23457d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f78341a;

    /* JADX INFO: renamed from: b */
    public int f78342b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f78343c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7615r f78344d;

    /* JADX INFO: renamed from: uc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1$3$1", m24904f = "RecentlyPlayedWidget.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f78345a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<MediaEntity> f78346b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78346b = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f78346b, continuation);
            aVar.f78345a = obj;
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
            C4306a c4306a = (C4306a) this.f78345a;
            C23453J.f78323c.getClass();
            c4306a.m6537h(C23453J.f78325e, C25000a2.m31162e(this.f78346b));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23457d(Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C23457d> continuation) {
        super(2, continuation);
        this.f78343c = context;
        this.f78344d = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23457d(this.f78343c, this.f78344d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((C23457d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        List list;
        Object obj2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f78342b;
        InterfaceC7615r interfaceC7615r = this.f78344d;
        Context context = this.f78343c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f78342b = 1;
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
                    C23458e c23458e = C23458e.f78347c;
                    a aVar = new a(list2, null);
                    this.f78341a = obj;
                    this.f78342b = 3;
                    if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                        obj2 = obj;
                    }
                    return enumC18475a;
                }
                C4060K.m6151c(Log.e(C23458e.f78348d, "initialData network request failed, no data"));
                return (List) obj;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f78341a;
            C8541r.m11034b(obj);
        }
        obj = obj2;
        return (List) obj;
        C23453J c23453j = C23453J.f78323c;
        c23453j.getClass();
        String str = (String) ((AbstractC4310e) obj).mo6534c(C23453J.f78325e);
        if (str != null) {
            if (C1708A.m2860Q(str)) {
                str = null;
            }
            if (str != null) {
                C23458e c23458e2 = C23458e.f78347c;
                List<MediaEntity> listM31160c = C25000a2.m31160c(str);
                if (listM31160c != null) {
                    return listM31160c;
                }
            }
        }
        this.f78342b = 2;
        obj = c23453j.m29747k(false, this);
        if (obj != enumC18475a) {
            List list3 = (List) obj;
            list = list3;
            if (list == null) {
            }
            C4060K.m6151c(Log.e(C23458e.f78348d, "initialData network request failed, no data"));
            return (List) obj;
        }
        return enumC18475a;
    }
}
