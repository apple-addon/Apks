package Ck;

import Nj.C1699g;
import Nj.J0;
import O.e1;
import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f2413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z0 f2414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J0 f2415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pj.c f2416e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a BACKWARD;
        public static final a FORWARD;

        /* JADX INFO: renamed from: Ck.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0023a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2417a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.BACKWARD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.FORWARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f2417a = iArr;
            }
        }

        static {
            a aVar = new a("BACKWARD", 0);
            BACKWARD = aVar;
            a aVar2 = new a("FORWARD", 1);
            FORWARD = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f2418e = new b(a.FORWARD, 0.0f, new v0(0), new a(1, null));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f2419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f2420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.a<Float> f2421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p150gi.i f2422d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "sh.calvin.reorderable.Scroller$ScrollInfo$Companion$Null$2", f = "Scroller.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {
            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(1, continuation);
            }

            @Override // p308oi.l
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(a direction, float f10, p308oi.a<Float> aVar, p308oi.l<? super Continuation<? super Unit>, ? extends Object> lVar) {
            kotlin.jvm.internal.l.g(direction, "direction");
            this.f2419a = direction;
            this.f2420b = f10;
            this.f2421c = aVar;
            this.f2422d = (p150gi.i) lVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2419a == bVar.f2419a && Float.compare(this.f2420b, bVar.f2420b) == 0 && this.f2421c.equals(bVar.f2421c) && this.f2422d.equals(bVar.f2422d);
        }

        public final int hashCode() {
            return this.f2422d.hashCode() + ((this.f2421c.hashCode() + F9.g.b(this.f2420b, this.f2419a.hashCode() * 31, 31)) * 31);
        }

        public final String toString() {
            return "ScrollInfo(direction=" + this.f2419a + ", speedMultiplier=" + this.f2420b + ", maxScrollDistanceProvider=" + this.f2421c + ", onScroll=" + this.f2422d + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2423a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.BACKWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FORWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2423a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.Scroller$start$3", f = "Scroller.kt", l = {BR.fullName}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2424a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2424a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2424a = 1;
                if (u0.a(u0.this, this) == aVar) {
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

    public u0(e1 scrollableState, Nj.G scope, z0 z0Var) {
        kotlin.jvm.internal.l.g(scrollableState, "scrollableState");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.f2412a = scrollableState;
        this.f2413b = scope;
        this.f2414c = z0Var;
        this.f2416e = Pj.k.a(-1, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r11v1, types: [gi.i, oi.l] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(Ck.u0 r18, p150gi.c r19) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.u0.a(Ck.u0, gi.c):java.lang.Object");
    }

    public final boolean b(a aVar) {
        int i10 = c.f2423a[aVar.ordinal()];
        e1 e1Var = this.f2412a;
        if (i10 == 1) {
            return e1Var.c();
        }
        if (i10 == 2) {
            return e1Var.d();
        }
        throw new p020ai.n();
    }

    public final boolean c(a direction, float f10, p308oi.a<Float> aVar, p308oi.l<? super Continuation<? super Unit>, ? extends Object> lVar) {
        kotlin.jvm.internal.l.g(direction, "direction");
        if (!b(direction)) {
            return false;
        }
        if (this.f2415d == null) {
            this.f2415d = C1699g.c(this.f2413b, null, null, new d(null), 3);
        }
        this.f2416e.e(new b(direction, f10, aVar, lVar));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (Nj.C1727u0.g(r6, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(p150gi.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof Ck.x0
            if (r0 == 0) goto L13
            r0 = r6
            Ck.x0 r0 = (Ck.x0) r0
            int r1 = r0.f2449d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2449d = r1
            goto L18
        L13:
            Ck.x0 r0 = new Ck.x0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f2447b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2449d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Ck.u0 r5 = r0.f2446a
            p020ai.r.b(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            Ck.u0 r5 = r0.f2446a
            p020ai.r.b(r6)
            goto L4c
        L3a:
            p020ai.r.b(r6)
            Pj.c r6 = r5.f2416e
            Ck.u0$b r2 = Ck.u0.b.f2418e
            r0.f2446a = r5
            r0.f2449d = r4
            java.lang.Object r6 = r6.I(r2, r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            Nj.J0 r6 = r5.f2415d
            if (r6 == 0) goto L5b
            r0.f2446a = r5
            r0.f2449d = r3
            java.lang.Object r6 = Nj.C1727u0.g(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            r6 = 0
            r5.f2415d = r6
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.u0.d(gi.c):java.lang.Object");
    }
}
