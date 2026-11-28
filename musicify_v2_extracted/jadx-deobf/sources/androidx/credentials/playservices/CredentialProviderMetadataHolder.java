package androidx.credentials.playservices;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Landroidx/credentials/playservices/CredentialProviderMetadataHolder;", "Landroid/app/Service;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "credentials-play-services-auth_release"}, m26488k = 1, m26489mv = {1, 9, 0}, m26491xi = 48)
public final class CredentialProviderMetadataHolder extends Service {

    /* JADX INFO: renamed from: a */
    public final BinderC8863a f30997a = new BinderC8863a();

    /* JADX INFO: renamed from: androidx.credentials.playservices.CredentialProviderMetadataHolder$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class BinderC8863a extends Binder {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C19981l.m26525g(intent, "intent");
        return this.f30997a;
    }
}
