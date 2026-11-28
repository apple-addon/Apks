package com.apple.android.music.icloud2.model;

import D1.v;
import F9.j;
import Gj.A;
import J3.B;
import J3.C1334e;
import J3.C1340h;
import J3.F;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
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
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.x;
import p150gi.i;
import p202ja.E0;
import p202ja.L0;
import p308oi.p;
import p516zb.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\b\u0007\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJW\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&¢\u0006\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "rebuildItems", "()V", "", "isOrganizer", "resolveCanAddMember", "(Z)Z", "requestMissingProfileImages", "", AccountProperties.DSID, "", "loadProfileImage", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "response", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;", "onFamilyMemberDetails", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "payment", "onSharedPaymentDetails", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V", "", "Lcom/apple/android/music/icloud2/model/a;", "items", "Lkotlin/Function1;", "Lcom/apple/android/music/icloud2/model/a$b;", "onMemberClick", "Lcom/apple/android/music/icloud2/model/a$c;", "onPendingInviteClick", "Lkotlin/Function0;", "onAddMemberClick", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "latestResponse", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "serverAllowsAddMember", "Z", "", "profileImages", "Ljava/util/Map;", "", "requestedProfileImages", "Ljava/util/Set;", "Companion", "c", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInfoViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilyInfoViewModel";
    private final j0<c> _state;
    private FamilyMemberDetailsResponse latestResponse;
    private final Map<Long, String> profileImages;
    private final Set<Long> requestedProfileImages;
    private boolean serverAllowsAddMember;
    private final E0 settingsManager;
    private final x0<c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f43495a = new a();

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

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0522b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43496a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f43497b;

            public C0522b(String str, String str2) {
                this.f43496a = str;
                this.f43497b = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0522b)) {
                    return false;
                }
                C0522b c0522b = (C0522b) obj;
                return l.c(this.f43496a, c0522b.f43496a) && l.c(this.f43497b, c0522b.f43497b);
            }

            public final int hashCode() {
                String str = this.f43496a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f43497b;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ShowMessage(title=");
                sb2.append(this.f43496a);
                sb2.append(", message=");
                return B.a(sb2, this.f43497b, ")");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f43498a = new c();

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<a> f43499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p055c9.e f43500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f43501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f43502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Boolean f43503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f43504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f43505g;

        public c() {
            this(0);
        }

        public static c a(c cVar, p064ci.b bVar, p055c9.e eVar, boolean z10, Boolean bool, boolean z11, boolean z12, int i10) {
            List<a> list = bVar;
            if ((i10 & 1) != 0) {
                list = cVar.f43499a;
            }
            List<a> items = list;
            if ((i10 & 2) != 0) {
                eVar = cVar.f43500b;
            }
            p055c9.e eVar2 = eVar;
            boolean z13 = (i10 & 4) != 0 ? cVar.f43501c : false;
            if ((i10 & 8) != 0) {
                z10 = cVar.f43502d;
            }
            boolean z14 = z10;
            if ((i10 & 16) != 0) {
                bool = cVar.f43503e;
            }
            Boolean bool2 = bool;
            if ((i10 & 32) != 0) {
                z11 = cVar.f43504f;
            }
            boolean z15 = z11;
            if ((i10 & 64) != 0) {
                z12 = cVar.f43505g;
            }
            cVar.getClass();
            l.g(items, "items");
            return new c(items, eVar2, z13, z14, bool2, z15, z12);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f43499a, cVar.f43499a) && l.c(this.f43500b, cVar.f43500b) && this.f43501c == cVar.f43501c && this.f43502d == cVar.f43502d && l.c(this.f43503e, cVar.f43503e) && this.f43504f == cVar.f43504f && this.f43505g == cVar.f43505g;
        }

        public final int hashCode() {
            int iHashCode = this.f43499a.hashCode() * 31;
            p055c9.e eVar = this.f43500b;
            int iB = j.b(j.b((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f43501c), 31, this.f43502d);
            Boolean bool = this.f43503e;
            return Boolean.hashCode(this.f43505g) + j.b((iB + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.f43504f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilyInfoUiState(items=");
            sb2.append(this.f43499a);
            sb2.append(", payment=");
            sb2.append(this.f43500b);
            sb2.append(", isLoading=");
            sb2.append(this.f43501c);
            sb2.append(", isRestrictedAccount=");
            sb2.append(this.f43502d);
            sb2.append(", skipCvvCheck=");
            sb2.append(this.f43503e);
            sb2.append(", canAddMember=");
            sb2.append(this.f43504f);
            sb2.append(", isOrganizer=");
            return C1340h.b(sb2, this.f43505g, ")");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends a> list, p055c9.e eVar, boolean z10, boolean z11, Boolean bool, boolean z12, boolean z13) {
            this.f43499a = list;
            this.f43500b = eVar;
            this.f43501c = z10;
            this.f43502d = z11;
            this.f43503e = bool;
            this.f43504f = z12;
            this.f43505g = z13;
        }

        public /* synthetic */ c(int i10) {
            this(x.f36258a, null, true, true, null, false, false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$loadProfileImage$2", f = "FamilyInfoViewModel.kt", l = {BR.isTrackActionVisible}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f43507b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43507b = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f43507b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            UserProfileImage profileImage;
            String url;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43506a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    long j10 = this.f43507b;
                    this.f43506a = 1;
                    obj = q.a(j10, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel", f = "FamilyInfoViewModel.kt", l = {130}, m = "onFamilyMemberDetails")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FamilyInfoViewModel f43508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f43509b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43511d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f43509b = obj;
            this.f43511d |= Integer.MIN_VALUE;
            return FamilyInfoViewModel.this.onFamilyMemberDetails(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$requestMissingProfileImages$1", f = "FamilyInfoViewModel.kt", l = {BR.isPreviewPlaying}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FamilyInfoViewModel f43512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator f43513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f43514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43515d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ArrayList f43516e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyInfoViewModel f43517f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ArrayList arrayList, FamilyInfoViewModel familyInfoViewModel, Continuation continuation) {
            super(2, continuation);
            this.f43516e = arrayList;
            this.f43517f = familyInfoViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f43516e, this.f43517f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f43515d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                long r3 = r7.f43514c
                java.util.Iterator r1 = r7.f43513b
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r5 = r7.f43512a
                p020ai.r.b(r8)
                goto L47
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                java.util.ArrayList r8 = r7.f43516e
                java.util.Iterator r8 = r8.iterator()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r1 = r7.f43517f
                r5 = r1
                r1 = r8
            L28:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L5b
                java.lang.Object r8 = r1.next()
                java.lang.Number r8 = (java.lang.Number) r8
                long r3 = r8.longValue()
                r7.f43512a = r5
                r7.f43513b = r1
                r7.f43514c = r3
                r7.f43515d = r2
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
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.model.FamilyInfoViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyInfoViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(new c(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        this.profileImages = new LinkedHashMap();
        this.requestedProfileImages = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16$lambda$14(p308oi.l lVar, a aVar) {
        lVar.invoke(aVar);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16$lambda$15(p308oi.l lVar, a aVar) {
        lVar.invoke(aVar);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadProfileImage(long j10, Continuation<? super String> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new d(j10, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rebuildItems() {
        c value;
        Integer numValueOf;
        String string;
        String str;
        FamilyMemberDetailsResponse familyMemberDetailsResponse = this.latestResponse;
        if (familyMemberDetailsResponse == null) {
            return;
        }
        ICloudFamily family = familyMemberDetailsResponse.getFamily();
        long organizer = family != null ? family.getOrganizer() : 0L;
        long jB = F.b();
        boolean zShouldSwapNameOrder = v.e().a().shouldSwapNameOrder();
        Context applicationContext = getApplication().getApplicationContext();
        Iterable familyMembers = familyMemberDetailsResponse.getFamilyMembers();
        List<InvitationsFromFamily> list = x.f36258a;
        if (familyMembers == null) {
            familyMembers = list;
        }
        Iterable<ICloudFamilyMember> iterable = familyMembers;
        ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
        for (ICloudFamilyMember iCloudFamilyMember : iterable) {
            String strA = p055c9.c.a(iCloudFamilyMember, zShouldSwapNameOrder);
            long dsid = iCloudFamilyMember.getDsid();
            String strA2 = iCloudFamilyMember.getDsid() == jB ? C1334e.a(strA, " ", applicationContext.getString(R.string.familymember_is_me)) : strA;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            FamilyMemberDetailsResponse familyMemberDetailsResponse2 = familyMemberDetailsResponse;
            Context contextA = AppleMusicApplication.a.a();
            if (iCloudFamilyMember.getDsid() == organizer) {
                String string2 = contextA.getString(R.string.settings_organizer);
                l.f(string2, "getString(...)");
                str = string2;
                organizer = organizer;
            } else {
                ICloudMemberType ageClassification = iCloudFamilyMember.getAgeClassification();
                int i10 = ageClassification == null ? -1 : c9.c.a.f36634a[ageClassification.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    string = contextA.getString(R.string.child_subtext_age) + " " + iCloudFamilyMember.getAge();
                } else {
                    string = contextA.getString(R.string.settings_familymember_adult);
                    l.f(string, "getString(...)");
                }
                str = string;
            }
            arrayList.add(new a.b(dsid, strA2, str, p055c9.c.b(strA), this.profileImages.get(Long.valueOf(iCloudFamilyMember.getDsid())), iCloudFamilyMember));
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
            a.c cVar = null;
            if (email != null) {
                ICloudMemberStatus membershipStatus = invitationsFromFamily.getMembershipStatus();
                switch (membershipStatus == null ? -1 : p055c9.d.f36635a[membershipStatus.ordinal()]) {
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
                    l.f(string3, "getString(...)");
                    cVar = new a.c(email, string3, p055c9.c.b(email), invitationsFromFamily);
                }
            }
            if (cVar != null) {
                arrayList2.add(cVar);
            }
        }
        boolean z10 = j10 == jB;
        boolean zResolveCanAddMember = resolveCanAddMember(z10);
        p064ci.b bVarI = Bd.c.i();
        bVarI.addAll(arrayList);
        bVarI.addAll(arrayList2);
        if (zResolveCanAddMember) {
            bVarI.add(a.C0525a.f43577a);
        }
        p064ci.b bVarD = Bd.c.d(bVarI);
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, bVarD, null, false, null, zResolveCanAddMember, z10, 30)));
    }

    private final void requestMissingProfileImages() {
        FamilyMemberDetailsResponse familyMemberDetailsResponse = this.latestResponse;
        List<ICloudFamilyMember> familyMembers = familyMemberDetailsResponse != null ? familyMemberDetailsResponse.getFamilyMembers() : null;
        if (familyMembers == null) {
            familyMembers = x.f36258a;
        }
        List<ICloudFamilyMember> list = familyMembers;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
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
        C1699g.c(c0.a(this), null, null, new f(arrayList2, this, null), 3);
    }

    private final boolean resolveCanAddMember(boolean isOrganizer) {
        Objects.toString(this._state.getValue());
        if (!isOrganizer || !this.serverAllowsAddMember) {
            return false;
        }
        Qb.a.f15781a.getClass();
        if (!Qb.a.j()) {
            return false;
        }
        c value = this._state.getValue();
        return value.f43502d || value.f43503e != null;
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(List<? extends a> items, p308oi.l<? super a.b, Unit> onMemberClick, p308oi.l<? super a.c, Unit> onPendingInviteClick, p308oi.a<Unit> onAddMemberClick) {
        l.g(items, "items");
        l.g(onMemberClick, "onMemberClick");
        l.g(onPendingInviteClick, "onPendingInviteClick");
        p308oi.a<Unit> onAddMemberClick2 = onAddMemberClick;
        l.g(onAddMemberClick2, "onAddMemberClick");
        ArrayList arrayList = new ArrayList();
        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b = null;
        for (a aVar : items) {
            if (aVar instanceof a.b) {
                a.b bVar = (a.b) aVar;
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.a(bVar.f43579b, bVar.f43580c, bVar.f43581d, bVar.f43582e, null, new p055c9.b(onMemberClick, 0, (a.b) aVar), 714));
            } else if (aVar instanceof a.c) {
                a.c cVar = (a.c) aVar;
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.a(cVar.f43584a, cVar.f43585b, cVar.f43586c, null, null, new Ba.F(onPendingInviteClick, 3, (a.c) aVar), 714));
            } else {
                if (!l.c(aVar, a.C0525a.f43577a)) {
                    throw new n();
                }
                String string = getApplication().getApplicationContext().getString(R.string.add_family_member);
                l.f(string, "getString(...)");
                c0602b = new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string, null, false, null, null, onAddMemberClick2, BR.topPadding);
            }
            onAddMemberClick2 = onAddMemberClick;
        }
        p064ci.b bVarI = Bd.c.i();
        if (!arrayList.isEmpty()) {
            bVarI.add(new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
        }
        if (c0602b != null) {
            bVarI.add(new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(c0602b), null, 59));
        }
        return Bd.c.d(bVarI);
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<c> getState() {
        return this.state;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object onFamilyMemberDetails(FamilyViewModel familyViewModel, FamilyMemberDetailsResponse familyMemberDetailsResponse, Continuation<? super b> continuation) {
        e eVar;
        c value;
        c value2;
        c value3;
        FamilyInfoViewModel familyInfoViewModel = this;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f43511d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f43511d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = familyInfoViewModel.new e(continuation);
            }
        } else {
            eVar = familyInfoViewModel.new e(continuation);
        }
        Object objF = eVar.f43509b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f43511d;
        Boolean bool = null;
        boolean zBooleanValue = true;
        if (i11 == 0) {
            r.b(objF);
            if (!familyMemberDetailsResponse.isSuccess()) {
                familyMemberDetailsResponse.getStatus();
                j0<c> j0Var = familyInfoViewModel._state;
                do {
                    value2 = j0Var.getValue();
                } while (!j0Var.compareAndSet(value2, c.a(value2, null, null, false, null, false, false, BR.elapsedTimeFormatted)));
                return b.c.f43498a;
            }
            if (!familyMemberDetailsResponse.isMemberOfFamily()) {
                j0<c> j0Var2 = familyInfoViewModel._state;
                do {
                    value = j0Var2.getValue();
                } while (!j0Var2.compareAndSet(value, c.a(value, null, null, false, null, false, false, BR.elapsedTimeFormatted)));
                return familyMemberDetailsResponse.getStatusMessage() == null ? b.a.f43495a : new b.C0522b(familyMemberDetailsResponse.getTitle(), familyMemberDetailsResponse.getStatusMessage());
            }
            familyInfoViewModel.latestResponse = familyMemberDetailsResponse;
            familyInfoViewModel.serverAllowsAddMember = familyMemberDetailsResponse.isShowAddMemberButton();
            ICloudFamily family = familyMemberDetailsResponse.getFamily();
            familyViewModel.setOrganizerDsid(family != null ? new Long(family.getOrganizer()) : null);
            familyViewModel.setMaximumChildAge(familyMemberDetailsResponse.getMaximumChildAccountAge());
            L0 l10 = L0.f60507a;
            eVar.f43508a = familyInfoViewModel;
            eVar.f43511d = 1;
            objF = L0.a().f(L0.f60516j, eVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            familyInfoViewModel = eVar.f43508a;
            r.b(objF);
        }
        String str = (String) objF;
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
        j0<c> j0Var3 = familyInfoViewModel._state;
        do {
            value3 = j0Var3.getValue();
        } while (!j0Var3.compareAndSet(value3, c.a(value3, null, null, z10, null, false, false, 115)));
        familyInfoViewModel.rebuildItems();
        familyInfoViewModel.requestMissingProfileImages();
        return b.c.f43498a;
    }

    public final void onSharedPaymentDetails(ITunesAccountPaymentInfoResponse payment) {
        c value;
        c cVar;
        String creditCardImageUrl;
        String str;
        String cardDetails;
        l.g(payment, "payment");
        boolean zEqualsIgnoreCase = FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP.equalsIgnoreCase(payment.getVerificationType());
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
            cVar = value;
            creditCardImageUrl = payment.getCreditCardImageUrl();
            str = null;
            if (creditCardImageUrl == null || A.Q(creditCardImageUrl)) {
                creditCardImageUrl = null;
            }
            cardDetails = payment.getCardDetails();
            if (cardDetails == null || A.Q(cardDetails)) {
                cardDetails = null;
            }
            String cardFooter = payment.getCardFooter();
            if (cardFooter != null && !A.Q(cardFooter)) {
                str = cardFooter;
            }
        } while (!j0Var.compareAndSet(value, c.a(cVar, null, new p055c9.e(creditCardImageUrl, cardDetails, str), false, Boolean.valueOf(zEqualsIgnoreCase), false, false, 109)));
        rebuildItems();
    }
}
