package p064Ck;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.InterfaceC4208e1;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0719u0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4208e1 f2411a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4052G f2412b;

    /* JADX INFO: renamed from: c */
    public final C0729z0 f2413c;

    /* JADX INFO: renamed from: d */
    public C4059J0 f2414d;

    /* JADX INFO: renamed from: e */
    public final C4677c f2415e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ck.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a BACKWARD;
        public static final a FORWARD;

        /* JADX INFO: renamed from: Ck.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C25956a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2416a;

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
                f2416a = iArr;
            }
        }

        static {
            a aVar = new a("BACKWARD", 0);
            BACKWARD = aVar;
            a aVar2 = new a("FORWARD", 1);
            FORWARD = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: Ck.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final b f2417e = new b(a.FORWARD, 0.0f, new C0721v0(0), new a(1, null));

        /* JADX INFO: renamed from: a */
        public final a f2418a;

        /* JADX INFO: renamed from: b */
        public final float f2419b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21222a<Float> f2420c;

        /* JADX INFO: renamed from: d */
        public final AbstractC18781i f2421d;

        /* JADX INFO: renamed from: Ck.u0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "sh.calvin.reorderable.Scroller$ScrollInfo$Companion$Null$2", m24904f = "Scroller.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {
            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(1, continuation);
            }

            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(a direction, float f10, InterfaceC21222a<Float> interfaceC21222a, InterfaceC21233l<? super Continuation<? super Unit>, ? extends Object> interfaceC21233l) {
            C19981l.m26525g(direction, "direction");
            this.f2418a = direction;
            this.f2419b = f10;
            this.f2420c = interfaceC21222a;
            this.f2421d = (AbstractC18781i) interfaceC21233l;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2418a == bVar.f2418a && Float.compare(this.f2419b, bVar.f2419b) == 0 && this.f2420c.equals(bVar.f2420c) && this.f2421d.equals(bVar.f2421d);
        }

        public final int hashCode() {
            return this.f2421d.hashCode() + ((this.f2420c.hashCode() + C1361g.m2290b(this.f2419b, this.f2418a.hashCode() * 31, 31)) * 31);
        }

        public final String toString() {
            return "ScrollInfo(direction=" + this.f2418a + ", speedMultiplier=" + this.f2419b + ", maxScrollDistanceProvider=" + this.f2420c + ", onScroll=" + this.f2421d + ")";
        }
    }

    /* JADX INFO: renamed from: Ck.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2422a;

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
            f2422a = iArr;
        }
    }

    /* JADX INFO: renamed from: Ck.u0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "sh.calvin.reorderable.Scroller$start$3", m24904f = "Scroller.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2423a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0719u0.this.new d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2423a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2423a = 1;
                if (C0719u0.m1294a(C0719u0.this, this) == enumC18475a) {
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

    public C0719u0(InterfaceC4208e1 scrollableState, InterfaceC4052G scope, C0729z0 c0729z0) {
        C19981l.m26525g(scrollableState, "scrollableState");
        C19981l.m26525g(scope, "scope");
        this.f2411a = scrollableState;
        this.f2412b = scope;
        this.f2413c = c0729z0;
        this.f2415e = C4685k.m6971a(-1, 6, null);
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
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m1294a(p064Ck.C0719u0 r18, gi.AbstractC18775c r19) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p064Ck.C0719u0.m1294a(Ck.u0, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1295b(a aVar) {
        int i10 = c.f2422a[aVar.ordinal()];
        InterfaceC4208e1 interfaceC4208e1 = this.f2411a;
        if (i10 == 1) {
            return interfaceC4208e1.mo4865c();
        }
        if (i10 == 2) {
            return interfaceC4208e1.mo4866d();
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1296c(a direction, float f10, InterfaceC21222a<Float> interfaceC21222a, InterfaceC21233l<? super Continuation<? super Unit>, ? extends Object> interfaceC21233l) {
        C19981l.m26525g(direction, "direction");
        if (!m1295b(direction)) {
            return false;
        }
        if (this.f2414d == null) {
            this.f2414d = C4101g.m6221c(this.f2412b, null, null, new d(null), 3);
        }
        this.f2415e.mo6950e(new b(direction, f10, interfaceC21222a, interfaceC21233l));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (p292Nj.C4130u0.m6263g(r6, r0) == r1) goto L23;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1297d(AbstractC18775c abstractC18775c) {
        C0725x0 c0725x0;
        if (abstractC18775c instanceof C0725x0) {
            c0725x0 = (C0725x0) abstractC18775c;
            int i10 = c0725x0.f2448d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0725x0.f2448d = i10 - Integer.MIN_VALUE;
            } else {
                c0725x0 = new C0725x0(this, abstractC18775c);
            }
        } else {
            c0725x0 = new C0725x0(this, abstractC18775c);
        }
        Object obj = c0725x0.f2446b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0725x0.f2448d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4677c c4677c = this.f2415e;
            b bVar = b.f2417e;
            c0725x0.f2445a = this;
            c0725x0.f2448d = 1;
            if (c4677c.mo6942I(bVar, c0725x0) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c0725x0.f2445a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0725x0.f2445a;
            C8541r.m11034b(obj);
        }
        this.f2414d = null;
        return Unit.f64582a;
        C4059J0 c4059j0 = this.f2414d;
        if (c4059j0 != null) {
            c0725x0.f2445a = this;
            c0725x0.f2448d = 2;
        }
        this.f2414d = null;
        return Unit.f64582a;
    }
}
