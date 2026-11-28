package androidx.glance.appwidget;

import ai.C8541r;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p082Dg.C0859c;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p520Z2.AbstractC8116f0;
import p520Z2.C8097Y0;
import p520Z2.C8124i;
import p625ei.C18311f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class GlanceRemoteViewsService extends RemoteViewsService {

    /* JADX INFO: renamed from: a */
    public static final C0859c f31634a = new C0859c();

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("Intent is null");
        }
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.glance.widget.extra.view_id", -1);
        if (intExtra2 == -1) {
            throw new IllegalStateException("No view id was present in the intent");
        }
        String stringExtra = intent.getStringExtra("androidx.glance.widget.extra.size_info");
        if (stringExtra == null || stringExtra.length() == 0) {
            throw new IllegalStateException("No size info was present in the intent");
        }
        return new C9042a(this, intExtra, intExtra2, stringExtra);
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.GlanceRemoteViewsService$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9042a implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: a */
        public final GlanceRemoteViewsService f31635a;

        /* JADX INFO: renamed from: b */
        public final int f31636b;

        /* JADX INFO: renamed from: c */
        public final int f31637c;

        /* JADX INFO: renamed from: d */
        public final String f31638d;

        public C9042a(GlanceRemoteViewsService glanceRemoteViewsService, int i10, int i11, String str) {
            this.f31635a = glanceRemoteViewsService;
            this.f31636b = i10;
            this.f31637c = i11;
            this.f31638d = str;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0099  */
        /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
        
            if (r12 == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
        
            if (r9.mo6130L(r6) == r0) goto L40;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Object m12358a(C9042a c9042a, C8124i c8124i, AbstractC18775c abstractC18775c) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            C9051d c9051d;
            AbstractC8116f0 f52963c;
            ComponentName componentName;
            String className;
            if (abstractC18775c instanceof C9051d) {
                c9051d = (C9051d) abstractC18775c;
                int i10 = c9051d.f31681c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9051d.f31681c = i10 - Integer.MIN_VALUE;
                } else {
                    c9051d = new C9051d(c9042a, abstractC18775c);
                }
            } else {
                c9051d = new C9051d(c9042a, abstractC18775c);
            }
            C9051d c9051d2 = c9051d;
            Object objM10640b = c9051d2.f31679a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c9051d2.f31681c;
            int i12 = c9042a.f31636b;
            InterfaceC4124r0 interfaceC4124r0 = null;
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(objM10640b);
                } else if (i11 == 2) {
                    C8541r.m11034b(objM10640b);
                    interfaceC4124r0 = (InterfaceC4124r0) objM10640b;
                    if (interfaceC4124r0 == null) {
                        return Unit.f64582a;
                    }
                    c9051d2.f31681c = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM10640b);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(objM10640b);
            GlanceRemoteViewsService glanceRemoteViewsService = c9042a.f31635a;
            AppWidgetProviderInfo appWidgetInfo = AppWidgetManager.getInstance(glanceRemoteViewsService).getAppWidgetInfo(i12);
            if (appWidgetInfo == null || (componentName = appWidgetInfo.provider) == null || (className = componentName.getClassName()) == null) {
                f52963c = null;
            } else {
                Object objNewInstance = Class.forName(className).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver");
                f52963c = ((AbstractC9045a) objNewInstance).getF52963c();
            }
            if (f52963c != null) {
                C9052e c9052e = new C9052e(4, null);
                c9051d2.f31681c = 1;
                objM10640b = f52963c.m10640b(glanceRemoteViewsService, c8124i, null, c9052e, c9051d2);
            } else {
                UnmanagedSessionReceiver.C9044a c9044a = UnmanagedSessionReceiver.f31642a;
                UnmanagedSessionReceiver.C9044a.m12360a(i12);
                if (interfaceC4124r0 == null) {
                    return Unit.f64582a;
                }
                c9051d2.f31681c = 3;
            }
            return enumC18475a;
            InterfaceC4124r0 interfaceC4124r1 = (InterfaceC4124r0) objM10640b;
            if (interfaceC4124r1 == null) {
                UnmanagedSessionReceiver.C9044a c9044a2 = UnmanagedSessionReceiver.f31642a;
                UnmanagedSessionReceiver.C9044a.m12360a(i12);
            } else {
                interfaceC4124r0 = interfaceC4124r1;
            }
            if (interfaceC4124r0 == null) {
                return Unit.f64582a;
            }
            c9051d2.f31681c = 3;
        }

        /* JADX INFO: renamed from: b */
        public final C8097Y0 m12359b() {
            C8097Y0 c8097y0;
            C0859c c0859c = GlanceRemoteViewsService.f31634a;
            int i10 = this.f31636b;
            int i11 = this.f31637c;
            String str = this.f31638d;
            C0859c c0859c2 = GlanceRemoteViewsService.f31634a;
            synchronized (c0859c2) {
                c8097y0 = (C8097Y0) ((LinkedHashMap) c0859c2.f2868a).get(C0859c.m1522c(i10, i11, str));
                if (c8097y0 == null) {
                    c8097y0 = C8097Y0.f28096e;
                }
            }
            return c8097y0;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return m12359b().f28097a.length;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i10) {
            try {
                return m12359b().f28097a[i10];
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
                return m12359b().f28098b[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f31635a.getPackageName(), R.layout.glance_invalid_list_item);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return m12359b().f28100d;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return m12359b().f28099c;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() throws Throwable {
            C4101g.m6222d(C18311f.f58862a, new C9050c(this, null));
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
            C0859c c0859c = GlanceRemoteViewsService.f31634a;
            int i10 = this.f31636b;
            int i11 = this.f31637c;
            String str = this.f31638d;
            C0859c c0859c2 = GlanceRemoteViewsService.f31634a;
            synchronized (c0859c2) {
                ((LinkedHashMap) c0859c2.f2868a).remove(C0859c.m1522c(i10, i11, str));
                Unit unit = Unit.f64582a;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
        }
    }
}
