package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$writeData$2", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.reaction, 353}, m24906m = "invokeSuspend")
public final class C3093J extends AbstractC18781i implements InterfaceC21237p<InterfaceC3144r0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19962D f10033a;

    /* JADX INFO: renamed from: b */
    public int f10034b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10035c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19962D f10036d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3133m<Object> f10037e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f10038f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f10039g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3093J(C19962D c19962d, C3133m<Object> c3133m, Object obj, boolean z10, Continuation<? super C3093J> continuation) {
        super(2, continuation);
        this.f10036d = c19962d;
        this.f10037e = c3133m;
        this.f10038f = obj;
        this.f10039g = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3093J c3093j = new C3093J(this.f10036d, this.f10037e, this.f10038f, this.f10039g, continuation);
        c3093j.f10035c = obj;
        return c3093j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC3144r0<Object> interfaceC3144r0, Continuation<? super Unit> continuation) {
        return ((C3093J) create(interfaceC3144r0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r6.mo4907c(r3, r7) == r0) goto L16;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC3144r0 interfaceC3144r0;
        C19962D c19962d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10034b;
        C19962D c19962d2 = this.f10036d;
        Object obj2 = this.f10038f;
        C3133m<Object> c3133m = this.f10037e;
        if (i10 != 0) {
            if (i10 == 1) {
                c19962d = this.f10033a;
                interfaceC3144r0 = (InterfaceC3144r0) this.f10035c;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (this.f10039g) {
                c3133m.f10166h.m4901b(new C3115d(obj2 != null ? obj2.hashCode() : 0, c19962d2.f64585a, obj2));
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        InterfaceC3144r0 interfaceC3144r1 = (InterfaceC3144r0) this.f10035c;
        InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
        this.f10035c = interfaceC3144r1;
        this.f10033a = c19962d2;
        this.f10034b = 1;
        Integer numMo4909a = interfaceC3107YM4926g.mo4909a();
        if (numMo4909a != enumC18475a) {
            interfaceC3144r0 = interfaceC3144r1;
            obj = numMo4909a;
            c19962d = c19962d2;
        }
        return enumC18475a;
        c19962d.f64585a = ((Number) obj).intValue();
        this.f10035c = null;
        this.f10033a = null;
        this.f10034b = 2;
    }
}
