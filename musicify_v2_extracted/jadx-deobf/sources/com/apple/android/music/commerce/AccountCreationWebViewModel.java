package com.apple.android.music.commerce;

import android.app.Application;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p883tb.AbstractC23310c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0014X\u0094D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/commerce/AccountCreationWebViewModel;", "Lcom/apple/android/music/commerce/WebViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "extras", "", "populateParamsFromBundle", "(Landroid/os/Bundle;)V", "", "requestUrl", "Ltb/c$a;", "getRequest", "(Ljava/lang/String;)Ltb/c$a;", "", "isIntegrityVerificationNeeded", "Z", "()Z", "accountType", "Ljava/lang/String;", "cipType", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountCreationWebViewModel extends WebViewModel {
    public static final int $stable = 8;
    private static final String KEY_SIGNUP = "signup";
    private static final String QUERY_PARAM_KEY_CONTEXT = "context";
    private static final String QUERY_PARAM_VALUE_RAID = "restrictedEmailAndroid";
    private static final String QUERY_PARAM_VALUE_SIMPLE_CARRIER = "simpleCarrier";
    private static final String TAG = "AccountCreationWebViewModel";
    private String accountType;
    private String cipType;
    private final boolean isIntegrityVerificationNeeded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCreationWebViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.isIntegrityVerificationNeeded = true;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public AbstractC23310c.a getRequest(String requestUrl) {
        String strM16345a = C20236f0.m26744z().m6894a().m16345a();
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        String keyName = KEY_SIGNUP;
        C19981l.m26525g(keyName, "keyName");
        aVar.f77934a = keyName;
        aVar.m29622e(Request.Method.GET);
        aVar.m29624g("guid", strM16345a);
        String str = this.cipType;
        if (str != null) {
            aVar.m29624g(QUERY_PARAM_KEY_CONTEXT, str);
            return aVar;
        }
        String str2 = this.accountType;
        if (str2 != null && str2.equals("carrier")) {
            aVar.m29624g(QUERY_PARAM_KEY_CONTEXT, QUERY_PARAM_VALUE_SIMPLE_CARRIER);
            return aVar;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (C15564i.m19439v(AppleMusicApplication.C10541a.m15193a())) {
            aVar.m29624g(QUERY_PARAM_KEY_CONTEXT, QUERY_PARAM_VALUE_RAID);
        }
        return aVar;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    /* JADX INFO: renamed from: isIntegrityVerificationNeeded, reason: from getter */
    public boolean getIsIntegrityVerificationNeeded() {
        return this.isIntegrityVerificationNeeded;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public void populateParamsFromBundle(Bundle extras) {
        C19981l.m26525g(extras, "extras");
        super.populateParamsFromBundle(extras);
        this.accountType = extras.getString("key_create_account_type");
        this.cipType = extras.getString("cip_account_type");
    }
}
