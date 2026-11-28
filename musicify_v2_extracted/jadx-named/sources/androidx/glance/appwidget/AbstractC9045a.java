package androidx.glance.appwidget;

import ai.C8541r;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.glance.appwidget.AbstractC9045a;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0106l;
import p010Aa.C0107m;
import p129G.C1477b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p520Z2.AbstractC8116f0;
import p520Z2.C8069K;
import p520Z2.C8107c0;
import p520Z2.C8110d0;
import p520Z2.C8124i;
import p520Z2.C8128j0;
import p520Z2.C8149q0;
import p520Z2.C8155s0;
import p520Z2.InterfaceC8132k1;
import p574c3.C10122b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.glance.appwidget.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/glance/appwidget/a;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC9045a extends AppWidgetProvider {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f31644b = 0;

    /* JADX INFO: renamed from: a */
    public final C7858c f31645a = C4087Y.f13770a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onAppWidgetOptionsChanged$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31646a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31647b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f31649d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f31650e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Bundle f31651f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i10, Bundle bundle, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31649d = context;
            this.f31650e = i10;
            this.f31651f = bundle;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = AbstractC9045a.this.new a(this.f31649d, this.f31650e, this.f31651f, continuation);
            aVar.f31647b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31646a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f31647b;
                this.f31646a = 1;
                if (AbstractC9045a.this.m12363c(interfaceC4052G, this.f31649d, this.f31650e, this.f31651f, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onDeleted$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31652a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31653b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f31655d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int[] f31656e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int[] iArr, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31655d = context;
            this.f31656e = iArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = AbstractC9045a.this.new b(this.f31655d, this.f31656e, continuation);
            bVar.f31653b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31652a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f31653b;
                this.f31652a = 1;
                if (AbstractC9045a.this.m12361a(interfaceC4052G, this.f31655d, this.f31656e, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onReceive$1$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.isHidden}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31657a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31658b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f31660d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f31661e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f31662f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i10, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f31660d = context;
            this.f31661e = i10;
            this.f31662f = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = AbstractC9045a.this.new c(this.f31660d, this.f31661e, this.f31662f, continuation);
            cVar.f31658b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31657a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f31658b;
                this.f31657a = 1;
                if (AbstractC9045a.this.m12362b(interfaceC4052G, this.f31660d, this.f31661e, this.f31662f, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onUpdate$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.drawableResId}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31663a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31664b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f31666d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int[] f31667e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int[] iArr, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f31666d = context;
            this.f31667e = iArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = AbstractC9045a.this.new d(this.f31666d, this.f31667e, continuation);
            dVar.f31664b = obj;
            return dVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31663a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f31664b;
                this.f31663a = 1;
                if (AbstractC9045a.this.m12364d(interfaceC4052G, this.f31666d, this.f31667e, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$updateManager$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31668a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f31669b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC9045a f31670c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, AbstractC9045a abstractC9045a, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f31669b = context;
            this.f31670c = abstractC9045a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f31669b, this.f31670c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31668a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Context context = this.f31669b;
                AbstractC9045a abstractC9045a = this.f31670c;
                C8128j0 c8128j0 = new C8128j0(context);
                AbstractC8116f0 f52963c = abstractC9045a.getF52964c();
                this.f31668a = 1;
                if (c8128j0.m10653f(abstractC9045a, f52963c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    C8541r.m11034b(obj);
                } catch (Throwable unused) {
                }
            }
            return Unit.f64582a;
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
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m12361a(p292Nj.InterfaceC4052G r7, android.content.Context r8, int[] r9, gi.AbstractC18775c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p520Z2.C8152r0
            if (r0 == 0) goto L13
            r0 = r10
            Z2.r0 r0 = (p520Z2.C8152r0) r0
            int r1 = r0.f28287g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f28287g = r1
            goto L18
        L13:
            Z2.r0 r0 = new Z2.r0
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f28285e
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f28287g
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r7 = r0.f28284d
            int r8 = r0.f28283c
            int[] r9 = r0.f28282b
            android.content.Context r2 = r0.f28281a
            ai.C8541r.m11034b(r10)
            r10 = r9
            r9 = r2
            goto L5e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            ai.C8541r.m11034b(r10)
            r6.m12366f(r7, r8)
            int r7 = r9.length
            r10 = 0
            r5 = r9
            r9 = r8
            r8 = r10
            r10 = r5
        L45:
            if (r8 >= r7) goto L60
            r2 = r10[r8]
            Z2.f0 r4 = r6.getF52964c()
            r0.f28281a = r9
            r0.f28282b = r10
            r0.f28283c = r8
            r0.f28284d = r7
            r0.f28287g = r3
            java.lang.Object r2 = r4.m10639a(r9, r2, r0)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            int r8 = r8 + r3
            goto L45
        L60:
            kotlin.Unit r6 = kotlin.Unit.f64582a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.AbstractC9045a.m12361a(Nj.G, android.content.Context, int[], gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final Object m12362b(InterfaceC4052G interfaceC4052G, Context context, int i10, String str, AbstractC18781i abstractC18781i) {
        m12366f(interfaceC4052G, context);
        AbstractC8116f0 f52963c = getF52964c();
        f52963c.getClass();
        Object objM10640b = f52963c.m10640b(context, new C8124i(i10), null, new C8110d0(str, null), abstractC18781i);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM10640b != enumC18475a) {
            objM10640b = Unit.f64582a;
        }
        return objM10640b == enumC18475a ? objM10640b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m12363c(InterfaceC4052G interfaceC4052G, Context context, int i10, Bundle bundle, AbstractC18781i abstractC18781i) {
        Object objM10640b;
        m12366f(interfaceC4052G, context);
        AbstractC8116f0 f52963c = getF52964c();
        if ((f52963c.mo10641c() instanceof InterfaceC8132k1.c) || ((Build.VERSION.SDK_INT > 31 && (f52963c.mo10641c() instanceof InterfaceC8132k1.b)) || (objM10640b = f52963c.m10640b(context, new C8124i(i10), bundle, new C8107c0(bundle, null), abstractC18781i)) != EnumC18475a.COROUTINE_SUSPENDED)) {
            objM10640b = Unit.f64582a;
        }
        return objM10640b == EnumC18475a.COROUTINE_SUSPENDED ? objM10640b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m12364d(InterfaceC4052G interfaceC4052G, Context context, int[] iArr, AbstractC18781i abstractC18781i) throws Throwable {
        m12366f(interfaceC4052G, context);
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(C4101g.m6219a(interfaceC4052G, null, null, new C8155s0(this, context, i10, null), 3));
        }
        Object objM2530d = C1477b.m2530d(arrayList, abstractC18781i);
        return objM2530d == EnumC18475a.COROUTINE_SUSPENDED ? objM2530d : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC8116f0 getF52964c();

    /* JADX INFO: renamed from: f */
    public final void m12366f(InterfaceC4052G interfaceC4052G, Context context) {
        C4101g.m6221c(interfaceC4052G, null, null, new e(context, this, null), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle bundle) {
        if (C9049b.m12374a(context, new C8149q0(this, i10, bundle, 0))) {
            return;
        }
        C8069K.m10617a(this, this.f31645a, new a(context, i10, bundle, null));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        if (C9049b.m12374a(context, new C0106l(this, 2, iArr))) {
            return;
        }
        C8069K.m10617a(this, this.f31645a, new b(context, iArr, null));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008a A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009d A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0008, B:12:0x001f, B:15:0x0028, B:17:0x0030, B:19:0x0039, B:21:0x0044, B:23:0x0052, B:24:0x0059, B:25:0x005a, B:26:0x0061, B:27:0x0062, B:43:0x00ad, B:33:0x0078, B:35:0x008a, B:37:0x0095, B:39:0x00a1, B:38:0x009d, B:41:0x00a5, B:42:0x00ac, B:30:0x006d), top: B:46:0x0002 }] */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC9045a abstractC9045a;
        Context context2;
        AppWidgetManager appWidgetManager;
        String packageName;
        String canonicalName;
        ComponentName componentName;
        int[] appWidgetIds;
        try {
            String action = intent.getAction();
            if (action == null) {
                abstractC9045a = this;
                context2 = context;
            } else {
                int iHashCode = action.hashCode();
                if (iHashCode == -19011148) {
                    abstractC9045a = this;
                    context2 = context;
                    if (!action.equals("android.intent.action.LOCALE_CHANGED")) {
                    }
                    appWidgetManager = AppWidgetManager.getInstance(context2);
                    packageName = context2.getPackageName();
                    canonicalName = abstractC9045a.getClass().getCanonicalName();
                    if (canonicalName != null) {
                        throw new IllegalStateException("no canonical name");
                    }
                    componentName = new ComponentName(packageName, canonicalName);
                    if (intent.hasExtra("appWidgetIds")) {
                        appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                        C19981l.m26522d(appWidgetIds);
                    } else {
                        appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                    }
                    abstractC9045a.onUpdate(context2, appWidgetManager, appWidgetIds);
                    return;
                }
                if (iHashCode == 649033583) {
                    abstractC9045a = this;
                    context2 = context;
                    if (!action.equals("androidx.glance.appwidget.action.DEBUG_UPDATE")) {
                    }
                    appWidgetManager = AppWidgetManager.getInstance(context2);
                    packageName = context2.getPackageName();
                    canonicalName = abstractC9045a.getClass().getCanonicalName();
                    if (canonicalName != null) {
                        throw new IllegalStateException("no canonical name");
                    }
                    componentName = new ComponentName(packageName, canonicalName);
                    if (intent.hasExtra("appWidgetIds")) {
                        appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                        C19981l.m26522d(appWidgetIds);
                    } else {
                        appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                    }
                    abstractC9045a.onUpdate(context2, appWidgetManager, appWidgetIds);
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
                    if (C9049b.m12374a(context, new InterfaceC21233l() { // from class: Z2.p0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            C10122b.a aVar = (C10122b.a) obj;
                            int i10 = AbstractC9045a.f31644b;
                            C10122b.c.a aVarM14613y = C10122b.c.m14613y();
                            String canonicalName2 = this.f28257a.getClass().getCanonicalName();
                            aVarM14613y.m12760f();
                            C10122b.c.m14609r((C10122b.c) aVarM14613y.f31850b, canonicalName2);
                            aVarM14613y.m12760f();
                            C10122b.c.m14610s((C10122b.c) aVarM14613y.f31850b, intExtra);
                            aVarM14613y.m12760f();
                            C10122b.c.m14611t((C10122b.c) aVarM14613y.f31850b, stringExtra);
                            C10122b.c cVarM12758c = aVarM14613y.m12758c();
                            aVar.m12760f();
                            C10122b.m14587u((C10122b) aVar.f31850b, cVarM12758c);
                            return Unit.f64582a;
                        }
                    })) {
                        return;
                    }
                    C8069K.m10617a(this, this.f31645a, new c(context, intExtra, stringExtra, null));
                    return;
                }
                abstractC9045a = this;
                context2 = context;
            }
            super.onReceive(context2, intent);
        } catch (Throwable unused) {
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (C9049b.m12374a(context, new C0107m(this, 3, iArr))) {
            return;
        }
        C8069K.m10617a(this, this.f31645a, new d(context, iArr, null));
    }
}
