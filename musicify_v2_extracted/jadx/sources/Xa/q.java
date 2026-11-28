package Xa;

import C3.C0984b;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.k0;
import Qj.l0;
import Qj.u0;
import Qj.y0;
import Qj.z0;
import Uj.C2505d;
import V.b0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f26161a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y0 f26162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile PersonalSocialProfile f26163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f26164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f26165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Zj.c f26166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f26167g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$1", f = "SocialProfileCache.kt", l = {115}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26168a;

        /* JADX INFO: renamed from: Xa.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0274a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0274a<T> f26169a = new C0274a<>();

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objB;
                q qVar = q.f26161a;
                qVar.getClass();
                if (D1.v.e().a().isLoggedIn()) {
                    q.f26167g = true;
                    objB = qVar.b(true, continuation);
                    if (objB != p129fi.a.COROUTINE_SUSPENDED) {
                        objB = Unit.f62964a;
                    }
                } else {
                    q.f26163c = null;
                    q.f26162b.setValue(null);
                    q.f26167g = true;
                    objB = Unit.f62964a;
                }
                return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
            }
        }

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26168a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                InterfaceC1833h interfaceC1833h = C0274a.f26169a;
                this.f26168a = 1;
                Object objCollect = k0Var.f16132a.collect(new r(interfaceC1833h), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1832g<PersonalSocialProfile> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f26170a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f26171a;

            /* JADX INFO: renamed from: Xa.q$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$special$$inlined$map$1$2", f = "SocialProfileCache.kt", l = {50}, m = "emit")
            public static final class C0275a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f26172a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f26173b;

                public C0275a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f26172a = obj;
                    this.f26173b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f26171a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0275a c0275a;
                if (continuation instanceof C0275a) {
                    c0275a = (C0275a) continuation;
                    int i10 = c0275a.f26173b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0275a.f26173b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0275a = new C0275a(continuation);
                    }
                } else {
                    c0275a = new C0275a(continuation);
                }
                Object obj2 = c0275a.f26172a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0275a.f26173b;
                if (i11 == 0) {
                    p020ai.r.b(obj2);
                    PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
                    if (personalSocialProfile == null || !personalSocialProfile.isOnboarded()) {
                        personalSocialProfile = null;
                    }
                    c0275a.f26173b = 1;
                    if (this.f26171a.emit(personalSocialProfile, c0275a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public b(y0 y0Var) {
            this.f26170a = y0Var;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super PersonalSocialProfile> interfaceC1833h, Continuation continuation) throws Throwable {
            Object objCollect = this.f26170a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    static {
        Xj.c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b.plus(Gj.p.c()));
        y0 y0VarA = z0.a(null);
        f26162b = y0VarA;
        f26164d = Q0.f(y0VarA);
        f26165e = Q0.E(new b(y0VarA), c2505dA, u0.a.f16218a, null);
        f26166f = Zj.d.a();
        f26167g = true;
        C1699g.c(c2505dA, null, null, new a(2, null), 3);
    }

    public static final void a(UserProfile userProfile) {
        String socialProfileId;
        boolean z10 = false;
        boolean z11 = userProfile != null && userProfile.getIsOnBoarded();
        f26161a.getClass();
        boolean z12 = z11 != T0.i();
        T0.m(z11);
        if (z12) {
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED, null));
        }
        T0.l((userProfile == null || (socialProfileId = userProfile.getSocialProfileId()) == null || socialProfileId.length() <= 0) ? false : true);
        if (userProfile != null && userProfile.getIsOnboardingBlocked()) {
            z10 = true;
        }
        T0.k(z10);
        f26167g = true;
        if (userProfile != null) {
            D1.v.e().i().addProfile(userProfile);
        }
    }

    public static Object d(Map map, p150gi.i iVar) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new w(map, null), iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(boolean z10, Continuation continuation) {
        s sVar;
        Zj.a aVar;
        Zj.a aVar2;
        Throwable th2;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i10 = sVar.f26183e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f26183e = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(this, continuation);
            }
        } else {
            sVar = new s(this, continuation);
        }
        Object obj = sVar.f26181c;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = sVar.f26183e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                aVar = f26166f;
                sVar.f26180b = aVar;
                sVar.f26179a = z10;
                sVar.f26183e = 1;
                if (aVar.a(sVar) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = sVar.f26180b;
                try {
                    p020ai.r.b(obj);
                    PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
                    aVar2.b(null);
                    return personalSocialProfile;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar2.b(null);
                    throw th2;
                }
            }
            z10 = sVar.f26179a;
            Zj.a aVar4 = sVar.f26180b;
            p020ai.r.b(obj);
            aVar = aVar4;
            Xj.c cVar = Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            u uVar = new u(z10, null);
            sVar.f26180b = aVar;
            sVar.f26183e = 2;
            Object objF = C1699g.f(bVar, uVar, sVar);
            if (objF != aVar3) {
                aVar2 = aVar;
                obj = objF;
                PersonalSocialProfile personalSocialProfile2 = (PersonalSocialProfile) obj;
                aVar2.b(null);
                return personalSocialProfile2;
            }
            return aVar3;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th2 = th4;
            aVar2.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(p150gi.c cVar) {
        v vVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i10 = vVar.f26191d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.f26191d = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object obj = vVar.f26189b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = vVar.f26191d;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                vVar.f26188a = this;
                vVar.f26191d = 1;
                Serializable serializableB = b(true, vVar);
                this = serializableB;
                if (serializableB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q qVar = vVar.f26188a;
                p020ai.r.b(obj);
                this = qVar;
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            C0984b.i(this, new b0(1));
        }
        return Unit.f62964a;
    }
}
