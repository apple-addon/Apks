package androidx.core.widget;

import B2.e;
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
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "b", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RemoteViewsCompatService extends RemoteViewsService {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f30534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f30535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f30536c;

        /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0353a {
            public static Object a(byte[] bytes, l creator) {
                kotlin.jvm.internal.l.g(bytes, "bytes");
                kotlin.jvm.internal.l.g(creator, "creator");
                Parcel parcelObtain = Parcel.obtain();
                kotlin.jvm.internal.l.f(parcelObtain, "obtain()");
                try {
                    parcelObtain.unmarshall(bytes, 0, bytes.length);
                    parcelObtain.setDataPosition(0);
                    return creator.invoke(parcelObtain);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a(Parcel parcel) {
            kotlin.jvm.internal.l.g(parcel, "parcel");
            byte[] bArr = new byte[parcel.readInt()];
            this.f30534a = bArr;
            parcel.readByteArray(bArr);
            String string = parcel.readString();
            kotlin.jvm.internal.l.d(string);
            this.f30535b = string;
            this.f30536c = parcel.readLong();
        }
    }

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        kotlin.jvm.internal.l.g(intent, "intent");
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.core.widget.extra.view_id", -1);
        if (intExtra2 != -1) {
            return new b(this, intExtra, intExtra2);
        }
        throw new IllegalStateException("No view id was present in the intent");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f30537e = new e(new long[0], new RemoteViews[0]);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RemoteViewsCompatService f30538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f30541d = f30537e;

        public b(RemoteViewsCompatService remoteViewsCompatService, int i10, int i11) {
            this.f30538a = remoteViewsCompatService;
            this.f30539b = i10;
            this.f30540c = i11;
        }

        public final void a() {
            Long lValueOf;
            RemoteViewsCompatService remoteViewsCompatService = this.f30538a;
            SharedPreferences sharedPreferences = remoteViewsCompatService.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
            kotlin.jvm.internal.l.f(sharedPreferences, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f30539b);
            sb2.append(':');
            sb2.append(this.f30540c);
            e eVar = null;
            String string = sharedPreferences.getString(sb2.toString(), null);
            if (string != null) {
                androidx.core.widget.b creator = androidx.core.widget.b.f30543a;
                kotlin.jvm.internal.l.g(creator, "creator");
                byte[] bArrDecode = Base64.decode(string, 0);
                kotlin.jvm.internal.l.f(bArrDecode, "decode(hexString, Base64.DEFAULT)");
                a aVar = (a) a.C0353a.a(bArrDecode, creator);
                if (kotlin.jvm.internal.l.c(Build.VERSION.INCREMENTAL, aVar.f30535b)) {
                    try {
                        lValueOf = Long.valueOf(remoteViewsCompatService.getPackageManager().getPackageInfo(remoteViewsCompatService.getPackageName(), 0).getLongVersionCode());
                    } catch (PackageManager.NameNotFoundException unused) {
                        Objects.toString(remoteViewsCompatService.getPackageManager());
                        lValueOf = null;
                    }
                    if (lValueOf != null && lValueOf.longValue() == aVar.f30536c) {
                        try {
                            eVar = (e) a.C0353a.a(aVar.f30534a, androidx.core.widget.a.f30542a);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            if (eVar == null) {
                eVar = f30537e;
            }
            this.f30541d = eVar;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return this.f30541d.f811a.length;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i10) {
            try {
                return this.f30541d.f811a[i10];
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
                return this.f30541d.f812b[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f30538a.getPackageName(), R.layout.invalid_list_item);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return this.f30541d.f814d;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return this.f30541d.f813c;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
            a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
            a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
        }
    }
}
