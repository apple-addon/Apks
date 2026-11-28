package de;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.cast.framework.media.internal.ResourceProvider;
import com.google.android.gms.internal.cast.AbstractC16745f1;
import com.google.android.gms.internal.cast.C16727d1;
import com.google.android.gms.internal.cast.C16799l1;
import com.google.android.gms.internal.cast.C16808m1;
import com.google.android.gms.internal.measurement.C17167h0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: de.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18126g extends AbstractC21206a {
    public static final Parcelable.Creator<C18126g> CREATOR;

    /* JADX INFO: renamed from: k0 */
    public static final C16808m1 f58303k0;

    /* JADX INFO: renamed from: l0 */
    public static final int[] f58304l0;

    /* JADX INFO: renamed from: H */
    public final int f58305H;

    /* JADX INFO: renamed from: L */
    public final int f58306L;

    /* JADX INFO: renamed from: M */
    public final int f58307M;

    /* JADX INFO: renamed from: Q */
    public final int f58308Q;

    /* JADX INFO: renamed from: T */
    public final int f58309T;

    /* JADX INFO: renamed from: U */
    public final int f58310U;

    /* JADX INFO: renamed from: V */
    public final int f58311V;

    /* JADX INFO: renamed from: W */
    public final int f58312W;

    /* JADX INFO: renamed from: X */
    public final int f58313X;

    /* JADX INFO: renamed from: Y */
    public final int f58314Y;

    /* JADX INFO: renamed from: Z */
    public final int f58315Z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f58316a;

    /* JADX INFO: renamed from: a0 */
    public final int f58317a0;

    /* JADX INFO: renamed from: b */
    public final int[] f58318b;

    /* JADX INFO: renamed from: b0 */
    public final int f58319b0;

    /* JADX INFO: renamed from: c */
    public final long f58320c;

    /* JADX INFO: renamed from: c0 */
    public final int f58321c0;

    /* JADX INFO: renamed from: d */
    public final String f58322d;

    /* JADX INFO: renamed from: d0 */
    public final int f58323d0;

    /* JADX INFO: renamed from: e */
    public final int f58324e;

    /* JADX INFO: renamed from: e0 */
    public final int f58325e0;

    /* JADX INFO: renamed from: f */
    public final int f58326f;

    /* JADX INFO: renamed from: f0 */
    public final int f58327f0;

    /* JADX INFO: renamed from: g */
    public final int f58328g;

    /* JADX INFO: renamed from: g0 */
    public final int f58329g0;

    /* JADX INFO: renamed from: h */
    public final int f58330h;

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC18108L f58331h0;

    /* JADX INFO: renamed from: i0 */
    public final boolean f58332i0;

    /* JADX INFO: renamed from: j */
    public final int f58333j;

    /* JADX INFO: renamed from: j0 */
    public final boolean f58334j0;

    /* JADX INFO: renamed from: k */
    public final int f58335k;

    /* JADX INFO: renamed from: l */
    public final int f58336l;

    /* JADX INFO: renamed from: x */
    public final int f58337x;

    /* JADX INFO: renamed from: y */
    public final int f58338y;

    /* JADX INFO: renamed from: de.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m24121a(String str) {
            try {
                Map map = ResourceProvider.f54241a;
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
        C16727d1 c16727d1 = AbstractC16745f1.f54562b;
        Object[] objArr = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        for (int i10 = 0; i10 < 2; i10++) {
            C16799l1.m20595a(i10, objArr[i10]);
        }
        f58303k0 = AbstractC16745f1.m20533q(2, objArr);
        f58304l0 = new int[]{0, 1};
        CREATOR = new C18117V();
    }

    public C18126g(List list, int[] iArr, long j10, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, IBinder iBinder, boolean z10, boolean z11) {
        InterfaceC18108L c18107k;
        this.f58316a = new ArrayList(list);
        this.f58318b = Arrays.copyOf(iArr, iArr.length);
        this.f58320c = j10;
        this.f58322d = str;
        this.f58324e = i10;
        this.f58326f = i11;
        this.f58328g = i12;
        this.f58330h = i13;
        this.f58333j = i14;
        this.f58335k = i15;
        this.f58336l = i16;
        this.f58337x = i17;
        this.f58338y = i18;
        this.f58305H = i19;
        this.f58306L = i20;
        this.f58307M = i21;
        this.f58308Q = i22;
        this.f58309T = i23;
        this.f58310U = i24;
        this.f58311V = i25;
        this.f58312W = i26;
        this.f58313X = i27;
        this.f58314Y = i28;
        this.f58315Z = i29;
        this.f58317a0 = i30;
        this.f58319b0 = i31;
        this.f58321c0 = i32;
        this.f58323d0 = i33;
        this.f58325e0 = i34;
        this.f58327f0 = i35;
        this.f58329g0 = i36;
        this.f58332i0 = z10;
        this.f58334j0 = z11;
        if (iBinder == null) {
            c18107k = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            c18107k = iInterfaceQueryLocalInterface instanceof InterfaceC18108L ? (InterfaceC18108L) iInterfaceQueryLocalInterface : new C18107K(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider");
        }
        this.f58331h0 = c18107k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21492t(parcel, 2, this.f58316a);
        int[] iArr = this.f58318b;
        C17167h0.m21486n(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f58320c);
        C17167h0.m21491s(parcel, 5, this.f58322d);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f58324e);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f58326f);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f58328g);
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(this.f58330h);
        C17167h0.m21495w(parcel, 10, 4);
        parcel.writeInt(this.f58333j);
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(this.f58335k);
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(this.f58336l);
        C17167h0.m21495w(parcel, 13, 4);
        parcel.writeInt(this.f58337x);
        C17167h0.m21495w(parcel, 14, 4);
        parcel.writeInt(this.f58338y);
        C17167h0.m21495w(parcel, 15, 4);
        parcel.writeInt(this.f58305H);
        C17167h0.m21495w(parcel, 16, 4);
        parcel.writeInt(this.f58306L);
        C17167h0.m21495w(parcel, 17, 4);
        parcel.writeInt(this.f58307M);
        C17167h0.m21495w(parcel, 18, 4);
        parcel.writeInt(this.f58308Q);
        C17167h0.m21495w(parcel, 19, 4);
        parcel.writeInt(this.f58309T);
        C17167h0.m21495w(parcel, 20, 4);
        parcel.writeInt(this.f58310U);
        C17167h0.m21495w(parcel, 21, 4);
        parcel.writeInt(this.f58311V);
        C17167h0.m21495w(parcel, 22, 4);
        parcel.writeInt(this.f58312W);
        C17167h0.m21495w(parcel, 23, 4);
        parcel.writeInt(this.f58313X);
        C17167h0.m21495w(parcel, 24, 4);
        parcel.writeInt(this.f58314Y);
        C17167h0.m21495w(parcel, 25, 4);
        parcel.writeInt(this.f58315Z);
        C17167h0.m21495w(parcel, 26, 4);
        parcel.writeInt(this.f58317a0);
        C17167h0.m21495w(parcel, 27, 4);
        parcel.writeInt(this.f58319b0);
        C17167h0.m21495w(parcel, 28, 4);
        parcel.writeInt(this.f58321c0);
        C17167h0.m21495w(parcel, 29, 4);
        parcel.writeInt(this.f58323d0);
        C17167h0.m21495w(parcel, 30, 4);
        parcel.writeInt(this.f58325e0);
        C17167h0.m21495w(parcel, 31, 4);
        parcel.writeInt(this.f58327f0);
        C17167h0.m21495w(parcel, 32, 4);
        parcel.writeInt(this.f58329g0);
        InterfaceC18108L interfaceC18108L = this.f58331h0;
        C17167h0.m21485m(parcel, 33, interfaceC18108L == null ? null : interfaceC18108L.asBinder());
        C17167h0.m21495w(parcel, 34, 4);
        parcel.writeInt(this.f58332i0 ? 1 : 0);
        C17167h0.m21495w(parcel, 35, 4);
        parcel.writeInt(this.f58334j0 ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
