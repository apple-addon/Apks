package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "", "pings", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "sidebarSendsInfo", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getPings", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSidebarSendsInfo", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SignOutStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Object> pings;

    @SerializedName("sidebar-sends-info")
    private final String sidebarSendsInfo;
    private final Integer status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "toSignOutStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SignOutStatus toSignOutStatus(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(c23313f.f77956b)), (Class<Object>) SignOutStatus.class);
            C19981l.m26524f(objFromJson, "fromJson(...)");
            return (SignOutStatus) objFromJson;
        }

        private Companion() {
        }
    }

    public SignOutStatus() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignOutStatus copy$default(SignOutStatus signOutStatus, List list, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = signOutStatus.pings;
        }
        if ((i10 & 2) != 0) {
            num = signOutStatus.status;
        }
        if ((i10 & 4) != 0) {
            str = signOutStatus.sidebarSendsInfo;
        }
        return signOutStatus.copy(list, num, str);
    }

    public final List<Object> component1() {
        return this.pings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSidebarSendsInfo() {
        return this.sidebarSendsInfo;
    }

    public final SignOutStatus copy(List<? extends Object> pings, Integer status, String sidebarSendsInfo) {
        return new SignOutStatus(pings, status, sidebarSendsInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignOutStatus)) {
            return false;
        }
        SignOutStatus signOutStatus = (SignOutStatus) other;
        return C19981l.m26521c(this.pings, signOutStatus.pings) && C19981l.m26521c(this.status, signOutStatus.status) && C19981l.m26521c(this.sidebarSendsInfo, signOutStatus.sidebarSendsInfo);
    }

    public final List<Object> getPings() {
        return this.pings;
    }

    public final String getSidebarSendsInfo() {
        return this.sidebarSendsInfo;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<Object> list = this.pings;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.sidebarSendsInfo;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        List<Object> list = this.pings;
        Integer num = this.status;
        String str = this.sidebarSendsInfo;
        StringBuilder sb2 = new StringBuilder("SignOutStatus(pings=");
        sb2.append(list);
        sb2.append(", status=");
        sb2.append(num);
        sb2.append(", sidebarSendsInfo=");
        return C2446B.m3847a(sb2, str, ")");
    }

    public SignOutStatus(List<? extends Object> list, Integer num, String str) {
        this.pings = list;
        this.status = num;
        this.sidebarSendsInfo = str;
    }

    public /* synthetic */ SignOutStatus(List list, Integer num, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str);
    }
}
