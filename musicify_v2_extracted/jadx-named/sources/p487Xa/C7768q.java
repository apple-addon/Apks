package p487Xa;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p047C3.C0514b;
import p067D1.C0767v;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p436Uj.C6877d;
import p437V.C6928b0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Xa.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7768q {

    /* JADX INFO: renamed from: a */
    public static final C7768q f26510a = new C7768q();

    /* JADX INFO: renamed from: b */
    public static final C4901y0 f26511b;

    /* JADX INFO: renamed from: c */
    public static volatile PersonalSocialProfile f26512c;

    /* JADX INFO: renamed from: d */
    public static final C4875l0 f26513d;

    /* JADX INFO: renamed from: e */
    public static final C4875l0 f26514e;

    /* JADX INFO: renamed from: f */
    public static final C8348c f26515f;

    /* JADX INFO: renamed from: g */
    public static volatile boolean f26516g;

    /* JADX INFO: renamed from: Xa.q$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$1", m24904f = "SocialProfileCache.kt", m24905l = {115}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f26517a;

        /* JADX INFO: renamed from: Xa.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26063a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public static final C26063a<T> f26518a = new C26063a<>();

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objM10246b;
                C7768q c7768q = C7768q.f26510a;
                c7768q.getClass();
                if (C0767v.m1394e().m26791a().isLoggedIn()) {
                    C7768q.f26516g = true;
                    objM10246b = c7768q.m10246b(true, continuation);
                    if (objM10246b != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM10246b = Unit.f64582a;
                    }
                } else {
                    C7768q.f26512c = null;
                    C7768q.f26511b.setValue(null);
                    C7768q.f26516g = true;
                    objM10246b = Unit.f64582a;
                }
                return objM10246b == EnumC18475a.COROUTINE_SUSPENDED ? objM10246b : Unit.f64582a;
            }
        }

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f26517a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                InterfaceC4866h interfaceC4866h = C26063a.f26518a;
                this.f26517a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C7769r(interfaceC4866h), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    /* JADX INFO: renamed from: Xa.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4864g<PersonalSocialProfile> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4901y0 f26519a;

        /* JADX INFO: renamed from: Xa.q$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f26520a;

            /* JADX INFO: renamed from: Xa.q$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$special$$inlined$map$1$2", m24904f = "SocialProfileCache.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26064a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f26521a;

                /* JADX INFO: renamed from: b */
                public int f26522b;

                public C26064a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f26521a = obj;
                    this.f26522b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f26520a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26064a c26064a;
                if (continuation instanceof C26064a) {
                    c26064a = (C26064a) continuation;
                    int i10 = c26064a.f26522b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26064a.f26522b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26064a = new C26064a(continuation);
                    }
                } else {
                    c26064a = new C26064a(continuation);
                }
                Object obj2 = c26064a.f26521a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26064a.f26522b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
                    if (personalSocialProfile == null || !personalSocialProfile.isOnboarded()) {
                        personalSocialProfile = null;
                    }
                    c26064a.f26522b = 1;
                    if (this.f26520a.emit(personalSocialProfile, c26064a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public b(C4901y0 c4901y0) {
            this.f26519a = c4901y0;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super PersonalSocialProfile> interfaceC4866h, Continuation continuation) throws Throwable {
            Object objCollect = this.f26519a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    static {
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        f26511b = c4901y0M7132a;
        f26513d = C12947Q0.m16676f(c4901y0M7132a);
        f26514e = C12947Q0.m16667E(new b(c4901y0M7132a), c6877dM6142a, InterfaceC4893u0.a.f16418a, null);
        f26515f = C8349d.m10877a();
        f26516g = true;
        C4101g.m6221c(c6877dM6142a, null, null, new a(2, null), 3);
    }

    /* JADX INFO: renamed from: a */
    public static final void m10244a(UserProfile userProfile) {
        String socialProfileId;
        boolean z10 = false;
        boolean z11 = userProfile != null && userProfile.getIsOnBoarded();
        f26510a.getClass();
        boolean z12 = z11 != C19403T0.m25721i();
        C19403T0.m25725m(z11);
        if (z12) {
            C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_ONBOARDED_CHANGED, null));
        }
        C19403T0.m25724l((userProfile == null || (socialProfileId = userProfile.getSocialProfileId()) == null || socialProfileId.length() <= 0) ? false : true);
        if (userProfile != null && userProfile.getIsOnboardingBlocked()) {
            z10 = true;
        }
        C19403T0.m25723k(z10);
        f26516g = true;
        if (userProfile != null) {
            C0767v.m1394e().m26797i().addProfile(userProfile);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m10245d(Map map, AbstractC18781i abstractC18781i) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C7774w(map, null), abstractC18781i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Serializable m10246b(boolean z10, Continuation continuation) {
        C7770s c7770s;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        Throwable th2;
        if (continuation instanceof C7770s) {
            c7770s = (C7770s) continuation;
            int i10 = c7770s.f26532e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7770s.f26532e = i10 - Integer.MIN_VALUE;
            } else {
                c7770s = new C7770s(this, continuation);
            }
        } else {
            c7770s = new C7770s(this, continuation);
        }
        Object obj = c7770s.f26530c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7770s.f26532e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = f26515f;
                c7770s.f26529b = interfaceC8346a;
                c7770s.f26528a = z10;
                c7770s.f26532e = 1;
                if (interfaceC8346a.mo10873a(c7770s) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = c7770s.f26529b;
                try {
                    C8541r.m11034b(obj);
                    PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
                    interfaceC8346a2.mo10874b(null);
                    return personalSocialProfile;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a2.mo10874b(null);
                    throw th2;
                }
            }
            z10 = c7770s.f26528a;
            InterfaceC8346a interfaceC8346a3 = c7770s.f26529b;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C7772u c7772u = new C7772u(z10, null);
            c7770s.f26529b = interfaceC8346a;
            c7770s.f26532e = 2;
            Object objM6224f = C4101g.m6224f(executorC7857b, c7772u, c7770s);
            if (objM6224f != enumC18475a) {
                interfaceC8346a2 = interfaceC8346a;
                obj = objM6224f;
                PersonalSocialProfile personalSocialProfile2 = (PersonalSocialProfile) obj;
                interfaceC8346a2.mo10874b(null);
                return personalSocialProfile2;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            interfaceC8346a2 = interfaceC8346a;
            th2 = th4;
            interfaceC8346a2.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final Object m10247c(AbstractC18775c abstractC18775c) {
        C7773v c7773v;
        if (abstractC18775c instanceof C7773v) {
            c7773v = (C7773v) abstractC18775c;
            int i10 = c7773v.f26540d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7773v.f26540d = i10 - Integer.MIN_VALUE;
            } else {
                c7773v = new C7773v(this, abstractC18775c);
            }
        } else {
            c7773v = new C7773v(this, abstractC18775c);
        }
        Object obj = c7773v.f26538b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7773v.f26540d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c7773v.f26537a = this;
                c7773v.f26540d = 1;
                Serializable serializableM10246b = m10246b(true, c7773v);
                this = serializableM10246b;
                if (serializableM10246b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C7768q c7768q = c7773v.f26537a;
                C8541r.m11034b(obj);
                this = c7768q;
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            C0514b.m950i(this, new C6928b0(1));
        }
        return Unit.f64582a;
    }
}
