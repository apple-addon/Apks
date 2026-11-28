package com.apple.android.music.icloud2.model;

import ai.C8537n;
import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10077p;
import bi.C10085x;
import ci.C10359b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0283F;
import p035Bd.C0354c;
import p067D1.C0767v;
import p118F9.C1364j;
import p149Gj.C1708A;
import p195J3.C2446B;
import p195J3.C2454F;
import p195J3.C2495e;
import p195J3.C2501h;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p580c9.C10161b;
import p580c9.C10162c;
import p580c9.C10163d;
import p580c9.C10164e;
import p712ja.C19374E0;
import p712ja.C19388L0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\b\u0007\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJW\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&¢\u0006\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006G"}, m26487d2 = {"Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "rebuildItems", "()V", "", "isOrganizer", "resolveCanAddMember", "(Z)Z", "requestMissingProfileImages", "", AccountProperties.DSID, "", "loadProfileImage", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "response", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;", "onFamilyMemberDetails", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "payment", "onSharedPaymentDetails", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V", "", "Lcom/apple/android/music/icloud2/model/a;", "items", "Lkotlin/Function1;", "Lcom/apple/android/music/icloud2/model/a$b;", "onMemberClick", "Lcom/apple/android/music/icloud2/model/a$c;", "onPendingInviteClick", "Lkotlin/Function0;", "onAddMemberClick", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "latestResponse", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "serverAllowsAddMember", "Z", "", "profileImages", "Ljava/util/Map;", "", "requestedProfileImages", "Ljava/util/Set;", "Companion", "c", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyInfoViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilyInfoViewModel";
    private final InterfaceC4871j0<C12542c> _state;
    private FamilyMemberDetailsResponse latestResponse;
    private final Map<Long, String> profileImages;
    private final Set<Long> requestedProfileImages;
    private boolean serverAllowsAddMember;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C12542c> state;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC12541b {

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC12541b {

            /* JADX INFO: renamed from: a */
            public static final a f44713a = new a();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public final int hashCode() {
                return -782978532;
            }

            public final String toString() {
                return "NotInFamily";
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC12541b {

            /* JADX INFO: renamed from: a */
            public final String f44714a;

            /* JADX INFO: renamed from: b */
            public final String f44715b;

            public b(String str, String str2) {
                this.f44714a = str;
                this.f44715b = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return C19981l.m26521c(this.f44714a, bVar.f44714a) && C19981l.m26521c(this.f44715b, bVar.f44715b);
            }

            public final int hashCode() {
                String str = this.f44714a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f44715b;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ShowMessage(title=");
                sb2.append(this.f44714a);
                sb2.append(", message=");
                return C2446B.m3847a(sb2, this.f44715b, ")");
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC12541b {

            /* JADX INFO: renamed from: a */
            public static final c f44716a = new c();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public final int hashCode() {
                return -608965351;
            }

            public final String toString() {
                return "Stay";
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12542c {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC12559a> f44717a;

        /* JADX INFO: renamed from: b */
        public final C10164e f44718b;

        /* JADX INFO: renamed from: c */
        public final boolean f44719c;

        /* JADX INFO: renamed from: d */
        public final boolean f44720d;

        /* JADX INFO: renamed from: e */
        public final Boolean f44721e;

        /* JADX INFO: renamed from: f */
        public final boolean f44722f;

        /* JADX INFO: renamed from: g */
        public final boolean f44723g;

        public C12542c() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C12542c m16396a(C12542c c12542c, C10359b c10359b, C10164e c10164e, boolean z10, Boolean bool, boolean z11, boolean z12, int i10) {
            List<AbstractC12559a> list = c10359b;
            if ((i10 & 1) != 0) {
                list = c12542c.f44717a;
            }
            List<AbstractC12559a> items = list;
            if ((i10 & 2) != 0) {
                c10164e = c12542c.f44718b;
            }
            C10164e c10164e2 = c10164e;
            boolean z13 = (i10 & 4) != 0 ? c12542c.f44719c : false;
            if ((i10 & 8) != 0) {
                z10 = c12542c.f44720d;
            }
            boolean z14 = z10;
            if ((i10 & 16) != 0) {
                bool = c12542c.f44721e;
            }
            Boolean bool2 = bool;
            if ((i10 & 32) != 0) {
                z11 = c12542c.f44722f;
            }
            boolean z15 = z11;
            if ((i10 & 64) != 0) {
                z12 = c12542c.f44723g;
            }
            c12542c.getClass();
            C19981l.m26525g(items, "items");
            return new C12542c(items, c10164e2, z13, z14, bool2, z15, z12);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12542c)) {
                return false;
            }
            C12542c c12542c = (C12542c) obj;
            return C19981l.m26521c(this.f44717a, c12542c.f44717a) && C19981l.m26521c(this.f44718b, c12542c.f44718b) && this.f44719c == c12542c.f44719c && this.f44720d == c12542c.f44720d && C19981l.m26521c(this.f44721e, c12542c.f44721e) && this.f44722f == c12542c.f44722f && this.f44723g == c12542c.f44723g;
        }

        public final int hashCode() {
            int iHashCode = this.f44717a.hashCode() * 31;
            C10164e c10164e = this.f44718b;
            int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode + (c10164e == null ? 0 : c10164e.hashCode())) * 31, 31, this.f44719c), 31, this.f44720d);
            Boolean bool = this.f44721e;
            return Boolean.hashCode(this.f44723g) + C1364j.m2296b((iM2296b + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.f44722f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilyInfoUiState(items=");
            sb2.append(this.f44717a);
            sb2.append(", payment=");
            sb2.append(this.f44718b);
            sb2.append(", isLoading=");
            sb2.append(this.f44719c);
            sb2.append(", isRestrictedAccount=");
            sb2.append(this.f44720d);
            sb2.append(", skipCvvCheck=");
            sb2.append(this.f44721e);
            sb2.append(", canAddMember=");
            sb2.append(this.f44722f);
            sb2.append(", isOrganizer=");
            return C2501h.m3991b(sb2, this.f44723g, ")");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C12542c(List<? extends AbstractC12559a> list, C10164e c10164e, boolean z10, boolean z11, Boolean bool, boolean z12, boolean z13) {
            this.f44717a = list;
            this.f44718b = c10164e;
            this.f44719c = z10;
            this.f44720d = z11;
            this.f44721e = bool;
            this.f44722f = z12;
            this.f44723g = z13;
        }

        public /* synthetic */ C12542c(int i10) {
            this(C10085x.f36819a, null, true, true, null, false, false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$loadProfileImage$2", m24904f = "FamilyInfoViewModel.kt", m24905l = {C13449BR.isTrackActionVisible}, m24906m = "invokeSuspend")
    public static final class C12543d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44724a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f44725b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12543d(long j10, Continuation<? super C12543d> continuation) {
            super(2, continuation);
            this.f44725b = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12543d(this.f44725b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C12543d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            UserProfileImage profileImage;
            String url;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44724a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    long j10 = this.f44725b;
                    this.f44724a = 1;
                    obj = C25789q.m32202a(j10, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                UserProfile userProfile = (UserProfile) obj;
                if (userProfile == null || (profileImage = userProfile.getProfileImage()) == null || (url = profileImage.getUrl()) == null || url.length() <= 0) {
                    return null;
                }
                return url;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = FamilyInfoViewModel.TAG;
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel", m24904f = "FamilyInfoViewModel.kt", m24905l = {130}, m24906m = "onFamilyMemberDetails")
    public static final class C12544e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public FamilyInfoViewModel f44726a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f44727b;

        /* JADX INFO: renamed from: d */
        public int f44729d;

        public C12544e(Continuation<? super C12544e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f44727b = obj;
            this.f44729d |= Integer.MIN_VALUE;
            return FamilyInfoViewModel.this.onFamilyMemberDetails(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$requestMissingProfileImages$1", m24904f = "FamilyInfoViewModel.kt", m24905l = {C13449BR.isPreviewPlaying}, m24906m = "invokeSuspend")
    public static final class C12545f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public FamilyInfoViewModel f44730a;

        /* JADX INFO: renamed from: b */
        public Iterator f44731b;

        /* JADX INFO: renamed from: c */
        public long f44732c;

        /* JADX INFO: renamed from: d */
        public int f44733d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList f44734e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyInfoViewModel f44735f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12545f(ArrayList arrayList, FamilyInfoViewModel familyInfoViewModel, Continuation continuation) {
            super(2, continuation);
            this.f44734e = arrayList;
            this.f44735f = familyInfoViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12545f(this.f44734e, this.f44735f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12545f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002e  */
        /* JADX WARN: Code duplicated, block: B:13:0x0046 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0044 -> B:14:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0046
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r7.f44733d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                long r3 = r7.f44732c
                java.util.Iterator r1 = r7.f44731b
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r5 = r7.f44730a
                ai.C8541r.m11034b(r8)
                goto L47
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                ai.C8541r.m11034b(r8)
                java.util.ArrayList r8 = r7.f44734e
                java.util.Iterator r8 = r8.iterator()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r1 = r7.f44735f
                r5 = r1
                r1 = r8
            L28:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L5b
                java.lang.Object r8 = r1.next()
                java.lang.Number r8 = (java.lang.Number) r8
                long r3 = r8.longValue()
                r7.f44730a = r5
                r7.f44731b = r1
                r7.f44732c = r3
                r7.f44733d = r2
                java.lang.Object r8 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$loadProfileImage(r5, r3, r7)
                if (r8 != r0) goto L47
                return r0
            L47:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L28
                java.lang.Long r6 = new java.lang.Long
                r6.<init>(r3)
                java.util.Map r3 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$getProfileImages$p(r5)
                r3.put(r6, r8)
                com.apple.android.music.icloud2.model.FamilyInfoViewModel.access$rebuildItems(r5)
                goto L28
            L5b:
                kotlin.Unit r7 = kotlin.Unit.f64582a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.model.FamilyInfoViewModel.C12545f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyInfoViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C12542c(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        this.profileImages = new LinkedHashMap();
        this.requestedProfileImages = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16$lambda$14(InterfaceC21233l interfaceC21233l, AbstractC12559a abstractC12559a) {
        interfaceC21233l.invoke(abstractC12559a);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16$lambda$15(InterfaceC21233l interfaceC21233l, AbstractC12559a abstractC12559a) {
        interfaceC21233l.invoke(abstractC12559a);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadProfileImage(long j10, Continuation<? super String> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C12543d(j10, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rebuildItems() {
        C12542c value;
        Integer numValueOf;
        String string;
        String str;
        FamilyMemberDetailsResponse familyMemberDetailsResponse = this.latestResponse;
        if (familyMemberDetailsResponse == null) {
            return;
        }
        ICloudFamily family = familyMemberDetailsResponse.getFamily();
        long organizer = family != null ? family.getOrganizer() : 0L;
        long jM3864b = C2454F.m3864b();
        boolean zShouldSwapNameOrder = C0767v.m1394e().m26791a().shouldSwapNameOrder();
        Context applicationContext = getApplication().getApplicationContext();
        Iterable familyMembers = familyMemberDetailsResponse.getFamilyMembers();
        List<InvitationsFromFamily> list = C10085x.f36819a;
        if (familyMembers == null) {
            familyMembers = list;
        }
        Iterable<ICloudFamilyMember> iterable = familyMembers;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
        for (ICloudFamilyMember iCloudFamilyMember : iterable) {
            String strM14704a = C10162c.m14704a(iCloudFamilyMember, zShouldSwapNameOrder);
            long dsid = iCloudFamilyMember.getDsid();
            String strM3980a = iCloudFamilyMember.getDsid() == jM3864b ? C2495e.m3980a(strM14704a, " ", applicationContext.getString(R.string.familymember_is_me)) : strM14704a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            FamilyMemberDetailsResponse familyMemberDetailsResponse2 = familyMemberDetailsResponse;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            if (iCloudFamilyMember.getDsid() == organizer) {
                String string2 = contextM15193a.getString(R.string.settings_organizer);
                C19981l.m26524f(string2, "getString(...)");
                str = string2;
                organizer = organizer;
            } else {
                ICloudMemberType ageClassification = iCloudFamilyMember.getAgeClassification();
                int i10 = ageClassification == null ? -1 : C10162c.a.f37205a[ageClassification.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    string = contextM15193a.getString(R.string.child_subtext_age) + " " + iCloudFamilyMember.getAge();
                } else {
                    string = contextM15193a.getString(R.string.settings_familymember_adult);
                    C19981l.m26524f(string, "getString(...)");
                }
                str = string;
            }
            arrayList.add(new AbstractC12559a.b(dsid, strM3980a, str, C10162c.m14705b(strM14704a), this.profileImages.get(Long.valueOf(iCloudFamilyMember.getDsid())), iCloudFamilyMember));
            familyMemberDetailsResponse = familyMemberDetailsResponse2;
            organizer = organizer;
        }
        long j10 = organizer;
        List<InvitationsFromFamily> familyInvitations = familyMemberDetailsResponse.getFamilyInvitations();
        if (familyInvitations != null) {
            list = familyInvitations;
        }
        ArrayList arrayList2 = new ArrayList();
        for (InvitationsFromFamily invitationsFromFamily : list) {
            String email = invitationsFromFamily.getEmail();
            AbstractC12559a.c cVar = null;
            if (email != null) {
                ICloudMemberStatus membershipStatus = invitationsFromFamily.getMembershipStatus();
                switch (membershipStatus == null ? -1 : C10163d.f37206a[membershipStatus.ordinal()]) {
                    case 1:
                    case 2:
                        numValueOf = Integer.valueOf(R.string.invitation_status_sent);
                        break;
                    case 3:
                    case 4:
                        numValueOf = Integer.valueOf(R.string.invitation_status_declined);
                        break;
                    case 5:
                    case 6:
                        numValueOf = Integer.valueOf(R.string.invitation_status_expired);
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
                if (numValueOf != null) {
                    String string3 = applicationContext.getString(numValueOf.intValue());
                    C19981l.m26524f(string3, "getString(...)");
                    cVar = new AbstractC12559a.c(email, string3, C10162c.m14705b(email), invitationsFromFamily);
                }
            }
            if (cVar != null) {
                arrayList2.add(cVar);
            }
        }
        boolean z10 = j10 == jM3864b;
        boolean zResolveCanAddMember = resolveCanAddMember(z10);
        C10359b c10359bM565i = C0354c.m565i();
        c10359bM565i.addAll(arrayList);
        c10359bM565i.addAll(arrayList2);
        if (zResolveCanAddMember) {
            c10359bM565i.add(AbstractC12559a.a.f44795a);
        }
        C10359b c10359bM560d = C0354c.m560d(c10359bM565i);
        InterfaceC4871j0<C12542c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12542c.m16396a(value, c10359bM560d, null, false, null, zResolveCanAddMember, z10, 30)));
    }

    private final void requestMissingProfileImages() {
        FamilyMemberDetailsResponse familyMemberDetailsResponse = this.latestResponse;
        List<ICloudFamilyMember> familyMembers = familyMemberDetailsResponse != null ? familyMemberDetailsResponse.getFamilyMembers() : null;
        if (familyMembers == null) {
            familyMembers = C10085x.f36819a;
        }
        List<ICloudFamilyMember> list = familyMembers;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ICloudFamilyMember) it.next()).getDsid()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue != 0 && !this.requestedProfileImages.contains(Long.valueOf(jLongValue))) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.requestedProfileImages.addAll(arrayList2);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12545f(arrayList2, this, null), 3);
    }

    private final boolean resolveCanAddMember(boolean isOrganizer) {
        Objects.toString(this._state.getValue());
        if (!isOrganizer || !this.serverAllowsAddMember) {
            return false;
        }
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            return false;
        }
        C12542c value = this._state.getValue();
        return value.f44720d || value.f44721e != null;
    }

    public final List<AbstractC15100b> getPreferenceItems(List<? extends AbstractC12559a> items, InterfaceC21233l<? super AbstractC12559a.b, Unit> onMemberClick, InterfaceC21233l<? super AbstractC12559a.c, Unit> onPendingInviteClick, InterfaceC21222a<Unit> onAddMemberClick) {
        C19981l.m26525g(items, "items");
        C19981l.m26525g(onMemberClick, "onMemberClick");
        C19981l.m26525g(onPendingInviteClick, "onPendingInviteClick");
        InterfaceC21222a<Unit> onAddMemberClick2 = onAddMemberClick;
        C19981l.m26525g(onAddMemberClick2, "onAddMemberClick");
        ArrayList arrayList = new ArrayList();
        AbstractC15100b.b.C26191b c26191b = null;
        for (AbstractC12559a abstractC12559a : items) {
            if (abstractC12559a instanceof AbstractC12559a.b) {
                AbstractC12559a.b bVar = (AbstractC12559a.b) abstractC12559a;
                arrayList.add(new AbstractC15100b.b.a(bVar.f44797b, bVar.f44798c, bVar.f44799d, bVar.f44800e, null, new C10161b(onMemberClick, 0, (AbstractC12559a.b) abstractC12559a), 714));
            } else if (abstractC12559a instanceof AbstractC12559a.c) {
                AbstractC12559a.c cVar = (AbstractC12559a.c) abstractC12559a;
                arrayList.add(new AbstractC15100b.b.a(cVar.f44802a, cVar.f44803b, cVar.f44804c, null, null, new C0283F(onPendingInviteClick, 3, (AbstractC12559a.c) abstractC12559a), 714));
            } else {
                if (!C19981l.m26521c(abstractC12559a, AbstractC12559a.a.f44795a)) {
                    throw new C8537n();
                }
                String string = getApplication().getApplicationContext().getString(R.string.add_family_member);
                C19981l.m26524f(string, "getString(...)");
                c26191b = new AbstractC15100b.b.C26191b(string, null, false, null, null, onAddMemberClick2, C13449BR.topPadding);
            }
            onAddMemberClick2 = onAddMemberClick;
        }
        C10359b c10359bM565i = C0354c.m565i();
        if (!arrayList.isEmpty()) {
            c10359bM565i.add(new AbstractC15100b.a(null, arrayList, null, 59));
        }
        if (c26191b != null) {
            c10359bM565i.add(new AbstractC15100b.a(null, C0354c.m568l(c26191b), null, 59));
        }
        return C0354c.m560d(c10359bM565i);
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C12542c> getState() {
        return this.state;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object onFamilyMemberDetails(FamilyViewModel familyViewModel, FamilyMemberDetailsResponse familyMemberDetailsResponse, Continuation<? super AbstractC12541b> continuation) {
        C12544e c12544e;
        C12542c value;
        C12542c value2;
        C12542c value3;
        FamilyInfoViewModel familyInfoViewModel = this;
        if (continuation instanceof C12544e) {
            c12544e = (C12544e) continuation;
            int i10 = c12544e.f44729d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12544e.f44729d = i10 - Integer.MIN_VALUE;
            } else {
                c12544e = familyInfoViewModel.new C12544e(continuation);
            }
        } else {
            c12544e = familyInfoViewModel.new C12544e(continuation);
        }
        Object objM25681f = c12544e.f44727b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12544e.f44729d;
        Boolean bool = null;
        boolean zBooleanValue = true;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            if (!familyMemberDetailsResponse.isSuccess()) {
                familyMemberDetailsResponse.getStatus();
                InterfaceC4871j0<C12542c> interfaceC4871j0 = familyInfoViewModel._state;
                do {
                    value2 = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value2, C12542c.m16396a(value2, null, null, false, null, false, false, C13449BR.elapsedTimeFormatted)));
                return AbstractC12541b.c.f44716a;
            }
            if (!familyMemberDetailsResponse.isMemberOfFamily()) {
                InterfaceC4871j0<C12542c> interfaceC4871j1 = familyInfoViewModel._state;
                do {
                    value = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value, C12542c.m16396a(value, null, null, false, null, false, false, C13449BR.elapsedTimeFormatted)));
                return familyMemberDetailsResponse.getStatusMessage() == null ? AbstractC12541b.a.f44713a : new AbstractC12541b.b(familyMemberDetailsResponse.getTitle(), familyMemberDetailsResponse.getStatusMessage());
            }
            familyInfoViewModel.latestResponse = familyMemberDetailsResponse;
            familyInfoViewModel.serverAllowsAddMember = familyMemberDetailsResponse.isShowAddMemberButton();
            ICloudFamily family = familyMemberDetailsResponse.getFamily();
            familyViewModel.setOrganizerDsid(family != null ? new Long(family.getOrganizer()) : null);
            familyViewModel.setMaximumChildAge(familyMemberDetailsResponse.getMaximumChildAccountAge());
            C19388L0 c19388l0 = C19388L0.f62081a;
            c12544e.f44726a = familyInfoViewModel;
            c12544e.f44729d = 1;
            objM25681f = C19388L0.m25696a().m25681f(C19388L0.f62090j, c12544e);
            if (objM25681f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            familyInfoViewModel = c12544e.f44726a;
            C8541r.m11034b(objM25681f);
        }
        String str = (String) objM25681f;
        if (str != null) {
            if (str.equals("true")) {
                bool = Boolean.TRUE;
            } else if (str.equals("false")) {
                bool = Boolean.FALSE;
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        }
        boolean z10 = zBooleanValue;
        InterfaceC4871j0<C12542c> interfaceC4871j2 = familyInfoViewModel._state;
        do {
            value3 = interfaceC4871j2.getValue();
        } while (!interfaceC4871j2.compareAndSet(value3, C12542c.m16396a(value3, null, null, z10, null, false, false, 115)));
        familyInfoViewModel.rebuildItems();
        familyInfoViewModel.requestMissingProfileImages();
        return AbstractC12541b.c.f44716a;
    }

    public final void onSharedPaymentDetails(ITunesAccountPaymentInfoResponse payment) {
        C12542c value;
        C12542c c12542c;
        String creditCardImageUrl;
        String str;
        String cardDetails;
        C19981l.m26525g(payment, "payment");
        boolean zEqualsIgnoreCase = FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP.equalsIgnoreCase(payment.getVerificationType());
        InterfaceC4871j0<C12542c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c12542c = value;
            creditCardImageUrl = payment.getCreditCardImageUrl();
            str = null;
            if (creditCardImageUrl == null || C1708A.m2860Q(creditCardImageUrl)) {
                creditCardImageUrl = null;
            }
            cardDetails = payment.getCardDetails();
            if (cardDetails == null || C1708A.m2860Q(cardDetails)) {
                cardDetails = null;
            }
            String cardFooter = payment.getCardFooter();
            if (cardFooter != null && !C1708A.m2860Q(cardFooter)) {
                str = cardFooter;
            }
        } while (!interfaceC4871j0.compareAndSet(value, C12542c.m16396a(c12542c, null, new C10164e(creditCardImageUrl, cardDetails, str), false, Boolean.valueOf(zEqualsIgnoreCase), false, false, 109)));
        rebuildItems();
    }
}
