package androidx.glance.session;

import ai.C8541r;
import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.C9553b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import p087E.C0911a;
import p118F9.C1361g;
import p279N5.C3869Y;
import p292Nj.AbstractC4044C;
import p292Nj.C4045C0;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p705j3.AbstractC19283j;
import p705j3.C19265C;
import p705j3.C19268F;
import p705j3.C19278e;
import p705j3.C19292s;
import p705j3.InterfaceC19269G;
import p705j3.InterfaceC19284k;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lj3/k;", "sessionManager", "Lj3/F;", "timeouts", "LNj/C;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "glance"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class SessionWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a */
    public final WorkerParameters f31856a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19284k f31857b;

    /* JADX INFO: renamed from: c */
    public final C19268F f31858c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4044C f31859d;

    /* JADX INFO: renamed from: e */
    public final String f31860e;

    /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker", m24904f = "SessionWorker.kt", m24905l = {103, 124, C13449BR.hasCollab, C13449BR.fullName, C13449BR.hasCollab, C13449BR.hasCollab}, m24906m = "doWork", m24907v = 1)
    public static final class C9124a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public int f31861a;

        /* JADX INFO: renamed from: b */
        public Object f31862b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f31863c;

        /* JADX INFO: renamed from: e */
        public int f31865e;

        public C9124a(Continuation<? super C9124a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f31863c = obj;
            this.f31865e |= Integer.MIN_VALUE;
            return SessionWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$2", m24904f = "SessionWorker.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9125b extends AbstractC18781i implements InterfaceC21237p<InterfaceC19293t, Continuation<? super AbstractC19283j>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31866a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31867b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC19283j f31868c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9125b(AbstractC19283j abstractC19283j, Continuation<? super C9125b> continuation) {
            super(2, continuation);
            this.f31868c = abstractC19283j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C9125b c9125b = new C9125b(this.f31868c, continuation);
            c9125b.f31867b = obj;
            return c9125b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19293t interfaceC19293t, Continuation<? super AbstractC19283j> continuation) {
            return ((C9125b) create(interfaceC19293t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31866a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC19293t interfaceC19293t = (InterfaceC19293t) this.f31867b;
            this.f31866a = 1;
            Object objMo25633b = interfaceC19293t.mo25633b(this.f31868c, this);
            return objMo25633b == enumC18475a ? enumC18475a : objMo25633b;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$3", m24904f = "SessionWorker.kt", m24905l = {C13449BR.hasNext}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9126c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31869a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC19283j f31871c;

        /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$3$1", m24904f = "SessionWorker.kt", m24905l = {C13449BR.hasNext}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC19293t, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f31872a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f31873b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AbstractC19283j f31874c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC19283j abstractC19283j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f31874c = abstractC19283j;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f31874c, continuation);
                aVar.f31873b = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19293t interfaceC19293t, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC19293t, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f31872a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC19293t interfaceC19293t = (InterfaceC19293t) this.f31873b;
                    AbstractC19283j abstractC19283j = this.f31874c;
                    this.f31872a = 1;
                    if (interfaceC19293t.mo25632a(abstractC19283j.f61652a) == enumC18475a) {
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
        public C9126c(AbstractC19283j abstractC19283j, Continuation<? super C9126c> continuation) {
            super(2, continuation);
            this.f31871c = abstractC19283j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionWorker.this.new C9126c(this.f31871c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C9126c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31869a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SessionWorker sessionWorker = SessionWorker.this;
                a aVar = new a(this.f31871c, null);
                this.f31869a = 1;
                if (sessionWorker.f31857b.mo25631a(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$result$1", m24904f = "SessionWorker.kt", m24905l = {125}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9127d extends AbstractC18781i implements InterfaceC21237p<InterfaceC19269G, Continuation<? super AbstractC9554c.a>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31875a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31876b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC19283j f31878d;

        /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$result$1$1", m24904f = "SessionWorker.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC19269G f31879a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SessionWorker f31880b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC19269G interfaceC19269G, SessionWorker sessionWorker, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f31879a = interfaceC19269G;
                this.f31880b = sessionWorker;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f31879a, this.f31880b, continuation);
            }

            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f31879a.mo25621n(this.f31880b.f31858c.f61582c);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$d$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$result$1$2", m24904f = "SessionWorker.kt", m24905l = {C13449BR.errorMode}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21233l<Continuation<? super AbstractC9554c.a>, Object> {

            /* JADX INFO: renamed from: a */
            public int f31881a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC19269G f31882b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ SessionWorker f31883c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC19283j f31884d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC19269G interfaceC19269G, SessionWorker sessionWorker, AbstractC19283j abstractC19283j, Continuation<? super b> continuation) {
                super(1, continuation);
                this.f31882b = interfaceC19269G;
                this.f31883c = sessionWorker;
                this.f31884d = abstractC19283j;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new b(this.f31882b, this.f31883c, this.f31884d, continuation);
            }

            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Continuation<? super AbstractC9554c.a> continuation) {
                return ((b) create(continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f31881a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    SessionWorker sessionWorker = this.f31883c;
                    Context applicationContext = sessionWorker.getApplicationContext();
                    C3869Y c3869y = new C3869Y(sessionWorker, 6);
                    this.f31881a = 1;
                    if (C19265C.m25618a(this.f31882b, applicationContext, this.f31884d, sessionWorker.f31858c, c3869y, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return new AbstractC9554c.a.c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9127d(AbstractC19283j abstractC19283j, Continuation<? super C9127d> continuation) {
            super(2, continuation);
            this.f31878d = abstractC19283j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C9127d c9127d = SessionWorker.this.new C9127d(this.f31878d, continuation);
            c9127d.f31876b = obj;
            return c9127d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19269G interfaceC19269G, Continuation<? super AbstractC9554c.a> continuation) {
            return ((C9127d) create(interfaceC19269G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31875a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC19269G interfaceC19269G = (InterfaceC19269G) this.f31876b;
            SessionWorker sessionWorker = SessionWorker.this;
            Context applicationContext = sessionWorker.getApplicationContext();
            a aVar = new a(interfaceC19269G, sessionWorker, null);
            b bVar = new b(interfaceC19269G, sessionWorker, this.f31878d, null);
            this.f31875a = 1;
            Object objM6146e = C4054H.m6146e(new C19278e(applicationContext, bVar, aVar, null), this);
            return objM6146e == enumC18475a ? enumC18475a : objM6146e;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorker$doWork$session$1", m24904f = "SessionWorker.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9128e extends AbstractC18781i implements InterfaceC21237p<InterfaceC19293t, Continuation<? super AbstractC19283j>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f31885a;

        public C9128e(Continuation<? super C9128e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C9128e c9128e = SessionWorker.this.new C9128e(continuation);
            c9128e.f31885a = obj;
            return c9128e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19293t interfaceC19293t, Continuation<? super AbstractC19283j> continuation) {
            return ((C9128e) create(interfaceC19293t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return ((InterfaceC19293t) this.f31885a).mo25635d(SessionWorker.this.f31860e);
        }
    }

    public SessionWorker(Context context, WorkerParameters workerParameters, InterfaceC19284k interfaceC19284k, C19268F c19268f, AbstractC4044C abstractC4044C) {
        super(context, workerParameters);
        this.f31856a = workerParameters;
        this.f31857b = interfaceC19284k;
        this.f31858c = c19268f;
        this.f31859d = abstractC4044C;
        C9553b inputData = getInputData();
        interfaceC19284k.getClass();
        inputData.getClass();
        Object obj = inputData.f34584a.get("KEY");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.f31860e = str;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[Catch: all -> 0x004b, TRY_ENTER, TryCatch #0 {all -> 0x004b, blocks: (B:41:0x00a9, B:44:0x00c0, B:52:0x00df, B:55:0x00f2, B:15:0x0046, B:22:0x005c), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2 A[Catch: all -> 0x004b, PHI: r2 r6 r10
      0x00f2: PHI (r2v9 int) = (r2v7 int), (r2v10 int) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r6v6 j3.j) = (r6v4 j3.j), (r6v9 j3.j) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r10v12 java.lang.Object) = (r10v1 java.lang.Object), (r10v17 java.lang.Object) binds: [B:15:0x0046, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x004b, blocks: (B:41:0x00a9, B:44:0x00c0, B:52:0x00df, B:55:0x00f2, B:15:0x0046, B:22:0x005c), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r10 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (p292Nj.C4101g.m6224f(r7, r8, r0) == r1) goto L65;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a2 -> B:38:0x00a3). Please report as a decompilation issue!!! */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doWork(Continuation<? super AbstractC9554c.a> continuation) throws Throwable {
        C9124a c9124a;
        Throwable th2;
        AbstractC19283j abstractC19283j;
        int i10;
        AbstractC19283j abstractC19283j2;
        AbstractC9554c.a aVar;
        C4045C0 c4045c0;
        C9126c c9126c;
        if (continuation instanceof C9124a) {
            c9124a = (C9124a) continuation;
            int i11 = c9124a.f31865e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9124a.f31865e = i11 - Integer.MIN_VALUE;
            } else {
                c9124a = new C9124a(continuation);
            }
        } else {
            c9124a = new C9124a(continuation);
        }
        Object objMo25631a = c9124a.f31863c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9124a.f31865e;
        InterfaceC19284k interfaceC19284k = this.f31857b;
        try {
            switch (i12) {
                case 0:
                    C8541r.m11034b(objMo25631a);
                    C9128e c9128e = new C9128e(null);
                    c9124a.f31865e = 1;
                    objMo25631a = interfaceC19284k.mo25631a(c9128e, c9124a);
                    break;
                case 1:
                    C8541r.m11034b(objMo25631a);
                    abstractC19283j = (AbstractC19283j) objMo25631a;
                    if (abstractC19283j == null) {
                        if (this.f31856a.f34560e != 0) {
                            return new AbstractC9554c.a.c();
                        }
                        throw new IllegalStateException(("No session available for key " + this.f31860e).toString());
                    }
                    i10 = 0;
                    abstractC19283j2 = abstractC19283j;
                    if (abstractC19283j2 != null || i10 >= 3) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
                        C9553b c9553b = new C9553b(linkedHashMap);
                        C9553b.b.m13932c(c9553b);
                        return new AbstractC9554c.a.c(c9553b);
                    }
                    i10++;
                    C1361g c1361g = this.f31858c.f61583d;
                    C9127d c9127d = new C9127d(abstractC19283j2, null);
                    c9124a.f31862b = abstractC19283j2;
                    c9124a.f31861a = i10;
                    c9124a.f31865e = 2;
                    objMo25631a = C0911a.m1584r(c1361g, c9127d, c9124a);
                    if (objMo25631a != enumC18475a) {
                        aVar = (AbstractC9554c.a) objMo25631a;
                        if (aVar != null) {
                            if (abstractC19283j2.f61654c.get()) {
                                c4045c0 = C4045C0.f13734a;
                                c9126c = new C9126c(abstractC19283j2, null);
                                c9124a.f31862b = aVar;
                                c9124a.f31865e = 3;
                                if (C4101g.m6224f(c4045c0, c9126c, c9124a) == enumC18475a) {
                                }
                            }
                            return aVar;
                        }
                        C9125b c9125b = new C9125b(abstractC19283j2, null);
                        c9124a.f31862b = abstractC19283j2;
                        c9124a.f31861a = i10;
                        c9124a.f31865e = 4;
                        objMo25631a = interfaceC19284k.mo25631a(c9125b, c9124a);
                        if (objMo25631a == enumC18475a) {
                            abstractC19283j = (AbstractC19283j) objMo25631a;
                            if (abstractC19283j2.f61654c.get()) {
                                C4045C0 c4045c1 = C4045C0.f13734a;
                                C9126c c9126c2 = new C9126c(abstractC19283j2, null);
                                c9124a.f31862b = abstractC19283j;
                                c9124a.f31861a = i10;
                                c9124a.f31865e = 5;
                                break;
                            }
                            abstractC19283j2 = abstractC19283j;
                            if (abstractC19283j2 != null) {
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
                            C9553b c9553b2 = new C9553b(linkedHashMap2);
                            C9553b.b.m13932c(c9553b2);
                            return new AbstractC9554c.a.c(c9553b2);
                        }
                    }
                    return enumC18475a;
                    throw th2;
                case 2:
                    i10 = c9124a.f31861a;
                    abstractC19283j2 = (AbstractC19283j) c9124a.f31862b;
                    C8541r.m11034b(objMo25631a);
                    aVar = (AbstractC9554c.a) objMo25631a;
                    if (aVar != null) {
                        if (abstractC19283j2.f61654c.get()) {
                            c4045c0 = C4045C0.f13734a;
                            c9126c = new C9126c(abstractC19283j2, null);
                            c9124a.f31862b = aVar;
                            c9124a.f31865e = 3;
                            if (C4101g.m6224f(c4045c0, c9126c, c9124a) == enumC18475a) {
                            }
                        }
                        return aVar;
                    }
                    C9125b c9125b2 = new C9125b(abstractC19283j2, null);
                    c9124a.f31862b = abstractC19283j2;
                    c9124a.f31861a = i10;
                    c9124a.f31865e = 4;
                    objMo25631a = interfaceC19284k.mo25631a(c9125b2, c9124a);
                    if (objMo25631a == enumC18475a) {
                        abstractC19283j = (AbstractC19283j) objMo25631a;
                        if (abstractC19283j2.f61654c.get()) {
                            C4045C0 c4045c2 = C4045C0.f13734a;
                            C9126c c9126c3 = new C9126c(abstractC19283j2, null);
                            c9124a.f31862b = abstractC19283j;
                            c9124a.f31861a = i10;
                            c9124a.f31865e = 5;
                            break;
                        }
                        abstractC19283j2 = abstractC19283j;
                        if (abstractC19283j2 != null) {
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
                        C9553b c9553b3 = new C9553b(linkedHashMap3);
                        C9553b.b.m13932c(c9553b3);
                        return new AbstractC9554c.a.c(c9553b3);
                    }
                    return enumC18475a;
                case 3:
                    AbstractC9554c.a aVar2 = (AbstractC9554c.a) c9124a.f31862b;
                    C8541r.m11034b(objMo25631a);
                    return aVar2;
                case 4:
                    i10 = c9124a.f31861a;
                    abstractC19283j2 = (AbstractC19283j) c9124a.f31862b;
                    C8541r.m11034b(objMo25631a);
                    abstractC19283j = (AbstractC19283j) objMo25631a;
                    if (abstractC19283j2.f61654c.get()) {
                        C4045C0 c4045c3 = C4045C0.f13734a;
                        C9126c c9126c4 = new C9126c(abstractC19283j2, null);
                        c9124a.f31862b = abstractC19283j;
                        c9124a.f31861a = i10;
                        c9124a.f31865e = 5;
                        break;
                    }
                    abstractC19283j2 = abstractC19283j;
                    if (abstractC19283j2 != null) {
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    linkedHashMap4.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
                    C9553b c9553b4 = new C9553b(linkedHashMap4);
                    C9553b.b.m13932c(c9553b4);
                    return new AbstractC9554c.a.c(c9553b4);
                case 5:
                    i10 = c9124a.f31861a;
                    abstractC19283j2 = (AbstractC19283j) c9124a.f31862b;
                    C8541r.m11034b(objMo25631a);
                    if (abstractC19283j2 != null) {
                    }
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap5.put("TIMEOUT_EXIT_REASON", Boolean.TRUE);
                    C9553b c9553b5 = new C9553b(linkedHashMap5);
                    C9553b.b.m13932c(c9553b5);
                    return new AbstractC9554c.a.c(c9553b5);
                case 6:
                    th2 = (Throwable) c9124a.f31862b;
                    C8541r.m11034b(objMo25631a);
                    throw th2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            if (!abstractC19283j2.f61654c.get()) {
                throw th3;
            }
            C4045C0 c4045c4 = C4045C0.f13734a;
            C9126c c9126c5 = new C9126c(abstractC19283j2, null);
            c9124a.f31862b = th3;
            c9124a.f31865e = 6;
            if (C4101g.m6224f(c4045c4, c9126c5, c9124a) != enumC18475a) {
                th2 = th3;
            }
            return enumC18475a;
        }
    }

    @Override // androidx.work.CoroutineWorker
    public final AbstractC4044C getCoroutineContext() {
        return this.f31859d;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, C19292s.f61681a, null, null, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionWorker(Context context, WorkerParameters workerParameters, InterfaceC19284k interfaceC19284k, C19268F c19268f, AbstractC4044C abstractC4044C, int i10, C19976g c19976g) {
        InterfaceC19284k interfaceC19284k2 = (i10 & 4) != 0 ? C19292s.f61681a : interfaceC19284k;
        C19268F c19268f2 = (i10 & 8) != 0 ? new C19268F() : c19268f;
        if ((i10 & 16) != 0) {
            C7858c c7858c = C4087Y.f13770a;
            abstractC4044C = C6890q.f23247a;
        }
        this(context, workerParameters, interfaceC19284k2, c19268f2, abstractC4044C);
    }
}
