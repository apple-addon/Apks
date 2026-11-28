package p082de;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.cast.framework.media.internal.ResourceProvider;
import com.google.android.gms.internal.cast.AbstractC4394f1;
import com.google.android.gms.internal.cast.C4378d1;
import com.google.android.gms.internal.cast.C4442l1;
import com.google.android.gms.internal.cast.C4450m1;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: de.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4928g extends p304oe.a {
    public static final Parcelable.Creator<C4928g> CREATOR;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final C4450m1 f56796k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f56797l0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f56798H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f56799L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f56800M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f56801Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f56802T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f56803U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f56804V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f56805W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f56806X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final int f56807Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int f56808Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f56809a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f56810a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f56811b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f56812b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56813c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f56814c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56815d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f56816d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56817e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f56818e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56819f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f56820f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f56821g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f56822g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f56823h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final L f56824h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f56825i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f56826j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final boolean f56827j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f56828k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f56829x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f56830y;

    /* JADX INFO: renamed from: de.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(String str) {
            try {
                Map map = ResourceProvider.f52807a;
                Integer num = (Integer) ResourceProvider.class.getMethod("findResourceByName", String.class).invoke(null, str);
                if (num == null) {
                    return 0;
                }
                return num.intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }
    }

    static {
        C4378d1 c4378d1 = AbstractC4394f1.f53123b;
        Object[] objArr = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        for (int i10 = 0; i10 < 2; i10++) {
            C4442l1.a(i10, objArr[i10]);
        }
        f56796k0 = AbstractC4394f1.q(2, objArr);
        f56797l0 = new int[]{0, 1};
        CREATOR = new V();
    }

    public C4928g(List list, int[] iArr, long j10, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, IBinder iBinder, boolean z10, boolean z11) {
        L k10;
        this.f56809a = new ArrayList(list);
        this.f56811b = Arrays.copyOf(iArr, iArr.length);
        this.f56813c = j10;
        this.f56815d = str;
        this.f56817e = i10;
        this.f56819f = i11;
        this.f56821g = i12;
        this.f56823h = i13;
        this.f56826j = i14;
        this.f56828k = i15;
        this.l = i16;
        this.f56829x = i17;
        this.f56830y = i18;
        this.f56798H = i19;
        this.f56799L = i20;
        this.f56800M = i21;
        this.f56801Q = i22;
        this.f56802T = i23;
        this.f56803U = i24;
        this.f56804V = i25;
        this.f56805W = i26;
        this.f56806X = i27;
        this.f56807Y = i28;
        this.f56808Z = i29;
        this.f56810a0 = i30;
        this.f56812b0 = i31;
        this.f56814c0 = i32;
        this.f56816d0 = i33;
        this.f56818e0 = i34;
        this.f56820f0 = i35;
        this.f56822g0 = i36;
        this.f56825i0 = z10;
        this.f56827j0 = z11;
        if (iBinder == null) {
            k10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            k10 = iInterfaceQueryLocalInterface instanceof L ? (L) iInterfaceQueryLocalInterface : new K(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider");
        }
        this.f56824h0 = k10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.t(parcel, 2, this.f56809a);
        int[] iArr = this.f56811b;
        C4609h0.n(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f56813c);
        C4609h0.s(parcel, 5, this.f56815d);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f56817e);
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f56819f);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f56821g);
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(this.f56823h);
        C4609h0.w(parcel, 10, 4);
        parcel.writeInt(this.f56826j);
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(this.f56828k);
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(this.l);
        C4609h0.w(parcel, 13, 4);
        parcel.writeInt(this.f56829x);
        C4609h0.w(parcel, 14, 4);
        parcel.writeInt(this.f56830y);
        C4609h0.w(parcel, 15, 4);
        parcel.writeInt(this.f56798H);
        C4609h0.w(parcel, 16, 4);
        parcel.writeInt(this.f56799L);
        C4609h0.w(parcel, 17, 4);
        parcel.writeInt(this.f56800M);
        C4609h0.w(parcel, 18, 4);
        parcel.writeInt(this.f56801Q);
        C4609h0.w(parcel, 19, 4);
        parcel.writeInt(this.f56802T);
        C4609h0.w(parcel, 20, 4);
        parcel.writeInt(this.f56803U);
        C4609h0.w(parcel, 21, 4);
        parcel.writeInt(this.f56804V);
        C4609h0.w(parcel, 22, 4);
        parcel.writeInt(this.f56805W);
        C4609h0.w(parcel, 23, 4);
        parcel.writeInt(this.f56806X);
        C4609h0.w(parcel, 24, 4);
        parcel.writeInt(this.f56807Y);
        C4609h0.w(parcel, 25, 4);
        parcel.writeInt(this.f56808Z);
        C4609h0.w(parcel, 26, 4);
        parcel.writeInt(this.f56810a0);
        C4609h0.w(parcel, 27, 4);
        parcel.writeInt(this.f56812b0);
        C4609h0.w(parcel, 28, 4);
        parcel.writeInt(this.f56814c0);
        C4609h0.w(parcel, 29, 4);
        parcel.writeInt(this.f56816d0);
        C4609h0.w(parcel, 30, 4);
        parcel.writeInt(this.f56818e0);
        C4609h0.w(parcel, 31, 4);
        parcel.writeInt(this.f56820f0);
        C4609h0.w(parcel, 32, 4);
        parcel.writeInt(this.f56822g0);
        L l = this.f56824h0;
        C4609h0.m(parcel, 33, l == null ? null : l.asBinder());
        C4609h0.w(parcel, 34, 4);
        parcel.writeInt(this.f56825i0 ? 1 : 0);
        C4609h0.w(parcel, 35, 4);
        parcel.writeInt(this.f56827j0 ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
