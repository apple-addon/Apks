package androidx.room;

import Sa.C2144s;
import android.content.Intent;
import com.apple.android.music.playback.BR;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.room.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2976j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f33751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f33752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f33753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f33754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f33755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Sa.r f33756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2144s f33757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f33758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2981o f33759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f33760j;

    /* JADX INFO: renamed from: androidx.room.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f33761a;

        public a(String[] tables) {
            kotlin.jvm.internal.l.g(tables, "tables");
            this.f33761a = tables;
        }

        public abstract void a(Set<String> set);
    }

    /* JADX INFO: renamed from: androidx.room.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.InvalidationTracker$removeObserver$1", f = "InvalidationTracker.android.kt", l = {BR.offline}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33762a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2976j.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f33762a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                I i11 = C2976j.this.f33753c;
                this.f33762a = 1;
                if (i11.f(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public C2976j(w wVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f33751a = wVar;
        this.f33752b = strArr;
        I i10 = new I(wVar, linkedHashMap, linkedHashMap2, strArr, wVar.getUseTempTrackingTable(), new C2978l(1, this, C2976j.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0));
        this.f33753c = i10;
        this.f33754d = new LinkedHashMap();
        this.f33755e = new ReentrantLock();
        this.f33756f = new Sa.r(this, 1);
        this.f33757g = new C2144s(this, 2);
        kotlin.jvm.internal.l.f(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(...)");
        this.f33760j = new Object();
        i10.f33632k = new N5.B(this, 4);
    }

    public final boolean a(a aVar) {
        String[] strArr = aVar.f33761a;
        I i10 = this.f33753c;
        Pair<String[], int[]> pairG = i10.g(strArr);
        String[] strArrComponent1 = pairG.component1();
        int[] iArrComponent2 = pairG.component2();
        r rVar = new r(aVar, iArrComponent2, strArrComponent1);
        ReentrantLock reentrantLock = this.f33755e;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f33754d;
        try {
            r rVar2 = linkedHashMap.containsKey(aVar) ? (r) p042bi.H.q(aVar, linkedHashMap) : (r) linkedHashMap.put(aVar, rVar);
            reentrantLock.unlock();
            return rVar2 == null && i10.f33629h.a(iArrComponent2);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void b(a observer) {
        kotlin.jvm.internal.l.g(observer, "observer");
        ReentrantLock reentrantLock = this.f33755e;
        reentrantLock.lock();
        try {
            r rVar = (r) this.f33754d.remove(observer);
            reentrantLock.unlock();
            if (rVar != null) {
                I i10 = this.f33753c;
                i10.getClass();
                int[] tableIds = rVar.f33801b;
                kotlin.jvm.internal.l.g(tableIds, "tableIds");
                if (i10.f33629h.b(tableIds)) {
                    p116f5.o.a(new b(null));
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Object c(p150gi.i iVar) throws Throwable {
        w wVar = this.f33751a;
        if (wVar.inCompatibilityMode$room_runtime_release() && !wVar.isOpenInternal()) {
            return Unit.f62964a;
        }
        Object objF = this.f33753c.f(iVar);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }
}
