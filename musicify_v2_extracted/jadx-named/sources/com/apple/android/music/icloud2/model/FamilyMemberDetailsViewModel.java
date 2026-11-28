package com.apple.android.music.icloud2.model;

import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10085x;
import ci.C10359b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;
import com.apple.android.music.utils.C15495G;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p195J3.C2446B;
import p195J3.C2448C;
import p195J3.C2454F;
import p195J3.C2501h;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4894v;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5779P;
import p408Ta.C6395Y;
import p679hi.InterfaceC18961a;
import p712ja.C19374E0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 `2\u00020\u0001:\u0005abcdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\bJ\u001d\u00104\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J]\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006072\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0006092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060;¢\u0006\u0004\b>\u0010?R\u0017\u0010A\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020F0I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00160E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00160I8\u0006¢\u0006\f\n\u0004\bO\u0010K\u001a\u0004\bP\u0010MR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010QR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010^\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006f"}, m26487d2 = {"Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "rebuildRows", "()V", "", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "buildRows", "()Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;", "invitation", "buildInvitationRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "member", "buildMemberRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;", "organizerRows", "", "isSelf", "nonOrganizerRows", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/util/List;", "sharePurchasesRow", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "editable", "parentGuardianRow", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;", "leaveFamilyRow", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "response", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "onMemberUpdated", "(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "onActionComplete", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "Landroid/os/Bundle;", "arguments", "initialize", "(Landroid/os/Bundle;)V", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;", "toggle", "isChecked", "setToggle", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Z)V", "onRequestFailed", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;", "action", "performAction", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V", "rows", "Lkotlin/Function2;", "onToggle", "Lkotlin/Function1;", "onAction", "Lkotlin/Function0;", "onLearnMore", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;Loi/p;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_finished", "finished", "getFinished", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;", "", "organizerDsid", "J", "familyHasChild", "Z", "isRestrictedAccount", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "viewerClassification", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "pendingToggle", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;", "isOrganizer", "()Z", "Companion", "d", "e", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyMemberDetailsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "FamilyMemberDetailsViewModel";
    private final InterfaceC4871j0<Boolean> _finished;
    private final InterfaceC4871j0<C12548c> _state;
    private boolean familyHasChild;
    private final InterfaceC4899x0<Boolean> finished;
    private InvitationsFromFamily invitation;
    private boolean isRestrictedAccount;
    private ICloudFamilyMember member;
    private long organizerDsid;
    private EnumC12549d pendingToggle;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C12548c> state;
    private ICloudMemberType viewerClassification;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12547b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12547b[] $VALUES;
        public static final EnumC12547b LEAVE_FAMILY;
        public static final EnumC12547b REMOVE_FROM_FAMILY;
        public static final EnumC12547b REMOVE_INVITE;
        public static final EnumC12547b RESEND_INVITE;
        public static final EnumC12547b STOP_SHARING;

        static {
            EnumC12547b enumC12547b = new EnumC12547b("REMOVE_FROM_FAMILY", 0);
            REMOVE_FROM_FAMILY = enumC12547b;
            EnumC12547b enumC12547b2 = new EnumC12547b("STOP_SHARING", 1);
            STOP_SHARING = enumC12547b2;
            EnumC12547b enumC12547b3 = new EnumC12547b("LEAVE_FAMILY", 2);
            LEAVE_FAMILY = enumC12547b3;
            EnumC12547b enumC12547b4 = new EnumC12547b("REMOVE_INVITE", 3);
            REMOVE_INVITE = enumC12547b4;
            EnumC12547b enumC12547b5 = new EnumC12547b("RESEND_INVITE", 4);
            RESEND_INVITE = enumC12547b5;
            EnumC12547b[] enumC12547bArr = {enumC12547b, enumC12547b2, enumC12547b3, enumC12547b4, enumC12547b5};
            $VALUES = enumC12547bArr;
            $ENTRIES = C17167h0.m21477e(enumC12547bArr);
        }

        public EnumC12547b() {
            throw null;
        }

        public static EnumC12547b valueOf(String str) {
            return (EnumC12547b) Enum.valueOf(EnumC12547b.class, str);
        }

        public static EnumC12547b[] values() {
            return (EnumC12547b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12548c {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC12550e> f44736a;

        /* JADX INFO: renamed from: b */
        public final boolean f44737b;

        public C12548c() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C12548c m16399a(C12548c c12548c, List rows, boolean z10, int i10) {
            if ((i10 & 1) != 0) {
                rows = c12548c.f44736a;
            }
            if ((i10 & 2) != 0) {
                z10 = c12548c.f44737b;
            }
            c12548c.getClass();
            C19981l.m26525g(rows, "rows");
            return new C12548c(rows, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12548c)) {
                return false;
            }
            C12548c c12548c = (C12548c) obj;
            return C19981l.m26521c(this.f44736a, c12548c.f44736a) && this.f44737b == c12548c.f44737b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f44737b) + (this.f44736a.hashCode() * 31);
        }

        public final String toString() {
            return "MemberDetailsUiState(rows=" + this.f44736a + ", isLoading=" + this.f44737b + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C12548c(List<? extends AbstractC12550e> list, boolean z10) {
            this.f44736a = list;
            this.f44737b = z10;
        }

        public /* synthetic */ C12548c(int i10) {
            this(C10085x.f36819a, false);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12549d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12549d[] $VALUES;
        public static final EnumC12549d ASK_TO_BUY;
        public static final EnumC12549d PARENT_GUARDIAN;
        public static final EnumC12549d SHARE_PURCHASES;

        static {
            EnumC12549d enumC12549d = new EnumC12549d("SHARE_PURCHASES", 0);
            SHARE_PURCHASES = enumC12549d;
            EnumC12549d enumC12549d2 = new EnumC12549d("PARENT_GUARDIAN", 1);
            PARENT_GUARDIAN = enumC12549d2;
            EnumC12549d enumC12549d3 = new EnumC12549d("ASK_TO_BUY", 2);
            ASK_TO_BUY = enumC12549d3;
            EnumC12549d[] enumC12549dArr = {enumC12549d, enumC12549d2, enumC12549d3};
            $VALUES = enumC12549dArr;
            $ENTRIES = C17167h0.m21477e(enumC12549dArr);
        }

        public EnumC12549d() {
            throw null;
        }

        public static EnumC12549d valueOf(String str) {
            return (EnumC12549d) Enum.valueOf(EnumC12549d.class, str);
        }

        public static EnumC12549d[] values() {
            return (EnumC12549d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC12550e {

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC12550e {

            /* JADX INFO: renamed from: a */
            public final String f44744a;

            public c(String str) {
                this.f44744a = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && C19981l.m26521c(this.f44744a, ((c) obj).f44744a);
            }

            public final int hashCode() {
                return this.f44744a.hashCode();
            }

            public final String toString() {
                return C2446B.m3847a(new StringBuilder("LearnMore(text="), this.f44744a, ")");
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends AbstractC12550e {

            /* JADX INFO: renamed from: a */
            public final String f44745a;

            /* JADX INFO: renamed from: b */
            public final String f44746b;

            /* JADX INFO: renamed from: c */
            public final boolean f44747c;

            public d(String str, String str2, boolean z10) {
                this.f44745a = str;
                this.f44746b = str2;
                this.f44747c = z10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return C19981l.m26521c(this.f44745a, dVar.f44745a) && C19981l.m26521c(this.f44746b, dVar.f44746b) && this.f44747c == dVar.f44747c;
            }

            public final int hashCode() {
                int iHashCode = this.f44745a.hashCode() * 31;
                String str = this.f44746b;
                return Boolean.hashCode(this.f44747c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("ReadOnlyToggle(title=");
                sb2.append(this.f44745a);
                sb2.append(", description=");
                sb2.append(this.f44746b);
                sb2.append(", isOn=");
                return C2501h.m3991b(sb2, this.f44747c, ")");
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends AbstractC12550e {

            /* JADX INFO: renamed from: a */
            public final EnumC12549d f44748a;

            /* JADX INFO: renamed from: b */
            public final String f44749b;

            /* JADX INFO: renamed from: c */
            public final String f44750c;

            /* JADX INFO: renamed from: d */
            public final boolean f44751d;

            public e(EnumC12549d toggle, String str, String str2, boolean z10) {
                C19981l.m26525g(toggle, "toggle");
                this.f44748a = toggle;
                this.f44749b = str;
                this.f44750c = str2;
                this.f44751d = z10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return this.f44748a == eVar.f44748a && C19981l.m26521c(this.f44749b, eVar.f44749b) && C19981l.m26521c(this.f44750c, eVar.f44750c) && this.f44751d == eVar.f44751d;
            }

            public final int hashCode() {
                int iM3853a = C2448C.m3853a(this.f44748a.hashCode() * 31, 31, this.f44749b);
                String str = this.f44750c;
                return Boolean.hashCode(this.f44751d) + ((iM3853a + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                return "Toggle(toggle=" + this.f44748a + ", title=" + this.f44749b + ", description=" + this.f44750c + ", isChecked=" + this.f44751d + ")";
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC12550e {

            /* JADX INFO: renamed from: a */
            public final String f44742a;

            /* JADX INFO: renamed from: b */
            public final String f44743b;

            public b(String str) {
                this.f44742a = str;
                this.f44743b = null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return C19981l.m26521c(this.f44742a, bVar.f44742a) && C19981l.m26521c(this.f44743b, bVar.f44743b);
            }

            public final int hashCode() {
                int iHashCode = this.f44742a.hashCode() * 31;
                String str = this.f44743b;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("Info(title=");
                sb2.append(this.f44742a);
                sb2.append(", description=");
                return C2446B.m3847a(sb2, this.f44743b, ")");
            }

            public b(String str, String str2) {
                this.f44742a = str;
                this.f44743b = str2;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC12550e {

            /* JADX INFO: renamed from: a */
            public final String f44738a;

            /* JADX INFO: renamed from: b */
            public final EnumC12547b f44739b;

            /* JADX INFO: renamed from: c */
            public final boolean f44740c;

            /* JADX INFO: renamed from: d */
            public final boolean f44741d;

            public a(String str, EnumC12547b action, boolean z10, boolean z11) {
                C19981l.m26525g(action, "action");
                this.f44738a = str;
                this.f44739b = action;
                this.f44740c = z10;
                this.f44741d = z11;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return C19981l.m26521c(this.f44738a, aVar.f44738a) && this.f44739b == aVar.f44739b && this.f44740c == aVar.f44740c && this.f44741d == aVar.f44741d;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.f44741d) + C1364j.m2296b((this.f44739b.hashCode() + (this.f44738a.hashCode() * 31)) * 31, 31, this.f44740c);
            }

            public final String toString() {
                return "Action(title=" + this.f44738a + ", action=" + this.f44739b + ", isDestructive=" + this.f44740c + ", enabled=" + this.f44741d + ")";
            }

            public /* synthetic */ a(String str, EnumC12547b enumC12547b, int i10) {
                this(str, enumC12547b, (i10 & 4) == 0, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12551f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44752a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44753b;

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
            f44752a = iArr;
            int[] iArr2 = new int[EnumC12549d.values().length];
            try {
                iArr2[EnumC12549d.SHARE_PURCHASES.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC12549d.PARENT_GUARDIAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC12549d.ASK_TO_BUY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f44753b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$performAction$2", m24904f = "FamilyMemberDetailsViewModel.kt", m24905l = {479, 484, 492, 506}, m24906m = "invokeSuspend")
    public static final class C12552g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44754a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EnumC12547b f44755b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FamilyMemberDetailsViewModel f44756c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f44757d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44758a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilyViewModel f44759b;

            public a(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f44758a = familyMemberDetailsViewModel;
                this.f44759b = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f44758a.onActionComplete(this.f44759b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44760a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilyViewModel f44761b;

            public b(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f44760a = familyMemberDetailsViewModel;
                this.f44761b = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f44760a.onActionComplete(this.f44761b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44762a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilyViewModel f44763b;

            public c(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f44762a = familyMemberDetailsViewModel;
                this.f44763b = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f44762a.onActionComplete(this.f44763b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44764a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilyViewModel f44765b;

            public d(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f44764a = familyMemberDetailsViewModel;
                this.f44765b = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f44764a.onActionComplete(this.f44765b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$g$e */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class e {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f44766a;

            static {
                int[] iArr = new int[EnumC12547b.values().length];
                try {
                    iArr[EnumC12547b.REMOVE_FROM_FAMILY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC12547b.STOP_SHARING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC12547b.LEAVE_FAMILY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC12547b.REMOVE_INVITE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC12547b.RESEND_INVITE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f44766a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12552g(EnumC12547b enumC12547b, FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel, Continuation<? super C12552g> continuation) {
            super(2, continuation);
            this.f44755b = enumC12547b;
            this.f44756c = familyMemberDetailsViewModel;
            this.f44757d = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12552g(this.f44755b, this.f44756c, this.f44757d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12552g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
        
            if (r2.collect(r4, r18) == r1) goto L70;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object value3;
            Object value4;
            Object value5;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44754a;
            FamilyMemberDetailsViewModel familyMemberDetailsViewModel = this.f44756c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    int i11 = e.f44766a[this.f44755b.ordinal()];
                    FamilyViewModel familyViewModel = this.f44757d;
                    if (i11 == 1) {
                        ICloudFamilyMember iCloudFamilyMember = familyMemberDetailsViewModel.member;
                        Long l = iCloudFamilyMember != null ? new Long(iCloudFamilyMember.getDsid()) : null;
                        if (l == null) {
                            String unused = FamilyMemberDetailsViewModel.TAG;
                            Unit unit = Unit.f64582a;
                            InterfaceC4871j0 interfaceC4871j0 = familyMemberDetailsViewModel._state;
                            do {
                                value2 = interfaceC4871j0.getValue();
                            } while (!interfaceC4871j0.compareAndSet(value2, C12548c.m16399a((C12548c) value2, null, false, 1)));
                            return unit;
                        }
                        InterfaceC4864g<FamilyMemberDetailsResponse> interfaceC4864gRemoveMemberFromFamily = familyViewModel.removeMemberFromFamily(l.longValue());
                        a aVar = new a(familyMemberDetailsViewModel, familyViewModel);
                        this.f44754a = 1;
                    } else if (i11 == 2 || i11 == 3) {
                        InterfaceC4864g<LeaveFamilyResponse> interfaceC4864gLeaveFamily = familyViewModel.leaveFamily();
                        b bVar = new b(familyMemberDetailsViewModel, familyViewModel);
                        this.f44754a = 2;
                        if (interfaceC4864gLeaveFamily.collect(bVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else if (i11 == 4) {
                        InvitationsFromFamily invitationsFromFamily = familyMemberDetailsViewModel.invitation;
                        String email = invitationsFromFamily != null ? invitationsFromFamily.getEmail() : null;
                        if (email == null) {
                            String unused2 = FamilyMemberDetailsViewModel.TAG;
                            Unit unit2 = Unit.f64582a;
                            InterfaceC4871j0 interfaceC4871j1 = familyMemberDetailsViewModel._state;
                            do {
                                value3 = interfaceC4871j1.getValue();
                            } while (!interfaceC4871j1.compareAndSet(value3, C12548c.m16399a((C12548c) value3, null, false, 1)));
                            return unit2;
                        }
                        InterfaceC4864g<FamilyMemberDetailsResponse> interfaceC4864gCancelFamilyInvitation = familyViewModel.cancelFamilyInvitation(email);
                        c cVar = new c(familyMemberDetailsViewModel, familyViewModel);
                        this.f44754a = 3;
                        if (interfaceC4864gCancelFamilyInvitation.collect(cVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 5) {
                            throw new C8537n();
                        }
                        InvitationsFromFamily invitationsFromFamily2 = familyMemberDetailsViewModel.invitation;
                        String email2 = invitationsFromFamily2 != null ? invitationsFromFamily2.getEmail() : null;
                        if (email2 == null) {
                            String unused3 = FamilyMemberDetailsViewModel.TAG;
                            Unit unit3 = Unit.f64582a;
                            InterfaceC4871j0 interfaceC4871j2 = familyMemberDetailsViewModel._state;
                            do {
                                value4 = interfaceC4871j2.getValue();
                            } while (!interfaceC4871j2.compareAndSet(value4, C12548c.m16399a((C12548c) value4, null, false, 1)));
                            return unit3;
                        }
                        ICloudMemberStatus membershipStatus = invitationsFromFamily2.getMembershipStatus();
                        InterfaceC4864g interfaceC4864gSendInvitation$default = FamilyViewModel.sendInvitation$default(familyViewModel, email2, true, false, membershipStatus != null ? membershipStatus.name() : null, null, 20, null);
                        d dVar = new d(familyMemberDetailsViewModel, familyViewModel);
                        this.f44754a = 4;
                        if (interfaceC4864gSendInvitation$default.collect(dVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                } else {
                    if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                InterfaceC4871j0 interfaceC4871j3 = familyMemberDetailsViewModel._state;
                do {
                    value5 = interfaceC4871j3.getValue();
                } while (!interfaceC4871j3.compareAndSet(value5, C12548c.m16399a((C12548c) value5, null, false, 1)));
                return Unit.f64582a;
            } catch (Throwable th2) {
                InterfaceC4871j0 interfaceC4871j4 = familyMemberDetailsViewModel._state;
                do {
                    value = interfaceC4871j4.getValue();
                } while (!interfaceC4871j4.compareAndSet(value, C12548c.m16399a((C12548c) value, null, false, 1)));
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$setToggle$2", m24904f = "FamilyMemberDetailsViewModel.kt", m24905l = {401}, m24906m = "invokeSuspend")
    public static final class C12553h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44767a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44768b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ICloudFamilyMember f44769c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyMemberDetailsViewModel f44770d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$setToggle$2$1", m24904f = "FamilyMemberDetailsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44771a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44771a = familyMemberDetailsViewModel;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f44771a, continuation).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object value;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = this.f44771a._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C12548c.m16399a((C12548c) value, null, false, 1)));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyMemberDetailsViewModel f44772a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilyViewModel f44773b;

            public b(FamilyMemberDetailsViewModel familyMemberDetailsViewModel, FamilyViewModel familyViewModel) {
                this.f44772a = familyMemberDetailsViewModel;
                this.f44773b = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
                if (familyMemberDetailsResponse != null) {
                    this.f44772a.onMemberUpdated(familyMemberDetailsResponse, this.f44773b);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12553h(FamilyViewModel familyViewModel, ICloudFamilyMember iCloudFamilyMember, FamilyMemberDetailsViewModel familyMemberDetailsViewModel, Continuation<? super C12553h> continuation) {
            super(2, continuation);
            this.f44768b = familyViewModel;
            this.f44769c = iCloudFamilyMember;
            this.f44770d = familyMemberDetailsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12553h(this.f44768b, this.f44769c, this.f44770d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12553h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44767a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FamilyViewModel familyViewModel = this.f44768b;
                InterfaceC4864g<FamilyMemberDetailsResponse> interfaceC4864gUpdateFamilyMember = familyViewModel.updateFamilyMember(this.f44769c);
                FamilyMemberDetailsViewModel familyMemberDetailsViewModel = this.f44770d;
                C4894v c4894v = new C4894v(interfaceC4864gUpdateFamilyMember, new a(familyMemberDetailsViewModel, null));
                b bVar = new b(familyMemberDetailsViewModel, familyViewModel);
                this.f44767a = 1;
                if (c4894v.collect(bVar, this) == enumC18475a) {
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
    public FamilyMemberDetailsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C12548c(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(Boolean.FALSE);
        this._finished = c4901y0M7132a2;
        this.finished = C12947Q0.m16676f(c4901y0M7132a2);
    }

    private final List<AbstractC12550e> buildInvitationRows(InvitationsFromFamily invitation) {
        String string;
        Context applicationContext = getApplication().getApplicationContext();
        ICloudMemberStatus membershipStatus = invitation.getMembershipStatus();
        int i10 = membershipStatus == null ? -1 : C12551f.f44752a[membershipStatus.ordinal()];
        if (i10 == 1) {
            string = applicationContext.getString(R.string.family_invite_expired_details);
        } else if (i10 != 2) {
            string = i10 != 3 ? null : applicationContext.getString(R.string.family_invite_rejected_details, invitation.getEmail());
        } else {
            string = applicationContext.getString(R.string.family_invite_pending_details, invitation.getEmail());
        }
        C10359b c10359bM565i = C0354c.m565i();
        if (string != null) {
            c10359bM565i.add(new AbstractC12550e.b(string));
        }
        String string2 = applicationContext.getString(R.string.family_resend_invitation);
        C19981l.m26524f(string2, "getString(...)");
        c10359bM565i.add(new AbstractC12550e.a(string2, EnumC12547b.RESEND_INVITE, 12));
        String string3 = applicationContext.getString(R.string.family_remove_pending_member_from_family);
        C19981l.m26524f(string3, "getString(...)");
        c10359bM565i.add(new AbstractC12550e.a(string3, EnumC12547b.REMOVE_INVITE, 8));
        return C0354c.m560d(c10359bM565i);
    }

    private final List<AbstractC12550e> buildMemberRows(ICloudFamilyMember member) {
        AbstractC12550e abstractC12550eLeaveFamilyRow;
        Context applicationContext = getApplication().getApplicationContext();
        boolean z10 = member.getDsid() == C2454F.m3864b();
        C10359b c10359bM565i = C0354c.m565i();
        String string = applicationContext.getString(R.string.title_family_purchases);
        C19981l.m26524f(string, "getString(...)");
        c10359bM565i.add(new AbstractC12550e.b(string, applicationContext.getString(R.string.description_family_purchases)));
        String appleId = member.getAppleId();
        if (appleId != null) {
            c10359bM565i.add(new AbstractC12550e.b(appleId));
        }
        if (isOrganizer()) {
            c10359bM565i.addAll(organizerRows(member));
        } else {
            c10359bM565i.addAll(nonOrganizerRows(member, z10));
        }
        if (member.getAgeClassification() != ICloudMemberType.CHILD && (abstractC12550eLeaveFamilyRow = leaveFamilyRow(member, z10)) != null) {
            c10359bM565i.add(abstractC12550eLeaveFamilyRow);
        }
        return C0354c.m560d(c10359bM565i);
    }

    private final List<AbstractC12550e> buildRows() {
        InvitationsFromFamily invitationsFromFamily = this.invitation;
        if (invitationsFromFamily != null) {
            return buildInvitationRows(invitationsFromFamily);
        }
        ICloudFamilyMember iCloudFamilyMember = this.member;
        return iCloudFamilyMember == null ? C10085x.f36819a : buildMemberRows(iCloudFamilyMember);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$23$lambda$21(InterfaceC21237p interfaceC21237p, AbstractC12550e abstractC12550e, boolean z10) {
        interfaceC21237p.invoke(((AbstractC12550e.e) abstractC12550e).f44748a, Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$23$lambda$22(InterfaceC21233l interfaceC21233l, AbstractC12550e abstractC12550e) {
        interfaceC21233l.invoke(((AbstractC12550e.a) abstractC12550e).f44739b);
        return Unit.f64582a;
    }

    private final boolean isOrganizer() {
        return C2454F.m3864b() == this.organizerDsid;
    }

    private final AbstractC12550e leaveFamilyRow(ICloudFamilyMember member, boolean isSelf) {
        Context applicationContext = getApplication().getApplicationContext();
        if (isOrganizer() && member.getDsid() == this.organizerDsid) {
            String string = applicationContext.getString(R.string.family_stop_sharing);
            C19981l.m26524f(string, "getString(...)");
            return new AbstractC12550e.a(string, EnumC12547b.STOP_SHARING, true, !this.familyHasChild);
        }
        int i10 = 8;
        if (isOrganizer()) {
            String string2 = applicationContext.getString(R.string.family_remove_from_family);
            C19981l.m26524f(string2, "getString(...)");
            return new AbstractC12550e.a(string2, EnumC12547b.REMOVE_FROM_FAMILY, i10);
        }
        if (!isSelf) {
            return null;
        }
        String string3 = applicationContext.getString(R.string.family_leave_family);
        C19981l.m26524f(string3, "getString(...)");
        return new AbstractC12550e.a(string3, EnumC12547b.LEAVE_FAMILY, i10);
    }

    private final List<AbstractC12550e> nonOrganizerRows(ICloudFamilyMember member, boolean isSelf) {
        AbstractC12550e abstractC12550eSharePurchasesRow;
        AbstractC12550e abstractC12550eSharePurchasesRow2;
        Context applicationContext = getApplication().getApplicationContext();
        C10359b c10359bM565i = C0354c.m565i();
        ICloudMemberType ageClassification = member.getAgeClassification();
        ICloudMemberType iCloudMemberType = ICloudMemberType.ADULT;
        if (ageClassification != iCloudMemberType) {
            if (isSelf && (abstractC12550eSharePurchasesRow = sharePurchasesRow(member)) != null) {
                c10359bM565i.add(abstractC12550eSharePurchasesRow);
            }
            if (this.viewerClassification != iCloudMemberType && !isSelf) {
                String string = applicationContext.getString(R.string.title_family_ask_to_buy);
                C19981l.m26524f(string, "getString(...)");
                c10359bM565i.add(new AbstractC12550e.d(string, applicationContext.getString(R.string.description_family_ask_to_buy), member.getHasAskToBuyEnabled()));
            }
        } else if (this.viewerClassification != iCloudMemberType) {
            c10359bM565i.add(parentGuardianRow(member, false));
        } else if (member.getDsid() != this.organizerDsid) {
            if (isSelf && (abstractC12550eSharePurchasesRow2 = sharePurchasesRow(member)) != null) {
                c10359bM565i.add(abstractC12550eSharePurchasesRow2);
            }
            c10359bM565i.add(parentGuardianRow(member, false));
        }
        return C0354c.m560d(c10359bM565i);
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

    private final List<AbstractC12550e> organizerRows(ICloudFamilyMember member) {
        Context applicationContext = getApplication().getApplicationContext();
        C10359b c10359bM565i = C0354c.m565i();
        if (member.getDsid() == this.organizerDsid) {
            AbstractC12550e abstractC12550eSharePurchasesRow = sharePurchasesRow(member);
            if (abstractC12550eSharePurchasesRow != null) {
                c10359bM565i.add(abstractC12550eSharePurchasesRow);
            }
        } else if (member.getAgeClassification() == ICloudMemberType.ADULT) {
            c10359bM565i.add(parentGuardianRow(member, true));
        } else {
            EnumC12549d enumC12549d = EnumC12549d.ASK_TO_BUY;
            String string = applicationContext.getString(R.string.title_family_ask_to_buy);
            C19981l.m26524f(string, "getString(...)");
            c10359bM565i.add(new AbstractC12550e.e(enumC12549d, string, applicationContext.getString(R.string.description_family_ask_to_buy), member.getHasAskToBuyEnabled()));
            if (member.getAgeClassification() == ICloudMemberType.CHILD) {
                String string2 = applicationContext.getString(R.string.cannot_remove_child_from_family);
                C19981l.m26524f(string2, "getString(...)");
                c10359bM565i.add(new AbstractC12550e.c(string2));
            }
        }
        return C0354c.m560d(c10359bM565i);
    }

    private final AbstractC12550e parentGuardianRow(ICloudFamilyMember member, boolean editable) {
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.title_family_parent_guardian);
        C19981l.m26524f(string, "getString(...)");
        String firstName = member.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String string2 = applicationContext.getString(R.string.description_family_parent_guardian, firstName);
        C19981l.m26524f(string2, "getString(...)");
        return editable ? new AbstractC12550e.e(EnumC12549d.PARENT_GUARDIAN, string, string2, member.getHasParentalPrivileges()) : new AbstractC12550e.d(string, string2, member.getHasParentalPrivileges());
    }

    private final void rebuildRows() {
        C12548c value;
        InterfaceC4871j0<C12548c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12548c.m16399a(value, buildRows(), false, 2)));
    }

    private final AbstractC12550e sharePurchasesRow(ICloudFamilyMember member) {
        if (this.isRestrictedAccount) {
            return null;
        }
        EnumC12549d enumC12549d = EnumC12549d.SHARE_PURCHASES;
        String string = getApplication().getApplicationContext().getString(R.string.family_share_my_purhases);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC12550e.e(enumC12549d, string, null, member.getHasSharePurchasesEnabled());
    }

    public final InterfaceC4899x0<Boolean> getFinished() {
        return this.finished;
    }

    public final List<AbstractC15100b> getPreferenceItems(List<? extends AbstractC12550e> rows, InterfaceC21237p<? super EnumC12549d, ? super Boolean, Unit> onToggle, InterfaceC21233l<? super EnumC12547b, Unit> onAction, InterfaceC21222a<Unit> onLearnMore) {
        C19981l.m26525g(rows, "rows");
        C19981l.m26525g(onToggle, "onToggle");
        C19981l.m26525g(onAction, "onAction");
        InterfaceC21222a<Unit> onLearnMore2 = onLearnMore;
        C19981l.m26525g(onLearnMore2, "onLearnMore");
        Context applicationContext = getApplication().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC12550e abstractC12550e : rows) {
            if (abstractC12550e instanceof AbstractC12550e.b) {
                AbstractC12550e.b bVar = (AbstractC12550e.b) abstractC12550e;
                arrayList.add(new AbstractC15100b.b.C26191b(bVar.f44742a, bVar.f44743b, false, null, null, null, 1018));
            } else if (abstractC12550e instanceof AbstractC12550e.e) {
                AbstractC12550e.e eVar = (AbstractC12550e.e) abstractC12550e;
                arrayList.add(new AbstractC15100b.b.e(eVar.f44751d, eVar.f44749b, eVar.f44750c, false, new C5779P(onToggle, (AbstractC12550e.e) abstractC12550e), 8));
            } else if (abstractC12550e instanceof AbstractC12550e.d) {
                AbstractC12550e.d dVar = (AbstractC12550e.d) abstractC12550e;
                arrayList.add(new AbstractC15100b.b.C26191b(dVar.f44745a, dVar.f44746b, false, applicationContext.getString(dVar.f44747c ? R.string.family_settings_switch_on : R.string.family_settings_switch_off), null, null, 1002));
            } else if (abstractC12550e instanceof AbstractC12550e.a) {
                AbstractC12550e.a aVar = (AbstractC12550e.a) abstractC12550e;
                arrayList2.add(new AbstractC15100b.b.C26191b(aVar.f44738a, null, aVar.f44741d, null, null, new C6395Y(onAction, 1, (AbstractC12550e.a) abstractC12550e), C13449BR.tileUrl));
            } else {
                if (!(abstractC12550e instanceof AbstractC12550e.c)) {
                    throw new C8537n();
                }
                arrayList.add(new AbstractC15100b.b.C26191b(((AbstractC12550e.c) abstractC12550e).f44744a, null, false, null, null, onLearnMore2, C13449BR.topPadding));
            }
            onLearnMore2 = onLearnMore;
        }
        C10359b c10359bM565i = C0354c.m565i();
        if (!arrayList.isEmpty()) {
            c10359bM565i.add(new AbstractC15100b.a(null, arrayList, null, 59));
        }
        if (!arrayList2.isEmpty()) {
            c10359bM565i.add(new AbstractC15100b.a(null, arrayList2, null, 59));
        }
        return C0354c.m560d(c10359bM565i);
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C12548c> getState() {
        return this.state;
    }

    public final void initialize(Bundle arguments) {
        Object objM11033a;
        if (arguments == null) {
            return;
        }
        this.organizerDsid = arguments.getLong("key_icloud_is_family_organizer_dsid", 0L);
        this.familyHasChild = arguments.getBoolean("intent_key_family_has_u13", false);
        this.isRestrictedAccount = arguments.getBoolean(C15495G.f52485d, false);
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
                    objM11033a = ICloudMemberType.valueOf(string);
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                C8540q.m11032a(objM11033a);
                iCloudMemberType = (ICloudMemberType) (objM11033a instanceof C8540q.a ? null : objM11033a);
            }
        }
        this.viewerClassification = iCloudMemberType;
        rebuildRows();
    }

    public final void onRequestFailed() {
        ICloudFamilyMember iCloudFamilyMemberCopy;
        C12548c value;
        C12548c value2;
        EnumC12549d enumC12549d = this.pendingToggle;
        if (enumC12549d == null) {
            InterfaceC4871j0<C12548c> interfaceC4871j0 = this._state;
            do {
                value2 = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value2, C12548c.m16399a(value2, null, false, 1)));
            return;
        }
        this.pendingToggle = null;
        ICloudFamilyMember iCloudFamilyMember = this.member;
        if (iCloudFamilyMember == null) {
            return;
        }
        int i10 = C12551f.f44753b[enumC12549d.ordinal()];
        if (i10 == 1) {
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : !iCloudFamilyMember.getHasSharePurchasesEnabled(), (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else if (i10 == 2) {
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : !iCloudFamilyMember.getHasParentalPrivileges(), (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : !iCloudFamilyMember.getHasAskToBuyEnabled(), (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        }
        this.member = iCloudFamilyMemberCopy;
        InterfaceC4871j0<C12548c> interfaceC4871j1 = this._state;
        do {
            value = interfaceC4871j1.getValue();
        } while (!interfaceC4871j1.compareAndSet(value, C12548c.m16399a(value, null, false, 1)));
        rebuildRows();
    }

    public final void performAction(FamilyViewModel familyViewModel, EnumC12547b action) {
        C12548c value;
        C19981l.m26525g(familyViewModel, "familyViewModel");
        C19981l.m26525g(action, "action");
        if (this._state.getValue().f44737b) {
            return;
        }
        InterfaceC4871j0<C12548c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12548c.m16399a(value, null, true, 1)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12552g(action, this, familyViewModel, null), 3);
    }

    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void setToggle(FamilyViewModel familyViewModel, EnumC12549d toggle, boolean isChecked) {
        ?? r10;
        ICloudFamilyMember iCloudFamilyMemberCopy;
        C12548c value;
        C19981l.m26525g(familyViewModel, "familyViewModel");
        C19981l.m26525g(toggle, "toggle");
        ICloudFamilyMember iCloudFamilyMember = this.member;
        if (iCloudFamilyMember == null) {
            return;
        }
        int i10 = C12551f.f44753b[toggle.ordinal()];
        if (i10 == 1) {
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : isChecked, (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else if (i10 == 2) {
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : isChecked, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : false, (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            r10 = 1;
            iCloudFamilyMemberCopy = iCloudFamilyMember.copy((31743 & 1) != 0 ? iCloudFamilyMember.ageClassification : null, (31743 & 2) != 0 ? iCloudFamilyMember.appleId : null, (31743 & 4) != 0 ? iCloudFamilyMember.appleIdForPurchases : null, (31743 & 8) != 0 ? iCloudFamilyMember.dsid : 0L, (31743 & 16) != 0 ? iCloudFamilyMember.dsidForPurchases : null, (31743 & 32) != 0 ? iCloudFamilyMember.familyId : null, (31743 & 64) != 0 ? iCloudFamilyMember.firstName : null, (31743 & 128) != 0 ? iCloudFamilyMember.lastName : null, (31743 & 256) != 0 ? iCloudFamilyMember.originalInvitationEmail : null, (31743 & 512) != 0 ? iCloudFamilyMember.hasParentalPrivileges : false, (31743 & 1024) != 0 ? iCloudFamilyMember.hasAskToBuyEnabled : isChecked, (31743 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? iCloudFamilyMember.hasShareMyLocationEnabled : false, (31743 & 4096) != 0 ? iCloudFamilyMember.hasSharePurchasesEnabled : false, (31743 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? iCloudFamilyMember.age : 0, (31743 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? iCloudFamilyMember.shareMyLocationEnabledFamilyMembers : null);
        }
        this.member = iCloudFamilyMemberCopy;
        this.pendingToggle = toggle;
        InterfaceC4871j0<C12548c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12548c.m16399a(value, null, r10, r10)));
        rebuildRows();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12553h(familyViewModel, iCloudFamilyMemberCopy, this, null), 3);
    }
}
