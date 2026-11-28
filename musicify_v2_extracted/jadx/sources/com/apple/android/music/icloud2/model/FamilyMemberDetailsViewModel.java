package com.apple.android.music.icloud2.model;

import F9.j;
import J3.B;
import J3.C;
import J3.C1340h;
import J3.F;
import Nj.C1699g;
import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.P;
import Ta.Y;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.x;
import p150gi.i;
import p202ja.E0;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 `2\u00020\u0001:\u0005abcdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\bJ\u001d\u00104\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J]\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006072\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0006092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060;¢\u0006\u0004\b>\u0010?R\u0017\u0010A\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020F0I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00160E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00160I8\u0006¢\u0006\f\n\u0004\bO\u0010K\u001a\u0004\bP\u0010MR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010QR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010^\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006f"}, d2 = {"Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "rebuildRows", "()V", "", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "buildRows", "()Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;", "invitation", "buildInvitationRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "member", "buildMemberRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;", "organizerRows", "", "isSelf", "nonOrganizerRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/util/List;", "sharePurchasesRow", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "editable", "parentGuardianRow", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "leaveFamilyRow", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "response", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "onMemberUpdated", "(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "onActionComplete", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "Landroid/os/Bundle;", "arguments", "initialize", "(Landroid/os/Bundle;)V", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;", "toggle", "isChecked", "setToggle", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Z)V", "onRequestFailed", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;", "action", "performAction", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V", "rows", "Lkotlin/Function2;", "onToggle", "Lkotlin/Function1;", "onAction", "Lkotlin/Function0;", "onLearnMore", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;Loi/p;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_finished", "finished", "getFinished", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;", "", "organizerDsid", "J", "familyHasChild", "Z", "isRestrictedAccount", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "viewerClassification", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "pendingToggle", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;", "isOrganizer", "()Z", "Companion", "d", "e", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyMemberDetailsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilyMemberDetailsViewModel";
    private final j0<Boolean> _finished;
    private final j0<c> _state;
    private boolean familyHasChild;
    private final x0<Boolean> finished;
    private InvitationsFromFamily invitation;
    private boolean isRestrictedAccount;
    private ICloudFamilyMember member;
    private long organizerDsid;
    private d pendingToggle;
    private final E0 settingsManager;
    private final x0<c> state;
    private ICloudMemberType viewerClassification;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b LEAVE_FAMILY;
        public static final b REMOVE_FROM_FAMILY;
        public static final b REMOVE_INVITE;
        public static final b RESEND_INVITE;
        public static final b STOP_SHARING;

        static {
            b bVar = new b("REMOVE_FROM_FAMILY", 0);
            REMOVE_FROM_FAMILY = bVar;
            b bVar2 = new b("STOP_SHARING", 1);
            STOP_SHARING = bVar2;
            b bVar3 = new b("LEAVE_FAMILY", 2);
            LEAVE_FAMILY = bVar3;
            b bVar4 = new b("REMOVE_INVITE", 3);
            REMOVE_INVITE = bVar4;
            b bVar5 = new b("RESEND_INVITE", 4);
            RESEND_INVITE = bVar5;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<e> f43518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f43519b;

        public c() {
            this(0);
        }

        public static c a(c cVar, List rows, boolean z10, int i10) {
            if ((i10 & 1) != 0) {
                rows = cVar.f43518a;
            }
            if ((i10 & 2) != 0) {
                z10 = cVar.f43519b;
            }
            cVar.getClass();
            l.g(rows, "rows");
            return new c(rows, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f43518a, cVar.f43518a) && this.f43519b == cVar.f43519b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f43519b) + (this.f43518a.hashCode() * 31);
        }

        public final String toString() {
            return "MemberDetailsUiState(rows=" + this.f43518a + ", isLoading=" + this.f43519b + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends e> list, boolean z10) {
            this.f43518a = list;
            this.f43519b = z10;
        }

        public /* synthetic */ c(int i10) {
            this(x.f36258a, false);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d ASK_TO_BUY;
        public static final d PARENT_GUARDIAN;
        public static final d SHARE_PURCHASES;

        static {
            d dVar = new d("SHARE_PURCHASES", 0);
            SHARE_PURCHASES = dVar;
            d dVar2 = new d("PARENT_GUARDIAN", 1);
            PARENT_GUARDIAN = dVar2;
            d dVar3 = new d("ASK_TO_BUY", 2);
            ASK_TO_BUY = dVar3;
            d[] dVarArr = {dVar, dVar2, dVar3};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43526a;

            public c(String str) {
                this.f43526a = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && l.c(this.f43526a, ((c) obj).f43526a);
            }

            public final int hashCode() {
                return this.f43526a.hashCode();
            }

            public final String toString() {
                return B.a(new StringBuilder("LearnMore(text="), this.f43526a, ")");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43527a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f43528b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f43529c;

            public d(String str, String str2, boolean z10) {
                this.f43527a = str;
                this.f43528b = str2;
                this.f43529c = z10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return l.c(this.f43527a, dVar.f43527a) && l.c(this.f43528b, dVar.f43528b) && this.f43529c == dVar.f43529c;
            }

            public final int hashCode() {
                int iHashCode = this.f43527a.hashCode() * 31;
                String str = this.f43528b;
                return Boolean.hashCode(this.f43529c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ReadOnlyToggle(title=");
                sb2.append(this.f43527a);
                sb2.append(", description=");
                sb2.append(this.f43528b);
                sb2.append(", isOn=");
                return C1340h.b(sb2, this.f43529c, ")");
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0523e extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f43530a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f43531b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f43532c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f43533d;

            public C0523e(d toggle, String str, String str2, boolean z10) {
                l.g(toggle, "toggle");
                this.f43530a = toggle;
                this.f43531b = str;
                this.f43532c = str2;
                this.f43533d = z10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0523e)) {
                    return false;
                }
                C0523e c0523e = (C0523e) obj;
                return this.f43530a == c0523e.f43530a && l.c(this.f43531b, c0523e.f43531b) && l.c(this.f43532c, c0523e.f43532c) && this.f43533d == c0523e.f43533d;
            }

            public final int hashCode() {
                int iA = C.a(this.f43530a.hashCode() * 31, 31, this.f43531b);
                String str = this.f43532c;
                return Boolean.hashCode(this.f43533d) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                return "Toggle(toggle=" + this.f43530a + ", title=" + this.f43531b + ", description=" + this.f43532c + ", isChecked=" + this.f43533d + ")";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43524a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f43525b;

            public b(String str) {
                this.f43524a = str;
                this.f43525b = null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return l.c(this.f43524a, bVar.f43524a) && l.c(this.f43525b, bVar.f43525b);
            }

            public final int hashCode() {
                int iHashCode = this.f43524a.hashCode() * 31;
                String str = this.f43525b;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("Info(title=");
                sb2.append(this.f43524a);
                sb2.append(", description=");
                return B.a(sb2, this.f43525b, ")");
            }

            public b(String str, String str2) {
                this.f43524a = str;
                this.f43525b = str2;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f43520a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final b f43521b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f43522c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f43523d;

            public a(String str, b action, boolean z10, boolean z11) {
                l.g(action, "action");
                this.f43520a = str;
                this.f43521b = action;
                this.f43522c = z10;
                this.f43523d = z11;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return l.c(this.f43520a, aVar.f43520a) && this.f43521b == aVar.f43521b && this.f43522c == aVar.f43522c && this.f43523d == aVar.f43523d;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.f43523d) + j.b((this.f43521b.hashCode() + (this.f43520a.hashCode() * 31)) * 31, 31, this.f43522c);
            }

            public final String toString() {
                return "Action(title=" + this.f43520a + ", action=" + this.f43521b + ", isDestructive=" + this.f43522c + ", enabled=" + this.f43523d + ")";
            }

            public /* synthetic */ a(String str, b bVar, int i10) {
                this(str, bVar, (i10 & 4) == 0, true);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43535b;

        static {
            int[] iArr = new int[ICloudMemberStatus.values().length];
            try {
                iArr[ICloudMemberStatus.INVITE_EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ICloudMemberStatus.INVITE_SENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ICloudMemberStatus.INVITE_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43534a = iArr;
            int[] iArr2 = new int[d.values().length];
            try {
                iArr2[d.SHARE_PURCHASES.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[d.PARENT_GUARDIAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[d.ASK_TO_BUY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f43535b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$performAction$2", f = "FamilyMemberDetailsViewModel.kt", l = {479, 484, 492, 506}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f43537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FamilyMemberDetailsViewModel f43538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43539d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43540a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f43541b;

            public a(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f43540a = familyMemberDetailsViewModel;
                this.f43541b = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f43540a.onActionComplete(this.f43541b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43542a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f43543b;

            public b(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f43542a = familyMemberDetailsViewModel;
                this.f43543b = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f43542a.onActionComplete(this.f43543b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43544a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f43545b;

            public c(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f43544a = familyMemberDetailsViewModel;
                this.f43545b = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f43544a.onActionComplete(this.f43545b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43546a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f43547b;

            public d(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f43546a = familyMemberDetailsViewModel;
                this.f43547b = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f43546a.onActionComplete(this.f43547b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f43548a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.REMOVE_FROM_FAMILY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.STOP_SHARING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.LEAVE_FAMILY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.REMOVE_INVITE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.RESEND_INVITE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f43548a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar, FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f43537b = bVar;
            this.f43538c = familyMemberDetailsViewModel;
            this.f43539d = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f43537b, this.f43538c, this.f43539d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
        
            if (r2.collect(r4, r18) == r1) goto L70;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 345
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$setToggle$2", f = "FamilyMemberDetailsViewModel.kt", l = {401}, m = "invokeSuspend")
    public static final class h extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyMember f43551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyMemberDetailsViewModel f43552d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$setToggle$2$1", f = "FamilyMemberDetailsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43553a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f43553a = familyMemberDetailsViewModel;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f43553a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                j0 j0Var = this.f43553a._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, c.a((c) value, null, false, 1)));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyMemberDetailsViewModel f43554a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f43555b;

            public b(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f43554a = familyMemberDetailsViewModel;
                this.f43555b = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
                if (familyMemberDetailsResponse != null) {
                    this.f43554a.onMemberUpdated(familyMemberDetailsResponse, this.f43555b);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FamilyViewModel familyViewModel, ICloudFamilyMember iCloudFamilyMember, FamilyMemberDetailsViewModel familyMemberDetailsViewModel, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f43550b = familyViewModel;
            this.f43551c = iCloudFamilyMember;
            this.f43552d = familyMemberDetailsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f43550b, this.f43551c, this.f43552d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43549a;
            if (i10 == 0) {
                r.b(obj);
                FamilyViewModel familyViewModel = this.f43550b;
                InterfaceC1832g<FamilyMemberDetailsResponse> interfaceC1832gUpdateFamilyMember = familyViewModel.updateFamilyMember(this.f43551c);
                FamilyMemberDetailsViewModel familyMemberDetailsViewModel = this.f43552d;
                C1846v c1846v = new C1846v(interfaceC1832gUpdateFamilyMember, new a(familyMemberDetailsViewModel, null));
                b bVar = new b(familyMemberDetailsViewModel, familyViewModel);
                this.f43549a = 1;
                if (c1846v.collect(bVar, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyMemberDetailsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(new c(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(Boolean.FALSE);
        this._finished = y0VarA2;
        this.finished = Q0.f(y0VarA2);
    }

    private final List<e> buildInvitationRows(InvitationsFromFamily invitation) {
        String string;
        Context applicationContext = getApplication().getApplicationContext();
        ICloudMemberStatus membershipStatus = invitation.getMembershipStatus();
        int i10 = membershipStatus == null ? -1 : f.f43534a[membershipStatus.ordinal()];
        if (i10 == 1) {
            string = applicationContext.getString(R.string.family_invite_expired_details);
        } else if (i10 != 2) {
            string = i10 != 3 ? null : applicationContext.getString(R.string.family_invite_rejected_details, invitation.getEmail());
        } else {
            string = applicationContext.getString(R.string.family_invite_pending_details, invitation.getEmail());
        }
        p064ci.b bVarI = Bd.c.i();
        if (string != null) {
            bVarI.add(new e.b(string));
        }
        String string2 = applicationContext.getString(R.string.family_resend_invitation);
        l.f(string2, "getString(...)");
        bVarI.add(new e.a(string2, b.RESEND_INVITE, 12));
        String string3 = applicationContext.getString(R.string.family_remove_pending_member_from_family);
        l.f(string3, "getString(...)");
        bVarI.add(new e.a(string3, b.REMOVE_INVITE, 8));
        return Bd.c.d(bVarI);
    }

    private final List<e> buildMemberRows(ICloudFamilyMember member) {
        e eVarLeaveFamilyRow;
        Context applicationContext = getApplication().getApplicationContext();
        boolean z10 = member.getDsid() == F.b();
        p064ci.b bVarI = Bd.c.i();
        String string = applicationContext.getString(R.string.title_family_purchases);
        l.f(string, "getString(...)");
        bVarI.add(new e.b(string, applicationContext.getString(R.string.description_family_purchases)));
        String appleId = member.getAppleId();
        if (appleId != null) {
            bVarI.add(new e.b(appleId));
        }
        if (isOrganizer()) {
            bVarI.addAll(organizerRows(member));
        } else {
            bVarI.addAll(nonOrganizerRows(member, z10));
        }
        if (member.getAgeClassification() != ICloudMemberType.CHILD && (eVarLeaveFamilyRow = leaveFamilyRow(member, z10)) != null) {
            bVarI.add(eVarLeaveFamilyRow);
        }
        return Bd.c.d(bVarI);
    }

    private final List<e> buildRows() {
        InvitationsFromFamily invitationsFromFamily = this.invitation;
        if (invitationsFromFamily != null) {
            return buildInvitationRows(invitationsFromFamily);
        }
        ICloudFamilyMember iCloudFamilyMember = this.member;
        return iCloudFamilyMember == null ? x.f36258a : buildMemberRows(iCloudFamilyMember);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$23$lambda$21(p pVar, e eVar, boolean z10) {
        pVar.invoke(((e.C0523e) eVar).f43530a, Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$23$lambda$22(p308oi.l lVar, e eVar) {
        lVar.invoke(((e.a) eVar).f43521b);
        return Unit.f62964a;
    }

    private final boolean isOrganizer() {
        return F.b() == this.organizerDsid;
    }

    private final e leaveFamilyRow(ICloudFamilyMember member, boolean isSelf) {
        Context applicationContext = getApplication().getApplicationContext();
        if (isOrganizer() && member.getDsid() == this.organizerDsid) {
            String string = applicationContext.getString(R.string.family_stop_sharing);
            l.f(string, "getString(...)");
            return new e.a(string, b.STOP_SHARING, true, !this.familyHasChild);
        }
        int i10 = 8;
        if (isOrganizer()) {
            String string2 = applicationContext.getString(R.string.family_remove_from_family);
            l.f(string2, "getString(...)");
            return new e.a(string2, b.REMOVE_FROM_FAMILY, i10);
        }
        if (!isSelf) {
            return null;
        }
        String string3 = applicationContext.getString(R.string.family_leave_family);
        l.f(string3, "getString(...)");
        return new e.a(string3, b.LEAVE_FAMILY, i10);
    }

    private final List<e> nonOrganizerRows(ICloudFamilyMember member, boolean isSelf) {
        e eVarSharePurchasesRow;
        e eVarSharePurchasesRow2;
        Context applicationContext = getApplication().getApplicationContext();
        p064ci.b bVarI = Bd.c.i();
        ICloudMemberType ageClassification = member.getAgeClassification();
        ICloudMemberType iCloudMemberType = ICloudMemberType.ADULT;
        if (ageClassification != iCloudMemberType) {
            if (isSelf && (eVarSharePurchasesRow = sharePurchasesRow(member)) != null) {
                bVarI.add(eVarSharePurchasesRow);
            }
            if (this.viewerClassification != iCloudMemberType && !isSelf) {
                String string = applicationContext.getString(R.string.title_family_ask_to_buy);
                l.f(string, "getString(...)");
                bVarI.add(new e.d(string, applicationContext.getString(R.string.description_family_ask_to_buy), member.getHasAskToBuyEnabled()));
            }
        } else if (this.viewerClassification != iCloudMemberType) {
            bVarI.add(parentGuardianRow(member, false));
        } else if (member.getDsid() != this.organizerDsid) {
            if (isSelf && (eVarSharePurchasesRow2 = sharePurchasesRow(member)) != null) {
                bVarI.add(eVarSharePurchasesRow2);
            }
            bVarI.add(parentGuardianRow(member, false));
        }
        return Bd.c.d(bVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onActionComplete(FamilyViewModel familyViewModel) {
        familyViewModel.refreshFamilyMemberDetails();
        this._finished.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMemberUpdated(FamilyMemberDetailsResponse response, FamilyViewModel familyViewModel) {
        ICloudFamilyMember iCloudFamilyMember = null;
        Object obj = null;
        this.pendingToggle = null;
        List<ICloudFamilyMember> familyMembers = response.getFamilyMembers();
        if (familyMembers != null) {
            for (Object obj2 : familyMembers) {
                ICloudFamilyMember iCloudFamilyMember2 = (ICloudFamilyMember) obj2;
                ICloudFamilyMember iCloudFamilyMember3 = this.member;
                if (iCloudFamilyMember3 != null && iCloudFamilyMember2.getDsid() == iCloudFamilyMember3.getDsid()) {
                    obj = obj2;
                    break;
                }
            }
            iCloudFamilyMember = (ICloudFamilyMember) obj;
        }
        if (iCloudFamilyMember == null) {
            this._finished.setValue(Boolean.TRUE);
            return;
        }
        this.member = iCloudFamilyMember;
        rebuildRows();
        familyViewModel.refreshFamilyMemberDetails();
    }

    private final List<e> organizerRows(ICloudFamilyMember member) {
        Context applicationContext = getApplication().getApplicationContext();
        p064ci.b bVarI = Bd.c.i();
        if (member.getDsid() == this.organizerDsid) {
            e eVarSharePurchasesRow = sharePurchasesRow(member);
            if (eVarSharePurchasesRow != null) {
                bVarI.add(eVarSharePurchasesRow);
            }
        } else if (member.getAgeClassification() == ICloudMemberType.ADULT) {
            bVarI.add(parentGuardianRow(member, true));
        } else {
            d dVar = d.ASK_TO_BUY;
            String string = applicationContext.getString(R.string.title_family_ask_to_buy);
            l.f(string, "getString(...)");
            bVarI.add(new e.C0523e(dVar, string, applicationContext.getString(R.string.description_family_ask_to_buy), member.getHasAskToBuyEnabled()));
            if (member.getAgeClassification() == ICloudMemberType.CHILD) {
                String string2 = applicationContext.getString(R.string.cannot_remove_child_from_family);
                l.f(string2, "getString(...)");
                bVarI.add(new e.c(string2));
            }
        }
        return Bd.c.d(bVarI);
    }

    private final e parentGuardianRow(ICloudFamilyMember member, boolean editable) {
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.title_family_parent_guardian);
        l.f(string, "getString(...)");
        String firstName = member.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String string2 = applicationContext.getString(R.string.description_family_parent_guardian, firstName);
        l.f(string2, "getString(...)");
        return editable ? new e.C0523e(d.PARENT_GUARDIAN, string, string2, member.getHasParentalPrivileges()) : new e.d(string, string2, member.getHasParentalPrivileges());
    }

    private final void rebuildRows() {
        c value;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, buildRows(), false, 2)));
    }

    private final e sharePurchasesRow(ICloudFamilyMember member) {
        if (this.isRestrictedAccount) {
            return null;
        }
        d dVar = d.SHARE_PURCHASES;
        String string = getApplication().getApplicationContext().getString(R.string.family_share_my_purhases);
        l.f(string, "getString(...)");
        return new e.C0523e(dVar, string, null, member.getHasSharePurchasesEnabled());
    }

    public final x0<Boolean> getFinished() {
        return this.finished;
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(List<? extends e> rows, p<? super d, ? super Boolean, Unit> onToggle, p308oi.l<? super b, Unit> onAction, p308oi.a<Unit> onLearnMore) {
        l.g(rows, "rows");
        l.g(onToggle, "onToggle");
        l.g(onAction, "onAction");
        p308oi.a<Unit> onLearnMore2 = onLearnMore;
        l.g(onLearnMore2, "onLearnMore");
        Context applicationContext = getApplication().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (e eVar : rows) {
            if (eVar instanceof e.b) {
                e.b bVar = (e.b) eVar;
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(bVar.f43524a, bVar.f43525b, false, null, null, null, 1018));
            } else if (eVar instanceof e.C0523e) {
                e.C0523e c0523e = (e.C0523e) eVar;
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(c0523e.f43533d, c0523e.f43531b, c0523e.f43532c, false, new P(onToggle, (e.C0523e) eVar), 8));
            } else if (eVar instanceof e.d) {
                e.d dVar = (e.d) eVar;
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(dVar.f43527a, dVar.f43528b, false, applicationContext.getString(dVar.f43529c ? R.string.family_settings_switch_on : R.string.family_settings_switch_off), null, null, 1002));
            } else if (eVar instanceof e.a) {
                e.a aVar = (e.a) eVar;
                arrayList2.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(aVar.f43520a, null, aVar.f43523d, null, null, new Y(onAction, 1, (e.a) eVar), BR.tileUrl));
            } else {
                if (!(eVar instanceof e.c)) {
                    throw new n();
                }
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(((e.c) eVar).f43526a, null, false, null, null, onLearnMore2, BR.topPadding));
            }
            onLearnMore2 = onLearnMore;
        }
        p064ci.b bVarI = Bd.c.i();
        if (!arrayList.isEmpty()) {
            bVarI.add(new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
        }
        if (!arrayList2.isEmpty()) {
            bVarI.add(new com.apple.android.music.settings2.model.b.a(null, arrayList2, null, 59));
        }
        return Bd.c.d(bVarI);
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<c> getState() {
        return this.state;
    }

    public final void initialize(Bundle arguments) {
        Object objA;
        if (arguments == null) {
            return;
        }
        this.organizerDsid = arguments.getLong("key_icloud_is_family_organizer_dsid", 0L);
        this.familyHasChild = arguments.getBoolean("intent_key_family_has_u13", false);
        this.isRestrictedAccount = arguments.getBoolean(com.apple.android.music.utils.G.f51107d, false);
        Serializable serializable = arguments.getSerializable("key_family_member_details");
        ICloudMemberType iCloudMemberType = null;
        iCloudMemberType = null;
        this.member = serializable instanceof ICloudFamilyMember ? (ICloudFamilyMember) serializable : null;
        Serializable serializable2 = arguments.getSerializable("key_family_pending_member_details");
        this.invitation = serializable2 instanceof InvitationsFromFamily ? (InvitationsFromFamily) serializable2 : null;
        String string = arguments.getString("key_intent_viewing_member_ageclassififcation");
        if (string != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                try {
                    objA = ICloudMemberType.valueOf(string);
                } catch (Throwable th2) {
                    objA = r.a(th2);
                }
                p020ai.q.a(objA);
                iCloudMemberType = (ICloudMemberType) (objA instanceof ai.q.a ? null : objA);
            }
        }
        this.viewerClassification = iCloudMemberType;
        rebuildRows();
    }

    public final void onRequestFailed() {
        ICloudFamilyMember iCloudFamilyMemberCopy;
        c value;
        c value2;
        d dVar = this.pendingToggle;
        if (dVar == null) {
            j0<c> j0Var = this._state;
            do {
                value2 = j0Var.getValue();
            } while (!j0Var.compareAndSet(value2, c.a(value2, null, false, 1)));
            return;
        }
        this.pendingToggle = null;
        ICloudFamilyMember iCloudFamilyMember = this.member;
        if (iCloudFamilyMember == null) {
            return;
        }
        int i10 = f.f43535b[dVar.ordinal()];
        if (i10 == 1) {
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : !iCloudFamilyMember.getHasSharePurchasesEnabled(), (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else if (i10 == 2) {
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : !iCloudFamilyMember.getHasParentalPrivileges(), (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else {
            if (i10 != 3) {
                throw new n();
            }
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : !iCloudFamilyMember.getHasAskToBuyEnabled(), (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        }
        this.member = iCloudFamilyMemberCopy;
        j0<c> j0Var2 = this._state;
        do {
            value = j0Var2.getValue();
        } while (!j0Var2.compareAndSet(value, c.a(value, null, false, 1)));
        rebuildRows();
    }

    public final void performAction(FamilyViewModel familyViewModel, b action) {
        c value;
        l.g(familyViewModel, "familyViewModel");
        l.g(action, "action");
        if (this._state.getValue().f43519b) {
            return;
        }
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, null, true, 1)));
        C1699g.c(c0.a(this), null, null, new g(action, this, familyViewModel, null), 3);
    }

    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void setToggle(FamilyViewModel familyViewModel, d toggle, boolean isChecked) {
        ?? r10;
        ICloudFamilyMember iCloudFamilyMemberCopy;
        c value;
        l.g(familyViewModel, "familyViewModel");
        l.g(toggle, "toggle");
        ICloudFamilyMember iCloudFamilyMember = this.member;
        if (iCloudFamilyMember == null) {
            return;
        }
        int i10 = f.f43535b[toggle.ordinal()];
        if (i10 == 1) {
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : isChecked, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else if (i10 == 2) {
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : isChecked, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else {
            if (i10 != 3) {
                throw new n();
            }
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : isChecked, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        }
        this.member = iCloudFamilyMemberCopy;
        this.pendingToggle = toggle;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, null, r10, r10)));
        rebuildRows();
        C1699g.c(c0.a(this), null, null, new h(familyViewModel, iCloudFamilyMemberCopy, this, null), 3);
    }
}
