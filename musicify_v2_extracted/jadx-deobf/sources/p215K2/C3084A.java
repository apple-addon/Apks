package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19964F;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", m24904f = "DataStoreImpl.kt", m24905l = {387, 388, C13449BR.showMoreOptionsButton}, m24906m = "invokeSuspend")
public final class C3084A extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Serializable f10004a;

    /* JADX INFO: renamed from: b */
    public int f10005b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<Object> f10006c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10007d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19962D f10008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3084A(C19964F<Object> c19964f, C3133m<Object> c3133m, C19962D c19962d, Continuation<? super C3084A> continuation) {
        super(1, continuation);
        this.f10006c = c19964f;
        this.f10007d = c3133m;
        this.f10008e = c19962d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C3084A(this.f10006c, this.f10007d, this.f10008e, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C3084A) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C19964F<Object> c19964f;
        T t9;
        C19962D c19962d;
        Object obj3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10005b;
        C19962D c19962d2 = this.f10008e;
        C19964F<Object> c19964f2 = this.f10006c;
        C3133m<Object> c3133m = this.f10007d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f10004a = c19964f2;
                this.f10005b = 1;
                Object objM4928i = c3133m.m4928i(this);
                if (objM4928i != enumC18475a) {
                    c19964f = c19964f2;
                    t9 = objM4928i;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                c19964f = (C19964F) this.f10004a;
                C8541r.m11034b(obj);
                t9 = obj;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19962d2 = (C19962D) this.f10004a;
                    C8541r.m11034b(obj);
                    obj2 = obj;
                    c19962d2.f64585a = ((Number) obj2).intValue();
                    return Unit.f64582a;
                }
                c19962d = (C19962D) this.f10004a;
                C8541r.m11034b(obj);
                obj3 = obj;
            }
            c19962d.f64585a = ((Number) obj3).intValue();
            return Unit.f64582a;
            c19964f.f64587a = t9;
            InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
            this.f10004a = c19962d2;
            this.f10005b = 2;
            Integer version = interfaceC3107YM4926g.getVersion();
            if (version == enumC18475a) {
                return enumC18475a;
            }
            c19962d = c19962d2;
            obj3 = version;
            c19962d.f64585a = ((Number) obj3).intValue();
            return Unit.f64582a;
        } catch (C3111b unused) {
            Object obj4 = c19964f2.f64587a;
            this.f10004a = c19962d2;
            this.f10005b = 3;
            Object objM4929j = c3133m.m4929j(obj4, true, this);
            obj2 = objM4929j;
        }
    }
}
