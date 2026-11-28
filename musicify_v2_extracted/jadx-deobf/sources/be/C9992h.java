package be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import p195J3.C2501h;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9992h extends AbstractC21206a {
    public static final Parcelable.Creator<C9992h> CREATOR = new C9970S();

    /* JADX INFO: renamed from: a */
    public final boolean f36555a;

    /* JADX INFO: renamed from: b */
    public final String f36556b;

    /* JADX INFO: renamed from: c */
    public final boolean f36557c;

    /* JADX INFO: renamed from: d */
    public final C9990g f36558d;

    public C9992h() {
        Locale locale = Locale.getDefault();
        Pattern pattern = C18731a.f60326a;
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb2.append('-');
            sb2.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb2.append('-');
            sb2.append(variant);
        }
        this(false, sb2.toString(), false, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9992h)) {
            return false;
        }
        C9992h c9992h = (C9992h) obj;
        return this.f36555a == c9992h.f36555a && C18731a.m24853d(this.f36556b, c9992h.f36556b) && this.f36557c == c9992h.f36557c && C18731a.m24853d(this.f36558d, c9992h.f36558d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f36555a), this.f36556b, Boolean.valueOf(this.f36557c), this.f36558d});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LaunchOptions(relaunchIfRunning=");
        sb2.append(this.f36555a);
        sb2.append(", language=");
        sb2.append(this.f36556b);
        sb2.append(", androidReceiverCompatible: ");
        return C2501h.m3991b(sb2, this.f36557c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f36555a ? 1 : 0);
        C17167h0.m21491s(parcel, 3, this.f36556b);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f36557c ? 1 : 0);
        C17167h0.m21490r(parcel, 5, this.f36558d, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C9992h(boolean z10, String str, boolean z11, C9990g c9990g) {
        this.f36555a = z10;
        this.f36556b = str;
        this.f36557c = z11;
        this.f36558d = c9990g;
    }
}
