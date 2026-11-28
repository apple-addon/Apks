package p582ce;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import be.C9992h;
import com.google.android.gms.internal.measurement.C17167h0;
import de.C18120a;
import de.C18126g;
import java.util.ArrayList;
import java.util.Collections;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ce.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10310c extends AbstractC21206a {
    public static final Parcelable.Creator<C10310c> CREATOR;

    /* JADX INFO: renamed from: U */
    public static final C10299O f37816U = new C10299O(false);

    /* JADX INFO: renamed from: V */
    public static final C10301Q f37817V = new C10301Q(0);

    /* JADX INFO: renamed from: W */
    public static final C18120a f37818W;

    /* JADX INFO: renamed from: H */
    public final boolean f37819H;

    /* JADX INFO: renamed from: L */
    public final C10299O f37820L;

    /* JADX INFO: renamed from: M */
    public C10301Q f37821M;

    /* JADX INFO: renamed from: Q */
    public final boolean f37822Q;

    /* JADX INFO: renamed from: T */
    public final boolean f37823T;

    /* JADX INFO: renamed from: a */
    public final String f37824a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f37825b;

    /* JADX INFO: renamed from: c */
    public final boolean f37826c;

    /* JADX INFO: renamed from: d */
    public final C9992h f37827d;

    /* JADX INFO: renamed from: e */
    public final boolean f37828e;

    /* JADX INFO: renamed from: f */
    public final C18120a f37829f;

    /* JADX INFO: renamed from: g */
    public final boolean f37830g;

    /* JADX INFO: renamed from: h */
    public final double f37831h;

    /* JADX INFO: renamed from: j */
    public final boolean f37832j;

    /* JADX INFO: renamed from: k */
    public final boolean f37833k;

    /* JADX INFO: renamed from: l */
    public final boolean f37834l;

    /* JADX INFO: renamed from: x */
    public final ArrayList f37835x;

    /* JADX INFO: renamed from: y */
    public final boolean f37836y;

    static {
        new C18126g(C18126g.f58303k0, C18126g.f58304l0, 10000L, null, C18126g.a.m24121a("smallIconDrawableResId"), C18126g.a.m24121a("stopLiveStreamDrawableResId"), C18126g.a.m24121a("pauseDrawableResId"), C18126g.a.m24121a("playDrawableResId"), C18126g.a.m24121a("skipNextDrawableResId"), C18126g.a.m24121a("skipPrevDrawableResId"), C18126g.a.m24121a("forwardDrawableResId"), C18126g.a.m24121a("forward10DrawableResId"), C18126g.a.m24121a("forward30DrawableResId"), C18126g.a.m24121a("rewindDrawableResId"), C18126g.a.m24121a("rewind10DrawableResId"), C18126g.a.m24121a("rewind30DrawableResId"), C18126g.a.m24121a("disconnectDrawableResId"), C18126g.a.m24121a("notificationImageSizeDimenResId"), C18126g.a.m24121a("castingToDeviceStringResId"), C18126g.a.m24121a("stopLiveStreamStringResId"), C18126g.a.m24121a("pauseStringResId"), C18126g.a.m24121a("playStringResId"), C18126g.a.m24121a("skipNextStringResId"), C18126g.a.m24121a("skipPrevStringResId"), C18126g.a.m24121a("forwardStringResId"), C18126g.a.m24121a("forward10StringResId"), C18126g.a.m24121a("forward30StringResId"), C18126g.a.m24121a("rewindStringResId"), C18126g.a.m24121a("rewind10StringResId"), C18126g.a.m24121a("rewind30StringResId"), C18126g.a.m24121a("disconnectStringResId"), null, false, false);
        f37818W = new C18120a("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new C10303T();
    }

    public C10310c(String str, ArrayList arrayList, boolean z10, C9992h c9992h, boolean z11, C18120a c18120a, boolean z12, double d10, boolean z13, boolean z14, boolean z15, ArrayList arrayList2, boolean z16, boolean z17, C10299O c10299o, C10301Q c10301q, boolean z18, boolean z19) {
        this.f37824a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.f37825b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.f37826c = z10;
        this.f37827d = c9992h == null ? new C9992h() : c9992h;
        this.f37828e = z11;
        this.f37829f = c18120a;
        this.f37830g = z12;
        this.f37831h = d10;
        this.f37832j = z13;
        this.f37833k = z14;
        this.f37834l = z15;
        this.f37835x = arrayList2;
        this.f37836y = z16;
        this.f37819H = z17;
        this.f37820L = c10299o;
        this.f37821M = c10301q;
        this.f37822Q = z18;
        this.f37823T = z19;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f37824a);
        C17167h0.m21492t(parcel, 3, Collections.unmodifiableList(this.f37825b));
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f37826c ? 1 : 0);
        C17167h0.m21490r(parcel, 5, this.f37827d, i10);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f37828e ? 1 : 0);
        C17167h0.m21490r(parcel, 7, this.f37829f, i10);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f37830g ? 1 : 0);
        C17167h0.m21495w(parcel, 9, 8);
        parcel.writeDouble(this.f37831h);
        C17167h0.m21495w(parcel, 10, 4);
        parcel.writeInt(this.f37832j ? 1 : 0);
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(this.f37833k ? 1 : 0);
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(this.f37834l ? 1 : 0);
        C17167h0.m21492t(parcel, 13, Collections.unmodifiableList(this.f37835x));
        C17167h0.m21495w(parcel, 14, 4);
        parcel.writeInt(this.f37836y ? 1 : 0);
        C17167h0.m21495w(parcel, 15, 4);
        parcel.writeInt(0);
        C17167h0.m21495w(parcel, 16, 4);
        parcel.writeInt(this.f37819H ? 1 : 0);
        C17167h0.m21490r(parcel, 17, this.f37820L, i10);
        C17167h0.m21490r(parcel, 18, this.f37821M, i10);
        C17167h0.m21495w(parcel, 19, 4);
        parcel.writeInt(this.f37822Q ? 1 : 0);
        C17167h0.m21495w(parcel, 20, 4);
        parcel.writeInt(this.f37823T ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
