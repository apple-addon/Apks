package p060ce;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collections;
import p038be.C3119h;
import p082de.C4922a;
import p082de.C4928g;
import p304oe.a;

/* JADX INFO: renamed from: ce.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3203c extends a {
    public static final Parcelable.Creator<C3203c> CREATOR;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final O f37236U = new O(false);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Q f37237V = new Q(0);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final C4922a f37238W;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f37239H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final O f37240L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Q f37241M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f37242Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f37243T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f37245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3119h f37247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4922a f37249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f37251h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f37253k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f37254x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f37255y;

    static {
        new C4928g(C4928g.f56796k0, C4928g.f56797l0, 10000L, null, C4928g.a.a("smallIconDrawableResId"), C4928g.a.a("stopLiveStreamDrawableResId"), C4928g.a.a("pauseDrawableResId"), C4928g.a.a("playDrawableResId"), C4928g.a.a("skipNextDrawableResId"), C4928g.a.a("skipPrevDrawableResId"), C4928g.a.a("forwardDrawableResId"), C4928g.a.a("forward10DrawableResId"), C4928g.a.a("forward30DrawableResId"), C4928g.a.a("rewindDrawableResId"), C4928g.a.a("rewind10DrawableResId"), C4928g.a.a("rewind30DrawableResId"), C4928g.a.a("disconnectDrawableResId"), C4928g.a.a("notificationImageSizeDimenResId"), C4928g.a.a("castingToDeviceStringResId"), C4928g.a.a("stopLiveStreamStringResId"), C4928g.a.a("pauseStringResId"), C4928g.a.a("playStringResId"), C4928g.a.a("skipNextStringResId"), C4928g.a.a("skipPrevStringResId"), C4928g.a.a("forwardStringResId"), C4928g.a.a("forward10StringResId"), C4928g.a.a("forward30StringResId"), C4928g.a.a("rewindStringResId"), C4928g.a.a("rewind10StringResId"), C4928g.a.a("rewind30StringResId"), C4928g.a.a("disconnectStringResId"), null, false, false);
        f37238W = new C4922a("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new T();
    }

    public C3203c(String str, ArrayList arrayList, boolean z10, C3119h c3119h, boolean z11, C4922a c4922a, boolean z12, double d10, boolean z13, boolean z14, boolean z15, ArrayList arrayList2, boolean z16, boolean z17, O o10, Q q2, boolean z18, boolean z19) {
        this.f37244a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.f37245b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.f37246c = z10;
        this.f37247d = c3119h == null ? new C3119h() : c3119h;
        this.f37248e = z11;
        this.f37249f = c4922a;
        this.f37250g = z12;
        this.f37251h = d10;
        this.f37252j = z13;
        this.f37253k = z14;
        this.l = z15;
        this.f37254x = arrayList2;
        this.f37255y = z16;
        this.f37239H = z17;
        this.f37240L = o10;
        this.f37241M = q2;
        this.f37242Q = z18;
        this.f37243T = z19;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f37244a);
        C4609h0.t(parcel, 3, Collections.unmodifiableList(this.f37245b));
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f37246c ? 1 : 0);
        C4609h0.r(parcel, 5, this.f37247d, i10);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f37248e ? 1 : 0);
        C4609h0.r(parcel, 7, this.f37249f, i10);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f37250g ? 1 : 0);
        C4609h0.w(parcel, 9, 8);
        parcel.writeDouble(this.f37251h);
        C4609h0.w(parcel, 10, 4);
        parcel.writeInt(this.f37252j ? 1 : 0);
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(this.f37253k ? 1 : 0);
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(this.l ? 1 : 0);
        C4609h0.t(parcel, 13, Collections.unmodifiableList(this.f37254x));
        C4609h0.w(parcel, 14, 4);
        parcel.writeInt(this.f37255y ? 1 : 0);
        C4609h0.w(parcel, 15, 4);
        parcel.writeInt(0);
        C4609h0.w(parcel, 16, 4);
        parcel.writeInt(this.f37239H ? 1 : 0);
        C4609h0.r(parcel, 17, this.f37240L, i10);
        C4609h0.r(parcel, 18, this.f37241M, i10);
        C4609h0.w(parcel, 19, 4);
        parcel.writeInt(this.f37242Q ? 1 : 0);
        C4609h0.w(parcel, 20, 4);
        parcel.writeInt(this.f37243T ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
