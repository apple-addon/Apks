package androidx.room;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.networkBadgeUrl, C13449BR.numberSongs}, m24906m = "invokeSuspend")
public final class C9480S extends AbstractC18781i implements InterfaceC21237p<InterfaceC9464G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34217a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f34218b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9466I f34219c;

    /* JADX INFO: renamed from: androidx.room.S$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.outOfSync, C13449BR.outlineResource}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9463F<Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C9497p.a[] f34220a;

        /* JADX INFO: renamed from: b */
        public C9466I f34221b;

        /* JADX INFO: renamed from: c */
        public InterfaceC9464G f34222c;

        /* JADX INFO: renamed from: d */
        public int f34223d;

        /* JADX INFO: renamed from: e */
        public int f34224e;

        /* JADX INFO: renamed from: f */
        public int f34225f;

        /* JADX INFO: renamed from: g */
        public int f34226g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C9497p.a[] f34227h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C9466I f34228j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC9464G f34229k;

        /* JADX INFO: renamed from: androidx.room.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26108a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f34230a;

            static {
                int[] iArr = new int[C9497p.a.values().length];
                try {
                    iArr[C9497p.a.NO_OP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C9497p.a.ADD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[C9497p.a.REMOVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f34230a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9497p.a[] aVarArr, C9466I c9466i, InterfaceC9464G interfaceC9464G, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34227h = aVarArr;
            this.f34228j = c9466i;
            this.f34229k = interfaceC9464G;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34227h, this.f34228j, this.f34229k, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9463F<Unit> interfaceC9463F, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC9463F, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034  */
        /* JADX WARN: Code duplicated, block: B:26:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007a -> B:27:0x007b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r11.f34226g
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L24
                if (r1 == r2) goto Lc
                if (r1 != r3) goto L1c
            Lc:
                int r1 = r11.f34225f
                int r4 = r11.f34224e
                int r5 = r11.f34223d
                androidx.room.G r6 = r11.f34222c
                androidx.room.I r7 = r11.f34221b
                androidx.room.p$a[] r8 = r11.f34220a
                ai.C8541r.m11034b(r12)
                goto L5d
            L1c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L24:
                ai.C8541r.m11034b(r12)
                androidx.room.p$a[] r12 = r11.f34227h
                int r1 = r12.length
                r4 = 0
                androidx.room.I r5 = r11.f34228j
                androidx.room.G r6 = r11.f34229k
                r8 = r12
                r12 = r4
                r7 = r5
            L32:
                if (r4 >= r1) goto L7d
                r5 = r8[r4]
                int r9 = r12 + 1
                int[] r10 = androidx.room.C9480S.a.C26108a.f34230a
                int r5 = r5.ordinal()
                r5 = r10[r5]
                if (r5 == r2) goto L7a
                if (r5 == r3) goto L65
                r10 = 3
                if (r5 != r10) goto L5f
                r11.f34220a = r8
                r11.f34221b = r7
                r11.f34222c = r6
                r11.f34223d = r9
                r11.f34224e = r4
                r11.f34225f = r1
                r11.f34226g = r3
                java.lang.Object r12 = androidx.room.C9466I.m13819d(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
                goto L79
            L5c:
                r5 = r9
            L5d:
                r12 = r5
                goto L7b
            L5f:
                ai.n r11 = new ai.n
                r11.<init>()
                throw r11
            L65:
                r11.f34220a = r8
                r11.f34221b = r7
                r11.f34222c = r6
                r11.f34223d = r9
                r11.f34224e = r4
                r11.f34225f = r1
                r11.f34226g = r2
                java.lang.Object r12 = androidx.room.C9466I.m13818c(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
            L79:
                return r0
            L7a:
                r12 = r9
            L7b:
                int r4 = r4 + r2
                goto L32
            L7d:
                kotlin.Unit r11 = kotlin.Unit.f64582a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.C9480S.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9480S(C9466I c9466i, Continuation<? super C9480S> continuation) {
        super(2, continuation);
        this.f34219c = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9480S c9480s = new C9480S(this.f34219c, continuation);
        c9480s.f34218b = obj;
        return c9480s;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC9464G interfaceC9464G, Continuation<? super Unit> continuation) {
        return ((C9480S) create(interfaceC9464G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
    
        if (r2.mo13813a(r3, r6, r19) == r1) goto L48;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC9464G interfaceC9464G;
        Object objMo13814b;
        C9497p.a[] aVarArr;
        C9497p.a aVar;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34217a;
        boolean z10 = true;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC9464G = (InterfaceC9464G) this.f34218b;
            this.f34218b = interfaceC9464G;
            this.f34217a = 1;
            objMo13814b = interfaceC9464G.mo13814b(this);
            if (objMo13814b != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC9464G = (InterfaceC9464G) this.f34218b;
            C8541r.m11034b(obj);
            objMo13814b = obj;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        if (((Boolean) objMo13814b).booleanValue()) {
            return Unit.f64582a;
        }
        C9466I c9466i = this.f34219c;
        C9497p c9497p = c9466i.f34143h;
        long[] jArr = c9497p.f34309b;
        ReentrantLock reentrantLock = c9497p.f34308a;
        reentrantLock.lock();
        try {
            if (c9497p.f34311d) {
                boolean z11 = false;
                c9497p.f34311d = false;
                int length = jArr.length;
                aVarArr = new C9497p.a[length];
                int i11 = 0;
                boolean z12 = false;
                while (i11 < length) {
                    boolean z13 = jArr[i11] > 0 ? z10 : z11;
                    boolean[] zArr = c9497p.f34310c;
                    if (z13 != zArr[i11]) {
                        zArr[i11] = z13;
                        aVar = z13 ? C9497p.a.ADD : C9497p.a.REMOVE;
                        z12 = true;
                    } else {
                        aVar = C9497p.a.NO_OP;
                    }
                    aVarArr[i11] = aVar;
                    i11++;
                    z10 = true;
                    z11 = false;
                }
                if (!z12) {
                    aVarArr = null;
                }
                reentrantLock.unlock();
            } else {
                reentrantLock.unlock();
                aVarArr = null;
            }
            if (aVarArr != null) {
                InterfaceC9464G.a aVar2 = InterfaceC9464G.a.IMMEDIATE;
                a aVar3 = new a(aVarArr, c9466i, interfaceC9464G, null);
                this.f34218b = null;
                this.f34217a = 2;
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
