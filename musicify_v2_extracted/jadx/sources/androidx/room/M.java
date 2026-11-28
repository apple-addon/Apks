package androidx.room;

import com.apple.android.music.playback.BR;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", l = {BR.startMargin, BR.structureController}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<G, Continuation<? super Set<? extends Integer>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f33660c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", l = {BR.subImageUrl}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<F<Set<? extends Integer>>, Continuation<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f33662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I f33663c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(I i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33663c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f33663c, continuation);
            aVar.f33662b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(F<Set<? extends Integer>> f10, Continuation<? super Set<? extends Integer>> continuation) {
            return ((a) create(f10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f33661a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            F f10 = (F) this.f33662b;
            this.f33661a = 1;
            Object objA = I.a(this.f33663c, f10, this);
            return objA == aVar ? aVar : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(I i10, Continuation<? super M> continuation) {
        super(2, continuation);
        this.f33660c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M m10 = new M(this.f33660c, continuation);
        m10.f33659b = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Set<? extends Integer>> continuation) {
        return ((M) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f33658a
            bi.z r2 = p042bi.z.f36260a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)     // Catch: android.database.SQLException -> L56
            goto L53
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r1 = r7.f33659b
            androidx.room.G r1 = (androidx.room.G) r1
            p020ai.r.b(r8)
            goto L35
        L22:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f33659b
            r1 = r8
            androidx.room.G r1 = (androidx.room.G) r1
            r7.f33659b = r1
            r7.f33658a = r4
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L35
            goto L52
        L35:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L3e
            goto L56
        L3e:
            androidx.room.G$a r8 = androidx.room.G.a.IMMEDIATE     // Catch: android.database.SQLException -> L56
            androidx.room.M$a r4 = new androidx.room.M$a     // Catch: android.database.SQLException -> L56
            androidx.room.I r5 = r7.f33660c     // Catch: android.database.SQLException -> L56
            r6 = 0
            r4.<init>(r5, r6)     // Catch: android.database.SQLException -> L56
            r7.f33659b = r6     // Catch: android.database.SQLException -> L56
            r7.f33658a = r3     // Catch: android.database.SQLException -> L56
            java.lang.Object r8 = r1.a(r8, r4, r7)     // Catch: android.database.SQLException -> L56
            if (r8 != r0) goto L53
        L52:
            return r0
        L53:
            java.util.Set r8 = (java.util.Set) r8     // Catch: android.database.SQLException -> L56
            return r8
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.M.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
