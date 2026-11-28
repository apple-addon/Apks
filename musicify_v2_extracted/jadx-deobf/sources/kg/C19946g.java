package kg;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.apple.android.music.R;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p174I3.C2209b0;
import se.C23193g;

/* JADX INFO: renamed from: kg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19946g {

    /* JADX INFO: renamed from: a */
    public final String f64523a;

    /* JADX INFO: renamed from: b */
    public final String f64524b;

    /* JADX INFO: renamed from: c */
    public final String f64525c;

    /* JADX INFO: renamed from: d */
    public final String f64526d;

    /* JADX INFO: renamed from: e */
    public final String f64527e;

    /* JADX INFO: renamed from: f */
    public final String f64528f;

    /* JADX INFO: renamed from: g */
    public final String f64529g;

    public C19946g(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i10 = C23193g.f77418a;
        C20856m.m27429j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f64524b = str;
        this.f64523a = str2;
        this.f64525c = str3;
        this.f64526d = str4;
        this.f64527e = str5;
        this.f64528f = str6;
        this.f64529g = str7;
    }

    /* JADX INFO: renamed from: a */
    public static C19946g m26422a(Context context) {
        C2209b0 c2209b0 = new C2209b0();
        C20856m.m27427h(context);
        Resources resources = context.getResources();
        c2209b0.f7085a = resources;
        c2209b0.f7086b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        String strM3574b = c2209b0.m3574b("google_app_id");
        if (TextUtils.isEmpty(strM3574b)) {
            return null;
        }
        return new C19946g(strM3574b, c2209b0.m3574b("google_api_key"), c2209b0.m3574b("firebase_database_url"), c2209b0.m3574b("ga_trackingId"), c2209b0.m3574b("gcm_defaultSenderId"), c2209b0.m3574b("google_storage_bucket"), c2209b0.m3574b("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19946g)) {
            return false;
        }
        C19946g c19946g = (C19946g) obj;
        return C20854l.m27418a(this.f64524b, c19946g.f64524b) && C20854l.m27418a(this.f64523a, c19946g.f64523a) && C20854l.m27418a(this.f64525c, c19946g.f64525c) && C20854l.m27418a(this.f64526d, c19946g.f64526d) && C20854l.m27418a(this.f64527e, c19946g.f64527e) && C20854l.m27418a(this.f64528f, c19946g.f64528f) && C20854l.m27418a(this.f64529g, c19946g.f64529g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f64524b, this.f64523a, this.f64525c, this.f64526d, this.f64527e, this.f64528f, this.f64529g});
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        aVar.m27419a(this.f64524b, "applicationId");
        aVar.m27419a(this.f64523a, "apiKey");
        aVar.m27419a(this.f64525c, "databaseUrl");
        aVar.m27419a(this.f64527e, "gcmSenderId");
        aVar.m27419a(this.f64528f, "storageBucket");
        aVar.m27419a(this.f64529g, "projectId");
        return aVar.toString();
    }
}
