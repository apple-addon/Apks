package androidx.glance.appwidget;

import Nj.C1699g;
import Z2.Y0;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import p108ei.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GlanceRemoteViewsService extends RemoteViewsService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dg.c f31171a = new Dg.c();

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
        return new a(this, intExtra, intExtra2, stringExtra);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final GlanceRemoteViewsService f31172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31174c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f31175d;

        public a(GlanceRemoteViewsService glanceRemoteViewsService, int i10, int i11, String str) {
            this.f31172a = glanceRemoteViewsService;
            this.f31173b = i10;
            this.f31174c = i11;
            this.f31175d = str;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0099  */
        /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
        
            if (r12 == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
        
            if (r9.L(r6) == r0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object a(androidx.glance.appwidget.GlanceRemoteViewsService.a r10, Z2.C2758i r11, p150gi.c r12) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
            /*
                boolean r0 = r12 instanceof androidx.glance.appwidget.d
                if (r0 == 0) goto L14
                r0 = r12
                androidx.glance.appwidget.d r0 = (androidx.glance.appwidget.d) r0
                int r1 = r0.f31218c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.f31218c = r1
            L12:
                r6 = r0
                goto L1a
            L14:
                androidx.glance.appwidget.d r0 = new androidx.glance.appwidget.d
                r0.<init>(r10, r12)
                goto L12
            L1a:
                java.lang.Object r12 = r6.f31216a
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f31218c
                int r7 = r10.f31173b
                r8 = 3
                r2 = 1
                r9 = 0
                if (r1 == 0) goto L46
                if (r1 == r2) goto L42
                r10 = 2
                if (r1 == r10) goto L3b
                if (r1 != r8) goto L33
                p020ai.r.b(r12)
                goto La9
            L33:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3b:
                p020ai.r.b(r12)
                r9 = r12
                Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
                goto L9e
            L42:
                p020ai.r.b(r12)
                goto L92
            L46:
                p020ai.r.b(r12)
                androidx.glance.appwidget.GlanceRemoteViewsService r10 = r10.f31172a
                android.appwidget.AppWidgetManager r12 = android.appwidget.AppWidgetManager.getInstance(r10)
                android.appwidget.AppWidgetProviderInfo r12 = r12.getAppWidgetInfo(r7)
                if (r12 == 0) goto L7d
                android.content.ComponentName r12 = r12.provider
                if (r12 == 0) goto L7d
                java.lang.String r12 = r12.getClassName()
                if (r12 == 0) goto L7d
                java.lang.Class r12 = java.lang.Class.forName(r12)
                r1 = 0
                java.lang.Class[] r3 = new java.lang.Class[r1]
                java.lang.reflect.Constructor r12 = r12.getDeclaredConstructor(r3)
                java.lang.Object[] r1 = new java.lang.Object[r1]
                java.lang.Object r12 = r12.newInstance(r1)
                java.lang.String r1 = "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver"
                kotlin.jvm.internal.l.e(r12, r1)
                androidx.glance.appwidget.a r12 = (androidx.glance.appwidget.a) r12
                Z2.f0 r12 = r12.getF51575c()
                r1 = r12
                goto L7e
            L7d:
                r1 = r9
            L7e:
                if (r1 == 0) goto L99
                androidx.glance.appwidget.e r5 = new androidx.glance.appwidget.e
                r12 = 4
                r5.<init>(r12, r9)
                r6.f31218c = r2
                r4 = 0
                r2 = r10
                r3 = r11
                java.lang.Object r12 = r1.b(r2, r3, r4, r5, r6)
                if (r12 != r0) goto L92
                goto La8
            L92:
                Nj.r0 r12 = (Nj.InterfaceC1721r0) r12
                if (r12 != 0) goto L97
                goto L99
            L97:
                r9 = r12
                goto L9e
            L99:
                androidx.glance.appwidget.UnmanagedSessionReceiver$a r10 = androidx.glance.appwidget.UnmanagedSessionReceiver.f31179a
                androidx.glance.appwidget.UnmanagedSessionReceiver.a.a(r7)
            L9e:
                if (r9 == 0) goto Lac
                r6.f31218c = r8
                java.lang.Object r10 = r9.L(r6)
                if (r10 != r0) goto La9
            La8:
                return r0
            La9:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Lac:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.GlanceRemoteViewsService.a.a(androidx.glance.appwidget.GlanceRemoteViewsService$a, Z2.i, gi.c):java.lang.Object");
        }

        public final Y0 b() {
            Y0 y10;
            Dg.c cVar = GlanceRemoteViewsService.f31171a;
            int i10 = this.f31173b;
            int i11 = this.f31174c;
            String str = this.f31175d;
            Dg.c cVar2 = GlanceRemoteViewsService.f31171a;
            synchronized (cVar2) {
                y10 = (Y0) ((LinkedHashMap) cVar2.f2866a).get(Dg.c.c(i10, i11, str));
                if (y10 == null) {
                    y10 = Y0.f27704e;
                }
            }
            return y10;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return b().f27705a.length;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i10) {
            try {
                return b().f27705a[i10];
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
                return b().f27706b[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f31172a.getPackageName(), R.layout.glance_invalid_list_item);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return b().f27708d;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return b().f27707c;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() throws Throwable {
            C1699g.d(f.f57341a, new c(this, null));
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
            Dg.c cVar = GlanceRemoteViewsService.f31171a;
            int i10 = this.f31173b;
            int i11 = this.f31174c;
            String str = this.f31175d;
            Dg.c cVar2 = GlanceRemoteViewsService.f31171a;
            synchronized (cVar2) {
                ((LinkedHashMap) cVar2.f2866a).remove(Dg.c.c(i10, i11, str));
                Unit unit = Unit.f62964a;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
        }
    }
}
