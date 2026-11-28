package K2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
public final class C1580h extends p150gi.i implements p308oi.p<Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f9999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1577e f10000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<InterfaceC1577e<Object>> f10004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10005g;

    /* JADX INFO: renamed from: K2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1577e<Object> f10007b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1577e<Object> interfaceC1577e, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f10007b = interfaceC1577e;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f10007b, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f10006a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f10006a = 1;
                if (this.f10007b.e() == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1580h(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f10004f = list;
        this.f10005g = arrayList;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1580h c1580h = new C1580h(this.f10004f, this.f10005g, continuation);
        c1580h.f10003e = obj;
        return c1580h;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Continuation<Object> continuation) {
        return ((C1580h) create(obj, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f10002d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f9999a
            java.lang.Object r4 = r9.f10003e
            java.util.List r4 = (java.util.List) r4
            p020ai.r.b(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            java.lang.Object r1 = r9.f10001c
            K2.e r4 = r9.f10000b
            java.util.Iterator r5 = r9.f9999a
            java.lang.Object r6 = r9.f10003e
            java.util.List r6 = (java.util.List) r6
            p020ai.r.b(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f10003e
            java.util.List<K2.e<java.lang.Object>> r1 = r9.f10004f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r9.f10005g
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            K2.e r5 = (K2.InterfaceC1577e) r5
            r9.f10003e = r4
            r9.f9999a = r1
            r9.f10000b = r5
            r9.f10001c = r10
            r9.f10002d = r3
            java.lang.Object r6 = r5.f(r10, r9)
            if (r6 != r0) goto L5b
            goto L81
        L5b:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L84
            K2.h$a r10 = new K2.h$a
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.f10003e = r4
            r9.f9999a = r5
            r9.f10000b = r7
            r9.f10001c = r7
            r9.f10002d = r2
            java.lang.Object r10 = r6.g(r1, r9)
            if (r10 != r0) goto L82
        L81:
            return r0
        L82:
            r1 = r5
            goto L3e
        L84:
            r10 = r1
            goto L82
        L86:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C1580h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
