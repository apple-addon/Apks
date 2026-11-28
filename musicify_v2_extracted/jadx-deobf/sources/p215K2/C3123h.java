package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", m24904f = "DataMigrationInitializer.kt", m24905l = {44, 46}, m24906m = "invokeSuspend")
public final class C3123h extends AbstractC18781i implements InterfaceC21237p<Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public Iterator f10111a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3117e f10112b;

    /* JADX INFO: renamed from: c */
    public Object f10113c;

    /* JADX INFO: renamed from: d */
    public int f10114d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f10115e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<InterfaceC3117e<Object>> f10116f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ArrayList f10117g;

    /* JADX INFO: renamed from: K2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", m24904f = "DataMigrationInitializer.kt", m24905l = {45}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f10118a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3117e<Object> f10119b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3117e<Object> interfaceC3117e, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f10119b = interfaceC3117e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f10119b, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f10118a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f10118a = 1;
                if (this.f10119b.mo4917e() == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3123h(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f10116f = list;
        this.f10117g = arrayList;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3123h c3123h = new C3123h(this.f10116f, this.f10117g, continuation);
        c3123h.f10115e = obj;
        return c3123h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Continuation<Object> continuation) {
        return ((C3123h) create(obj, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r9.f10114d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f10111a
            java.lang.Object r4 = r9.f10115e
            java.util.List r4 = (java.util.List) r4
            ai.C8541r.m11034b(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            java.lang.Object r1 = r9.f10113c
            K2.e r4 = r9.f10112b
            java.util.Iterator r5 = r9.f10111a
            java.lang.Object r6 = r9.f10115e
            java.util.List r6 = (java.util.List) r6
            ai.C8541r.m11034b(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            ai.C8541r.m11034b(r10)
            java.lang.Object r10 = r9.f10115e
            java.util.List<K2.e<java.lang.Object>> r1 = r9.f10116f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r9.f10117g
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            K2.e r5 = (p215K2.InterfaceC3117e) r5
            r9.f10115e = r4
            r9.f10111a = r1
            r9.f10112b = r5
            r9.f10113c = r10
            r9.f10114d = r3
            java.lang.Object r6 = r5.mo4918f(r10, r9)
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
            r9.f10115e = r4
            r9.f10111a = r5
            r9.f10112b = r7
            r9.f10113c = r7
            r9.f10114d = r2
            java.lang.Object r10 = r6.mo4919g(r1, r9)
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
        throw new UnsupportedOperationException("Method not decompiled: p215K2.C3123h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
