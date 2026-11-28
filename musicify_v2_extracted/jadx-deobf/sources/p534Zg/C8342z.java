package p534Zg;

import ai.C8541r;
import bh.C10044f;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kg.C19945f;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p196J4.C2749n2;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p352Qg.InterfaceC4796g;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zg.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8342z implements InterfaceC8341y {

    /* JADX INFO: renamed from: f */
    public static final double f28984f = Math.random();

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f28985g = 0;

    /* JADX INFO: renamed from: a */
    public final C19945f f28986a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4796g f28987b;

    /* JADX INFO: renamed from: c */
    public final C10044f f28988c;

    /* JADX INFO: renamed from: d */
    public final C2749n2 f28989d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18310e f28990e;

    /* JADX INFO: renamed from: Zg.z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", m24904f = "SessionFirelogPublisher.kt", m24905l = {63, 64, 70}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C8331o f28991a;

        /* JADX INFO: renamed from: b */
        public C8342z f28992b;

        /* JADX INFO: renamed from: c */
        public C8340x f28993c;

        /* JADX INFO: renamed from: d */
        public C19945f f28994d;

        /* JADX INFO: renamed from: e */
        public C8338v f28995e;

        /* JADX INFO: renamed from: f */
        public C10044f f28996f;

        /* JADX INFO: renamed from: g */
        public int f28997g;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C8338v f28999j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C8338v c8338v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28999j = c8338v;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8342z.this.new a(this.f28999j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007d  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM10870b;
            Object objM10864a;
            C8331o c8331o;
            C8340x c8340x;
            C19945f c19945f;
            C10044f c10044f;
            C8338v sessionDetails;
            Object objM11025b;
            C19945f firebaseApp;
            C10044f sessionsSettings;
            InterfaceC8517c interfaceC8517c;
            EnumC8325i enumC8325i;
            InterfaceC8517c interfaceC8517c2;
            EnumC8325i enumC8325i2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28997g;
            C8342z c8342z = C8342z.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f28997g = 1;
                objM10870b = C8342z.m10870b(c8342z, this);
                if (objM10870b != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                objM10870b = obj;
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    objM10864a = obj;
                    c8331o = (C8331o) objM10864a;
                    c8340x = C8340x.f28982a;
                    c19945f = c8342z.f28986a;
                    c10044f = c8342z.f28988c;
                    C8515a c8515a = C8515a.f29489a;
                    this.f28991a = c8331o;
                    this.f28992b = c8342z;
                    this.f28993c = c8340x;
                    this.f28994d = c19945f;
                    sessionDetails = this.f28999j;
                    this.f28995e = sessionDetails;
                    this.f28996f = c10044f;
                    this.f28997g = 3;
                    objM11025b = c8515a.m11025b(this);
                    if (objM11025b != enumC18475a) {
                        firebaseApp = c19945f;
                        sessionsSettings = c10044f;
                    }
                    return enumC18475a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sessionsSettings = this.f28996f;
                C8338v c8338v = this.f28995e;
                firebaseApp = this.f28994d;
                c8340x = this.f28993c;
                c8342z = this.f28992b;
                C8331o c8331o2 = this.f28991a;
                C8541r.m11034b(obj);
                sessionDetails = c8338v;
                c8331o = c8331o2;
                objM11025b = obj;
            }
            Map subscribers = (Map) objM11025b;
            String str = c8331o.f28941a;
            c8340x.getClass();
            C19981l.m26525g(firebaseApp, "firebaseApp");
            C19981l.m26525g(sessionDetails, "sessionDetails");
            C19981l.m26525g(sessionsSettings, "sessionsSettings");
            C19981l.m26525g(subscribers, "subscribers");
            String firebaseAuthenticationToken = c8331o.f28942b;
            C19981l.m26525g(firebaseAuthenticationToken, "firebaseAuthenticationToken");
            EnumC8327k enumC8327k = EnumC8327k.SESSION_START;
            interfaceC8517c = (InterfaceC8517c) subscribers.get(InterfaceC8517c.a.PERFORMANCE);
            if (interfaceC8517c == null) {
                enumC8325i = EnumC8325i.COLLECTION_SDK_NOT_INSTALLED;
            } else if (interfaceC8517c.mo11026a()) {
                enumC8325i = EnumC8325i.COLLECTION_ENABLED;
            } else {
                enumC8325i = EnumC8325i.COLLECTION_DISABLED;
            }
            interfaceC8517c2 = (InterfaceC8517c) subscribers.get(InterfaceC8517c.a.CRASHLYTICS);
            if (interfaceC8517c2 == null) {
                enumC8325i2 = EnumC8325i.COLLECTION_SDK_NOT_INSTALLED;
            } else if (interfaceC8517c2.mo11026a()) {
                enumC8325i2 = EnumC8325i.COLLECTION_ENABLED;
            } else {
                enumC8325i2 = EnumC8325i.COLLECTION_DISABLED;
            }
            C8339w c8339w = new C8339w(enumC8327k, new C8308D(sessionDetails.f28975a, sessionDetails.f28976b, sessionDetails.f28977c, sessionDetails.f28978d, new C8326j(enumC8325i, enumC8325i2, sessionsSettings.m14310a()), str, firebaseAuthenticationToken), C8340x.m10868a(firebaseApp));
            int i11 = C8342z.f28985g;
            c8342z.getClass();
            try {
                c8342z.f28989d.m4521b(c8339w);
            } catch (RuntimeException unused) {
            }
            return Unit.f64582a;
            if (((Boolean) objM10870b).booleanValue()) {
                C8331o.a aVar = C8331o.f28940c;
                InterfaceC4796g interfaceC4796g = c8342z.f28987b;
                this.f28997g = 2;
                objM10864a = aVar.m10864a(interfaceC4796g, this);
                if (objM10864a != enumC18475a) {
                    c8331o = (C8331o) objM10864a;
                    c8340x = C8340x.f28982a;
                    c19945f = c8342z.f28986a;
                    c10044f = c8342z.f28988c;
                    C8515a c8515a2 = C8515a.f29489a;
                    this.f28991a = c8331o;
                    this.f28992b = c8342z;
                    this.f28993c = c8340x;
                    this.f28994d = c19945f;
                    sessionDetails = this.f28999j;
                    this.f28995e = sessionDetails;
                    this.f28996f = c10044f;
                    this.f28997g = 3;
                    objM11025b = c8515a2.m11025b(this);
                    if (objM11025b != enumC18475a) {
                        firebaseApp = c19945f;
                        sessionsSettings = c10044f;
                        Map subscribers2 = (Map) objM11025b;
                        String str2 = c8331o.f28941a;
                        c8340x.getClass();
                        C19981l.m26525g(firebaseApp, "firebaseApp");
                        C19981l.m26525g(sessionDetails, "sessionDetails");
                        C19981l.m26525g(sessionsSettings, "sessionsSettings");
                        C19981l.m26525g(subscribers2, "subscribers");
                        String firebaseAuthenticationToken2 = c8331o.f28942b;
                        C19981l.m26525g(firebaseAuthenticationToken2, "firebaseAuthenticationToken");
                        EnumC8327k enumC8327k2 = EnumC8327k.SESSION_START;
                        interfaceC8517c = (InterfaceC8517c) subscribers2.get(InterfaceC8517c.a.PERFORMANCE);
                        if (interfaceC8517c == null) {
                            enumC8325i = EnumC8325i.COLLECTION_SDK_NOT_INSTALLED;
                        } else if (interfaceC8517c.mo11026a()) {
                            enumC8325i = EnumC8325i.COLLECTION_ENABLED;
                        } else {
                            enumC8325i = EnumC8325i.COLLECTION_DISABLED;
                        }
                        interfaceC8517c2 = (InterfaceC8517c) subscribers2.get(InterfaceC8517c.a.CRASHLYTICS);
                        if (interfaceC8517c2 == null) {
                            enumC8325i2 = EnumC8325i.COLLECTION_SDK_NOT_INSTALLED;
                        } else if (interfaceC8517c2.mo11026a()) {
                            enumC8325i2 = EnumC8325i.COLLECTION_ENABLED;
                        } else {
                            enumC8325i2 = EnumC8325i.COLLECTION_DISABLED;
                        }
                        C8339w c8339w2 = new C8339w(enumC8327k2, new C8308D(sessionDetails.f28975a, sessionDetails.f28976b, sessionDetails.f28977c, sessionDetails.f28978d, new C8326j(enumC8325i, enumC8325i2, sessionsSettings.m14310a()), str2, firebaseAuthenticationToken2), C8340x.m10868a(firebaseApp));
                        int i12 = C8342z.f28985g;
                        c8342z.getClass();
                        c8342z.f28989d.m4521b(c8339w2);
                    }
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    public C8342z(C19945f c19945f, InterfaceC4796g interfaceC4796g, C10044f c10044f, C2749n2 c2749n2, InterfaceC18310e interfaceC18310e) {
        this.f28986a = c19945f;
        this.f28987b = interfaceC4796g;
        this.f28988c = c10044f;
        this.f28989d = c2749n2;
        this.f28990e = interfaceC18310e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m10870b(C8342z c8342z, AbstractC18775c abstractC18775c) {
        C8305A c8305a;
        c8342z.getClass();
        if (abstractC18775c instanceof C8305A) {
            c8305a = (C8305A) abstractC18775c;
            int i10 = c8305a.f28853d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8305a.f28853d = i10 - Integer.MIN_VALUE;
            } else {
                c8305a = new C8305A(c8342z, abstractC18775c);
            }
        } else {
            c8305a = new C8305A(c8342z, abstractC18775c);
        }
        Object obj = c8305a.f28851b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8305a.f28853d;
        boolean zBooleanValue = true;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c8305a.f28850a = c8342z;
            c8305a.f28853d = 1;
            if (c8342z.f28988c.m14311b(c8305a) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8342z = c8305a.f28850a;
            C8541r.m11034b(obj);
        }
        C10044f c10044f = c8342z.f28988c;
        Boolean boolM1516b = c10044f.f36744a.m1516b();
        if (boolM1516b != null) {
            zBooleanValue = boolM1516b.booleanValue();
        } else {
            Boolean boolM14306a = c10044f.f36745b.m14306a();
            if (boolM14306a != null) {
                zBooleanValue = boolM14306a.booleanValue();
            }
        }
        if (zBooleanValue) {
            return f28984f <= c8342z.f28988c.m14310a() ? Boolean.TRUE : Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // p534Zg.InterfaceC8341y
    /* JADX INFO: renamed from: a */
    public final void mo10869a(C8338v c8338v) {
        C4101g.m6221c(C4054H.m6142a(this.f28990e), null, null, new a(c8338v, null), 3);
    }
}
