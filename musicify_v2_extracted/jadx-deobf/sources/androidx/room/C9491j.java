package androidx.room;

import ai.C8541r;
import android.content.Intent;
import bi.C10056H;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p279N5.C3847B;
import p292Nj.InterfaceC4052G;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p634f5.C18406o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9491j {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f34266a;

    /* JADX INFO: renamed from: b */
    public final String[] f34267b;

    /* JADX INFO: renamed from: c */
    public final C9466I f34268c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f34269d;

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f34270e;

    /* JADX INFO: renamed from: f */
    public final C5813r f34271f;

    /* JADX INFO: renamed from: g */
    public final C5814s f34272g;

    /* JADX INFO: renamed from: h */
    public Intent f34273h;

    /* JADX INFO: renamed from: i */
    public C9496o f34274i;

    /* JADX INFO: renamed from: j */
    public final Object f34275j;

    /* JADX INFO: renamed from: androidx.room.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public final String[] f34276a;

        public a(String[] tables) {
            C19981l.m26525g(tables, "tables");
            this.f34276a = tables;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo13827a(Set<String> set);
    }

    /* JADX INFO: renamed from: androidx.room.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.InvalidationTracker$removeObserver$1", m24904f = "InvalidationTracker.android.kt", m24905l = {C13449BR.offline}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34277a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C9491j.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34277a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C9466I c9466i = C9491j.this.f34268c;
                this.f34277a = 1;
                if (c9466i.m13821f(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C9491j(AbstractC9504w abstractC9504w, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f34266a = abstractC9504w;
        this.f34267b = strArr;
        C9466I c9466i = new C9466I(abstractC9504w, linkedHashMap, linkedHashMap2, strArr, abstractC9504w.getUseTempTrackingTable(), new C9493l(1, this, C9491j.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0));
        this.f34268c = c9466i;
        this.f34269d = new LinkedHashMap();
        this.f34270e = new ReentrantLock();
        this.f34271f = new C5813r(this, 1);
        this.f34272g = new C5814s(this, 2);
        C19981l.m26524f(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(...)");
        this.f34275j = new Object();
        c9466i.f34146k = new C3847B(this, 4);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13851a(a aVar) {
        String[] strArr = aVar.f34276a;
        C9466I c9466i = this.f34268c;
        Pair<String[], int[]> pairM13822g = c9466i.m13822g(strArr);
        String[] strArrComponent1 = pairM13822g.component1();
        int[] iArrComponent2 = pairM13822g.component2();
        C9499r c9499r = new C9499r(aVar, iArrComponent2, strArrComponent1);
        ReentrantLock reentrantLock = this.f34270e;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f34269d;
        try {
            C9499r c9499r2 = linkedHashMap.containsKey(aVar) ? (C9499r) C10056H.m14322q(aVar, linkedHashMap) : (C9499r) linkedHashMap.put(aVar, c9499r);
            reentrantLock.unlock();
            return c9499r2 == null && c9466i.f34143h.m13854a(iArrComponent2);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13852b(a observer) {
        C19981l.m26525g(observer, "observer");
        ReentrantLock reentrantLock = this.f34270e;
        reentrantLock.lock();
        try {
            C9499r c9499r = (C9499r) this.f34269d.remove(observer);
            reentrantLock.unlock();
            if (c9499r != null) {
                C9466I c9466i = this.f34268c;
                c9466i.getClass();
                int[] tableIds = c9499r.f34316b;
                C19981l.m26525g(tableIds, "tableIds");
                if (c9466i.f34143h.m13855b(tableIds)) {
                    C18406o.m24568a(new b(null));
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m13853c(AbstractC18781i abstractC18781i) throws Throwable {
        AbstractC9504w abstractC9504w = this.f34266a;
        if (abstractC9504w.inCompatibilityMode$room_runtime_release() && !abstractC9504w.isOpenInternal()) {
            return Unit.f64582a;
        }
        Object objM13821f = this.f34268c.m13821f(abstractC18781i);
        return objM13821f == EnumC18475a.COROUTINE_SUSPENDED ? objM13821f : Unit.f64582a;
    }
}
