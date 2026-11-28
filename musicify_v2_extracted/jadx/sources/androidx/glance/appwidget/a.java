package androidx.glance.appwidget;

import Aa.l;
import Aa.m;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Z2.AbstractC2753f0;
import Z2.C2747c0;
import Z2.C2749d0;
import Z2.C2758i;
import Z2.C2761j0;
import Z2.C2775q0;
import Z2.C2778s0;
import Z2.K;
import Z2.k1;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/glance/appwidget/a;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31181b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xj.c f31182a = Y.f13596a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onAppWidgetOptionsChanged$1", f = "GlanceAppWidgetReceiver.kt", l = {BR.footerAction}, m = "invokeSuspend", v = 1)
    public static final class C0359a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31184b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f31186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f31187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Bundle f31188f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0359a(Context context, int i10, Bundle bundle, Continuation<? super C0359a> continuation) {
            super(2, continuation);
            this.f31186d = context;
            this.f31187e = i10;
            this.f31188f = bundle;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0359a c0359a = a.this.new C0359a(this.f31186d, this.f31187e, this.f31188f, continuation);
            c0359a.f31184b = obj;
            return c0359a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0359a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31183a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f31184b;
                this.f31183a = 1;
                if (a.this.c(g10, this.f31186d, this.f31187e, this.f31188f, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onDeleted$1", f = "GlanceAppWidgetReceiver.kt", l = {BR.hideEllipse}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31190b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f31192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int[] f31193e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int[] iArr, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31192d = context;
            this.f31193e = iArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = a.this.new b(this.f31192d, this.f31193e, continuation);
            bVar.f31190b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31189a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f31190b;
                this.f31189a = 1;
                if (a.this.a(g10, this.f31192d, this.f31193e, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onReceive$1$1", f = "GlanceAppWidgetReceiver.kt", l = {BR.isHidden}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31195b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f31197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f31198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f31199f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i10, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f31197d = context;
            this.f31198e = i10;
            this.f31199f = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = a.this.new c(this.f31197d, this.f31198e, this.f31199f, continuation);
            cVar.f31195b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31194a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f31195b;
                this.f31194a = 1;
                if (a.this.b(g10, this.f31197d, this.f31198e, this.f31199f, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onUpdate$1", f = "GlanceAppWidgetReceiver.kt", l = {BR.drawableResId}, m = "invokeSuspend", v = 1)
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31201b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f31203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int[] f31204e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int[] iArr, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f31203d = context;
            this.f31204e = iArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = a.this.new d(this.f31203d, this.f31204e, continuation);
            dVar.f31201b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31200a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f31201b;
                this.f31200a = 1;
                if (a.this.d(g10, this.f31203d, this.f31204e, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$updateManager$1", f = "GlanceAppWidgetReceiver.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend", v = 1)
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f31206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f31207c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f31206b = context;
            this.f31207c = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f31206b, this.f31207c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31205a;
            if (i10 == 0) {
                r.b(obj);
                Context context = this.f31206b;
                a aVar2 = this.f31207c;
                C2761j0 c2761j0 = new C2761j0(context);
                AbstractC2753f0 f51575c = aVar2.getF51576c();
                this.f31205a = 1;
                if (c2761j0.f(aVar2, f51575c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    r.b(obj);
                } catch (Throwable unused) {
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:19:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(Nj.G r7, android.content.Context r8, int[] r9, p150gi.c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof Z2.C2776r0
            if (r0 == 0) goto L13
            r0 = r10
            Z2.r0 r0 = (Z2.C2776r0) r0
            int r1 = r0.f27893g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27893g = r1
            goto L18
        L13:
            Z2.r0 r0 = new Z2.r0
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f27891e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27893g
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r7 = r0.f27890d
            int r8 = r0.f27889c
            int[] r9 = r0.f27888b
            android.content.Context r2 = r0.f27887a
            p020ai.r.b(r10)
            r10 = r9
            r9 = r2
            goto L5e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            p020ai.r.b(r10)
            r6.f(r7, r8)
            int r7 = r9.length
            r10 = 0
            r5 = r9
            r9 = r8
            r8 = r10
            r10 = r5
        L45:
            if (r8 >= r7) goto L60
            r2 = r10[r8]
            Z2.f0 r4 = r6.getF51576c()
            r0.f27887a = r9
            r0.f27888b = r10
            r0.f27889c = r8
            r0.f27890d = r7
            r0.f27893g = r3
            java.lang.Object r2 = r4.a(r9, r2, r0)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            int r8 = r8 + r3
            goto L45
        L60:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.a.a(Nj.G, android.content.Context, int[], gi.c):java.lang.Object");
    }

    public final Object b(G g10, Context context, int i10, String str, i iVar) {
        f(g10, context);
        AbstractC2753f0 f51575c = getF51576c();
        f51575c.getClass();
        Object objB = f51575c.b(context, new C2758i(i10), null, new C2749d0(str, null), iVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objB != aVar) {
            objB = Unit.f62964a;
        }
        return objB == aVar ? objB : Unit.f62964a;
    }

    public final Object c(G g10, Context context, int i10, Bundle bundle, i iVar) {
        Object objB;
        f(g10, context);
        AbstractC2753f0 f51575c = getF51576c();
        if ((f51575c.c() instanceof k1.c) || ((Build.VERSION.SDK_INT > 31 && (f51575c.c() instanceof k1.b)) || (objB = f51575c.b(context, new C2758i(i10), bundle, new C2747c0(bundle, null), iVar)) != p129fi.a.COROUTINE_SUSPENDED)) {
            objB = Unit.f62964a;
        }
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public final Object d(G g10, Context context, int[] iArr, i iVar) throws Throwable {
        f(g10, context);
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(C1699g.a(g10, null, null, new C2778s0(this, context, i10, null), 3));
        }
        Object objD = G.b.d(arrayList, iVar);
        return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC2753f0 getF51576c();

    public final void f(G g10, Context context) {
        C1699g.c(g10, null, null, new e(context, this, null), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle bundle) {
        if (androidx.glance.appwidget.b.a(context, new C2775q0(this, i10, bundle, 0))) {
            return;
        }
        K.a(this, this.f31182a, new C0359a(context, i10, bundle, null));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        if (androidx.glance.appwidget.b.a(context, new l(this, 2, iArr))) {
            return;
        }
        K.a(this, this.f31182a, new b(context, iArr, null));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008a A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009d A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a aVar;
        Context context2;
        AppWidgetManager appWidgetManager;
        String packageName;
        String canonicalName;
        ComponentName componentName;
        int[] appWidgetIds;
        try {
            String action = intent.getAction();
            if (action == null) {
                aVar = this;
                context2 = context;
            } else {
                int iHashCode = action.hashCode();
                if (iHashCode == -19011148) {
                    aVar = this;
                    context2 = context;
                    if (!action.equals("android.intent.action.LOCALE_CHANGED")) {
                    }
                    appWidgetManager = AppWidgetManager.getInstance(context2);
                    packageName = context2.getPackageName();
                    canonicalName = aVar.getClass().getCanonicalName();
                    if (canonicalName != null) {
                        throw new IllegalStateException("no canonical name");
                    }
                    componentName = new ComponentName(packageName, canonicalName);
                    if (intent.hasExtra("appWidgetIds")) {
                        appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                        kotlin.jvm.internal.l.d(appWidgetIds);
                    } else {
                        appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                    }
                    aVar.onUpdate(context2, appWidgetManager, appWidgetIds);
                    return;
                }
                if (iHashCode == 649033583) {
                    aVar = this;
                    context2 = context;
                    if (!action.equals("androidx.glance.appwidget.action.DEBUG_UPDATE")) {
                    }
                    appWidgetManager = AppWidgetManager.getInstance(context2);
                    packageName = context2.getPackageName();
                    canonicalName = aVar.getClass().getCanonicalName();
                    if (canonicalName != null) {
                        throw new IllegalStateException("no canonical name");
                    }
                    componentName = new ComponentName(packageName, canonicalName);
                    if (intent.hasExtra("appWidgetIds")) {
                        appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                        kotlin.jvm.internal.l.d(appWidgetIds);
                    } else {
                        appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                    }
                    aVar.onUpdate(context2, appWidgetManager, appWidgetIds);
                    return;
                }
                if (iHashCode == 1989767543 && action.equals("ACTION_TRIGGER_LAMBDA")) {
                    final String stringExtra = intent.getStringExtra("EXTRA_ACTION_KEY");
                    if (stringExtra == null) {
                        throw new IllegalStateException("Intent is missing ActionKey extra");
                    }
                    final int intExtra = intent.getIntExtra("EXTRA_APPWIDGET_ID", -1);
                    if (intExtra == -1) {
                        throw new IllegalStateException("Intent is missing AppWidgetId extra");
                    }
                    if (androidx.glance.appwidget.b.a(context, new p308oi.l() { // from class: Z2.p0
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            c3.b.a aVar2 = (c3.b.a) obj;
                            int i10 = androidx.glance.appwidget.a.f31181b;
                            c3.b.c.a aVarY = c3.b.c.y();
                            String canonicalName2 = this.f27863a.getClass().getCanonicalName();
                            aVarY.f();
                            c3.b.c.r((c3.b.c) aVarY.f31385b, canonicalName2);
                            aVarY.f();
                            c3.b.c.s((c3.b.c) aVarY.f31385b, intExtra);
                            aVarY.f();
                            c3.b.c.t((c3.b.c) aVarY.f31385b, stringExtra);
                            c3.b.c cVarC = aVarY.c();
                            aVar2.f();
                            p049c3.b.u((p049c3.b) aVar2.f31385b, cVarC);
                            return Unit.f62964a;
                        }
                    })) {
                        return;
                    }
                    K.a(this, this.f31182a, new c(context, intExtra, stringExtra, null));
                    return;
                }
                aVar = this;
                context2 = context;
            }
            super.onReceive(context2, intent);
        } catch (Throwable unused) {
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (androidx.glance.appwidget.b.a(context, new m(this, 3, iArr))) {
            return;
        }
        K.a(this, this.f31182a, new d(context, iArr, null));
    }
}
