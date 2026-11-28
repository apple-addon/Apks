package p946x5;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;

/* JADX INFO: renamed from: x5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24910a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC24913d m31079a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C24910a.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable(CarrierLinkQueryParameters.ADAM_ID);
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).f34404a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m31080b(Bundle bundle, InterfaceC24913d interfaceC24913d) {
        if (interfaceC24913d == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(CarrierLinkQueryParameters.ADAM_ID, new ParcelImpl(interfaceC24913d));
        bundle.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle2);
    }
}
