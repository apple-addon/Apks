package p033b9;

import E1.M;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$addMemberInline$1", f = "ICloudMemberEnterPasswordFragment.kt", l = {BR.iconDrawable}, m = "invokeSuspend")
public final class f0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ICloudMemberEnterPasswordFragment f35517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f35519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f35520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f35521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f35522g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ICloudMemberEnterPasswordFragment f35523a;

        public a(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment) {
            this.f35523a = iCloudMemberEnterPasswordFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            int i10 = ICloudMemberEnterPasswordFragment.f43428e;
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f35523a;
            iCloudMemberEnterPasswordFragment.z1(false);
            iCloudMemberEnterPasswordFragment.t1().refreshFamilyMemberDetails();
            M.g(iCloudMemberEnterPasswordFragment).g(R.id.family_info_fragment, false);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, String str, String str2, String str3, boolean z10, boolean z11, Continuation<? super f0> continuation) {
        super(2, continuation);
        this.f35517b = iCloudMemberEnterPasswordFragment;
        this.f35518c = str;
        this.f35519d = str2;
        this.f35520e = str3;
        this.f35521f = z10;
        this.f35522g = z11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f0(this.f35517b, this.f35518c, this.f35519d, this.f35520e, this.f35521f, this.f35522g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35516a;
        if (i10 == 0) {
            r.b(obj);
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f35517b;
            FamilyViewModel familyViewModelT1 = iCloudMemberEnterPasswordFragment.t1();
            Boolean boolValueOf = Boolean.valueOf(this.f35521f);
            String str = this.f35519d;
            String str2 = this.f35520e;
            String str3 = this.f35518c;
            InterfaceC1832g<FamilyMemberDetailsResponse> interfaceC1832gAddMemberToFamily = familyViewModelT1.addMemberToFamily(str3, str, str3, str, str2, boolValueOf, this.f35522g);
            a aVar2 = new a(iCloudMemberEnterPasswordFragment);
            this.f35516a = 1;
            if (interfaceC1832gAddMemberToFamily.collect(aVar2, this) == aVar) {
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
