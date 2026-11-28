package p567b9;

import ai.C8541r;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0953M;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b9.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$addMemberInline$1", m24904f = "ICloudMemberEnterPasswordFragment.kt", m24905l = {C13449BR.iconDrawable}, m24906m = "invokeSuspend")
public final class C9885f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f36063a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ICloudMemberEnterPasswordFragment f36064b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f36065c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f36066d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f36067e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f36068f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f36069g;

    /* JADX INFO: renamed from: b9.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ICloudMemberEnterPasswordFragment f36070a;

        public a(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment) {
            this.f36070a = iCloudMemberEnterPasswordFragment;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            int i10 = ICloudMemberEnterPasswordFragment.f44646e;
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f36070a;
            iCloudMemberEnterPasswordFragment.m16389z1(false);
            iCloudMemberEnterPasswordFragment.m14175t1().refreshFamilyMemberDetails();
            C0953M.m1666g(iCloudMemberEnterPasswordFragment).m6722g(R.id.family_info_fragment, false);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9885f0(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, String str, String str2, String str3, boolean z10, boolean z11, Continuation<? super C9885f0> continuation) {
        super(2, continuation);
        this.f36064b = iCloudMemberEnterPasswordFragment;
        this.f36065c = str;
        this.f36066d = str2;
        this.f36067e = str3;
        this.f36068f = z10;
        this.f36069g = z11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9885f0(this.f36064b, this.f36065c, this.f36066d, this.f36067e, this.f36068f, this.f36069g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9885f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f36063a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f36064b;
            FamilyViewModel familyViewModelM14175t1 = iCloudMemberEnterPasswordFragment.m14175t1();
            Boolean boolValueOf = Boolean.valueOf(this.f36068f);
            String str = this.f36066d;
            String str2 = this.f36067e;
            String str3 = this.f36065c;
            InterfaceC4864g<FamilyMemberDetailsResponse> interfaceC4864gAddMemberToFamily = familyViewModelM14175t1.addMemberToFamily(str3, str, str3, str, str2, boolValueOf, this.f36069g);
            a aVar = new a(iCloudMemberEnterPasswordFragment);
            this.f36063a = 1;
            if (interfaceC4864gAddMemberToFamily.collect(aVar, this) == enumC18475a) {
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
