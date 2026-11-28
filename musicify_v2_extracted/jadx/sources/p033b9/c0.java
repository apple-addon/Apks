package p033b9;

import Nj.G;
import Qj.C1847w;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1", f = "ICloudInviteFragment.kt", l = {80}, m = "invokeSuspend")
public final class c0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f35488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f35491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f35492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<FamilyMemberDetailsResponse, Unit> f35493g;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1$1", f = "ICloudInviteFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f35494a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p308oi.a<Unit> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35494a = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35494a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = d0.f35500d;
            this.f35494a.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f35495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<FamilyMemberDetailsResponse, Unit> f35496b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(p308oi.a<Unit> aVar, l<? super FamilyMemberDetailsResponse, Unit> lVar) {
            this.f35495a = aVar;
            this.f35496b = lVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
            if (familyMemberDetailsResponse == null) {
                int i10 = d0.f35500d;
                this.f35495a.invoke();
            } else {
                this.f35496b.invoke(familyMemberDetailsResponse);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, String str, boolean z10, String str2, p308oi.a aVar, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f35488b = d0Var;
        this.f35489c = str;
        this.f35490d = z10;
        this.f35491e = str2;
        this.f35492f = aVar;
        this.f35493g = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p308oi.a<Unit> aVar = this.f35492f;
        l<FamilyMemberDetailsResponse, Unit> lVar = this.f35493g;
        return new c0(this.f35488b, this.f35489c, this.f35490d, this.f35491e, aVar, lVar, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35487a;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC1832g<FamilyMemberDetailsResponse> interfaceC1832gSendInvitation = this.f35488b.t1().sendInvitation(this.f35489c, false, this.f35490d, null, this.f35491e);
            p308oi.a<Unit> aVar2 = this.f35492f;
            C1847w c1847w = new C1847w(interfaceC1832gSendInvitation, new a(aVar2, null));
            b bVar = new b(aVar2, this.f35493g);
            this.f35487a = 1;
            if (c1847w.collect(bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
