package p229kg;

import I3.C1281b0;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.apple.android.music.R;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f62910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f62912g;

    public g(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i10 = p384se.g.f75684a;
        C5538m.j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f62907b = str;
        this.f62906a = str2;
        this.f62908c = str3;
        this.f62909d = str4;
        this.f62910e = str5;
        this.f62911f = str6;
        this.f62912g = str7;
    }

    public static g a(Context context) {
        C1281b0 c1281b0 = new C1281b0();
        C5538m.h(context);
        Resources resources = context.getResources();
        c1281b0.f7017a = resources;
        c1281b0.f7018b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        String strB = c1281b0.b("google_app_id");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return new g(strB, c1281b0.b("google_api_key"), c1281b0.b("firebase_database_url"), c1281b0.b("ga_trackingId"), c1281b0.b("gcm_defaultSenderId"), c1281b0.b("google_storage_bucket"), c1281b0.b("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return C5537l.a(this.f62907b, gVar.f62907b) && C5537l.a(this.f62906a, gVar.f62906a) && C5537l.a(this.f62908c, gVar.f62908c) && C5537l.a(this.f62909d, gVar.f62909d) && C5537l.a(this.f62910e, gVar.f62910e) && C5537l.a(this.f62911f, gVar.f62911f) && C5537l.a(this.f62912g, gVar.f62912g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f62907b, this.f62906a, this.f62908c, this.f62909d, this.f62910e, this.f62911f, this.f62912g});
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        aVar.a(this.f62907b, "applicationId");
        aVar.a(this.f62906a, "apiKey");
        aVar.a(this.f62908c, "databaseUrl");
        aVar.a(this.f62910e, "gcmSenderId");
        aVar.a(this.f62911f, "storageBucket");
        aVar.a(this.f62912g, "projectId");
        return aVar.toString();
    }
}
