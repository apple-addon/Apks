package com.apple.android.music.storeapi.model.responses.p1004private;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p174I3.C2212d;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0003\u0011\u0012\u0013B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "", "results", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;)V", "getResults", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Results", "User", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class DeviceLinkResultResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Results results;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "response", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "fromResponse", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "Ltb/f;", "toDeviceLinkResultResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final DeviceLinkResultResponse fromResponse(Response response) {
            C19981l.m26525g(response, "response");
            return (DeviceLinkResultResponse) new Gson().fromJson(response.bodyAsString(), DeviceLinkResultResponse.class);
        }

        public final DeviceLinkResultResponse toDeviceLinkResultResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            return fromResponse(c23313f.f77956b);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "", "wait", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "user", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "failure", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;Ljava/lang/Integer;)V", "getWait", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/String;", "getUser", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "getFailure", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;", "equals", "", "other", "hashCode", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Results {
        private final Integer failure;
        private final String status;
        private final User user;
        private final Integer wait;

        public Results(Integer num, String str, User user, Integer num2) {
            this.wait = num;
            this.status = str;
            this.user = user;
            this.failure = num2;
        }

        public static /* synthetic */ Results copy$default(Results results, Integer num, String str, User user, Integer num2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = results.wait;
            }
            if ((i10 & 2) != 0) {
                str = results.status;
            }
            if ((i10 & 4) != 0) {
                user = results.user;
            }
            if ((i10 & 8) != 0) {
                num2 = results.failure;
            }
            return results.copy(num, str, user, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getWait() {
            return this.wait;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getFailure() {
            return this.failure;
        }

        public final Results copy(Integer wait, String status, User user, Integer failure) {
            return new Results(wait, status, user, failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Results)) {
                return false;
            }
            Results results = (Results) other;
            return C19981l.m26521c(this.wait, results.wait) && C19981l.m26521c(this.status, results.status) && C19981l.m26521c(this.user, results.user) && C19981l.m26521c(this.failure, results.failure);
        }

        public final Integer getFailure() {
            return this.failure;
        }

        public final String getStatus() {
            return this.status;
        }

        public final User getUser() {
            return this.user;
        }

        public final Integer getWait() {
            return this.wait;
        }

        public int hashCode() {
            Integer num = this.wait;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.status;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            User user = this.user;
            int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
            Integer num2 = this.failure;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "Results(wait=" + this.wait + ", status=" + this.status + ", user=" + this.user + ", failure=" + this.failure + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;", "", "appleId", "", CarPlaybackEvent.KEY_DSID, AccountProperties.FirstName, AccountProperties.LastName, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppleId", "()Ljava/lang/String;", "getDsId", "getFirstName", "getLastName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class User {

        @SerializedName("apple-id")
        private final String appleId;

        @SerializedName("ds-person-id")
        private final String dsId;

        @SerializedName("first-name")
        private final String firstName;

        @SerializedName("last-name")
        private final String lastName;

        public User(String str, String str2, String str3, String str4) {
            this.appleId = str;
            this.dsId = str2;
            this.firstName = str3;
            this.lastName = str4;
        }

        public static /* synthetic */ User copy$default(User user, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = user.appleId;
            }
            if ((i10 & 2) != 0) {
                str2 = user.dsId;
            }
            if ((i10 & 4) != 0) {
                str3 = user.firstName;
            }
            if ((i10 & 8) != 0) {
                str4 = user.lastName;
            }
            return user.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppleId() {
            return this.appleId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDsId() {
            return this.dsId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        public final User copy(String appleId, String dsId, String firstName, String lastName) {
            return new User(appleId, dsId, firstName, lastName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return C19981l.m26521c(this.appleId, user.appleId) && C19981l.m26521c(this.dsId, user.dsId) && C19981l.m26521c(this.firstName, user.firstName) && C19981l.m26521c(this.lastName, user.lastName);
        }

        public final String getAppleId() {
            return this.appleId;
        }

        public final String getDsId() {
            return this.dsId;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public int hashCode() {
            String str = this.appleId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.dsId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.firstName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.lastName;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            String str = this.appleId;
            String str2 = this.dsId;
            return C2212d.m3578e(C0087m.m226b("User(appleId=", str, ", dsId=", str2, ", firstName="), this.firstName, ", lastName=", this.lastName, ")");
        }
    }

    public DeviceLinkResultResponse(Results results) {
        this.results = results;
    }

    public static /* synthetic */ DeviceLinkResultResponse copy$default(DeviceLinkResultResponse deviceLinkResultResponse, Results results, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            results = deviceLinkResultResponse.results;
        }
        return deviceLinkResultResponse.copy(results);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Results getResults() {
        return this.results;
    }

    public final DeviceLinkResultResponse copy(Results results) {
        return new DeviceLinkResultResponse(results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceLinkResultResponse) && C19981l.m26521c(this.results, ((DeviceLinkResultResponse) other).results);
    }

    public final Results getResults() {
        return this.results;
    }

    public int hashCode() {
        Results results = this.results;
        if (results == null) {
            return 0;
        }
        return results.hashCode();
    }

    public String toString() {
        return "DeviceLinkResultResponse(results=" + this.results + ")";
    }
}
