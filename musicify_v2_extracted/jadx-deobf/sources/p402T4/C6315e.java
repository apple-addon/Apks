package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import androidx.paging.C9314e;
import androidx.paging.C9326k;
import bi.C10049A;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", m24904f = "CachedPageEventFlow.kt", m24905l = {62, 67}, m24906m = "invokeSuspend")
public final class C6315e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super C10049A<? extends AbstractC9281C<Object>>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Iterator f21234a;

    /* JADX INFO: renamed from: b */
    public int f21235b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21236c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9314e<Object> f21237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6315e(C9314e<Object> c9314e, Continuation<? super C6315e> continuation) {
        super(2, continuation);
        this.f21237d = c9314e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6315e c6315e = new C6315e(this.f21237d, continuation);
        c6315e.f21236c = obj;
        return c6315e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super C10049A<? extends AbstractC9281C<Object>>> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6315e) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x004c->B:24:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        InterfaceC4866h interfaceC4866h2;
        Iterator it;
        C10049A c10049a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21235b;
        C9314e<Object> c9314e = this.f21237d;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4866h = (InterfaceC4866h) this.f21236c;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.f21234a;
                interfaceC4866h2 = (InterfaceC4866h) this.f21236c;
                C8541r.m11034b(obj);
            }
            while (it.hasNext()) {
                c10049a = (C10049A) it.next();
                this.f21236c = interfaceC4866h2;
                this.f21234a = it;
                this.f21235b = 2;
                if (interfaceC4866h2.emit(c10049a, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = (InterfaceC4866h) this.f21236c;
        C9326k<Object> c9326k = c9314e.f33207a;
        this.f21236c = interfaceC4866h;
        this.f21235b = 1;
        obj = c9326k.m13212a(this);
        c9314e.f33210d.start();
        interfaceC4866h2 = interfaceC4866h;
        it = ((List) obj).iterator();
        while (it.hasNext()) {
            c10049a = (C10049A) it.next();
            this.f21236c = interfaceC4866h2;
            this.f21234a = it;
            this.f21235b = 2;
            if (interfaceC4866h2.emit(c10049a, this) == enumC18475a) {
                return enumC18475a;
            }
        }
        return Unit.f64582a;
    }
}
