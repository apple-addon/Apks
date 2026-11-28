package androidx.core.widget;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.util.Base64;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p024B2.C0225e;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m26487d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "b", "core-remoteviews_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class RemoteViewsCompatService extends RemoteViewsService {

    /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8859a {

        /* JADX INFO: renamed from: a */
        public final byte[] f30987a;

        /* JADX INFO: renamed from: b */
        public final String f30988b;

        /* JADX INFO: renamed from: c */
        public final long f30989c;

        /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static Object m11666a(byte[] bytes, InterfaceC21233l creator) {
                C19981l.m26525g(bytes, "bytes");
                C19981l.m26525g(creator, "creator");
                Parcel parcelObtain = Parcel.obtain();
                C19981l.m26524f(parcelObtain, "obtain()");
                try {
                    parcelObtain.unmarshall(bytes, 0, bytes.length);
                    parcelObtain.setDataPosition(0);
                    return creator.invoke(parcelObtain);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public C8859a(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            byte[] bArr = new byte[parcel.readInt()];
            this.f30987a = bArr;
            parcel.readByteArray(bArr);
            String string = parcel.readString();
            C19981l.m26522d(string);
            this.f30988b = string;
            this.f30989c = parcel.readLong();
        }
    }

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        C19981l.m26525g(intent, "intent");
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.core.widget.extra.view_id", -1);
        if (intExtra2 != -1) {
            return new C8860b(this, intExtra, intExtra2);
        }
        throw new IllegalStateException("No view id was present in the intent");
    }

    /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8860b implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: e */
        public static final C0225e f30990e = new C0225e(new long[0], new RemoteViews[0]);

        /* JADX INFO: renamed from: a */
        public final RemoteViewsCompatService f30991a;

        /* JADX INFO: renamed from: b */
        public final int f30992b;

        /* JADX INFO: renamed from: c */
        public final int f30993c;

        /* JADX INFO: renamed from: d */
        public C0225e f30994d = f30990e;

        public C8860b(RemoteViewsCompatService remoteViewsCompatService, int i10, int i11) {
            this.f30991a = remoteViewsCompatService;
            this.f30992b = i10;
            this.f30993c = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m11667a() {
            Long lValueOf;
            RemoteViewsCompatService remoteViewsCompatService = this.f30991a;
            SharedPreferences sharedPreferences = remoteViewsCompatService.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
            C19981l.m26524f(sharedPreferences, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f30992b);
            sb2.append(':');
            sb2.append(this.f30993c);
            C0225e c0225e = null;
            String string = sharedPreferences.getString(sb2.toString(), null);
            if (string != null) {
                C8862b creator = C8862b.f30996a;
                C19981l.m26525g(creator, "creator");
                byte[] bArrDecode = Base64.decode(string, 0);
                C19981l.m26524f(bArrDecode, "decode(hexString, Base64.DEFAULT)");
                C8859a c8859a = (C8859a) C8859a.a.m11666a(bArrDecode, creator);
                if (C19981l.m26521c(Build.VERSION.INCREMENTAL, c8859a.f30988b)) {
                    try {
                        lValueOf = Long.valueOf(remoteViewsCompatService.getPackageManager().getPackageInfo(remoteViewsCompatService.getPackageName(), 0).getLongVersionCode());
                    } catch (PackageManager.NameNotFoundException unused) {
                        Objects.toString(remoteViewsCompatService.getPackageManager());
                        lValueOf = null;
                    }
                    if (lValueOf != null && lValueOf.longValue() == c8859a.f30989c) {
                        try {
                            c0225e = (C0225e) C8859a.a.m11666a(c8859a.f30987a, C8861a.f30995a);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            if (c0225e == null) {
                c0225e = f30990e;
            }
            this.f30994d = c0225e;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return this.f30994d.f789a.length;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i10) {
            try {
                return this.f30994d.f789a[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                return -1L;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final RemoteViews getViewAt(int i10) {
            try {
                return this.f30994d.f790b[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f30991a.getPackageName(), R.layout.invalid_list_item);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return this.f30994d.f792d;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return this.f30994d.f791c;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
            m11667a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
            m11667a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
        }
    }
}
