package p853rc;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.CancellationException;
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

/* JADX INFO: renamed from: rc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1", m24904f = "PinsWidget.kt", m24905l = {53, 59, 62}, m24906m = "invokeSuspend")
public final class C22945c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f76627a;

    /* JADX INFO: renamed from: b */
    public int f76628b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f76629c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7615r f76630d;

    /* JADX INFO: renamed from: rc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1$3$1", m24904f = "PinsWidget.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f76631a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<MediaEntity> f76632b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76632b = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f76632b, continuation);
            aVar.f76631a = obj;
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
            C4306a c4306a = (C4306a) this.f76631a;
            C22953k.f76661c.getClass();
            c4306a.m6537h(C22953k.f76663e, C25000a2.m31162e(this.f76632b));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22945c(Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C22945c> continuation) {
        super(2, continuation);
        this.f76629c = context;
        this.f76630d = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C22945c(this.f76629c, this.f76630d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((C22945c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:8:0x0016, B:40:0x0091, B:12:0x0023, B:32:0x0065, B:34:0x0071, B:39:0x0086, B:29:0x005c), top: B:48:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:8:0x0016, B:40:0x0091, B:12:0x0023, B:32:0x0065, B:34:0x0071, B:39:0x0086, B:29:0x005c), top: B:48:0x000c }] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        List list;
        a aVar;
        Object obj2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f76628b;
        InterfaceC7615r interfaceC7615r = this.f76630d;
        Context context = this.f76629c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f76628b = 1;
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
                    list = (List) obj;
                    if (!list.isEmpty()) {
                        C22946d c22946d = C22946d.f76633c;
                        aVar = new a(list, null);
                        this.f76627a = obj;
                        this.f76628b = 3;
                        if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                            obj2 = obj;
                        }
                        return enumC18475a;
                    }
                    C4060K.m6151c(Log.e(C22946d.f76634d, "initialData query failed, no data"));
                    return (List) obj;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f76627a;
                C8541r.m11034b(obj);
            }
            obj = obj2;
            return (List) obj;
            C22953k c22953k = C22953k.f76661c;
            c22953k.getClass();
            String str = (String) ((AbstractC4310e) obj).mo6534c(C22953k.f76663e);
            if (str != null) {
                if (C1708A.m2860Q(str)) {
                    str = null;
                }
                if (str != null) {
                    C22946d c22946d2 = C22946d.f76633c;
                    List<MediaEntity> listM31160c = C25000a2.m31160c(str);
                    if (listM31160c != null) {
                        return listM31160c;
                    }
                }
            }
            this.f76628b = 2;
            obj = c22953k.m29269l(this);
            if (obj != enumC18475a) {
                list = (List) obj;
                if (!list.isEmpty()) {
                    C22946d c22946d3 = C22946d.f76633c;
                    aVar = new a(list, null);
                    this.f76627a = obj;
                    this.f76628b = 3;
                    if (C20883a.m27455l(context, interfaceC7615r, aVar, this) != enumC18475a) {
                        obj2 = obj;
                        obj = obj2;
                    }
                } else {
                    C4060K.m6151c(Log.e(C22946d.f76634d, "initialData query failed, no data"));
                }
                return (List) obj;
            }
            return enumC18475a;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            C22946d c22946d4 = C22946d.f76633c;
            return C10085x.f36819a;
        }
    }
}
