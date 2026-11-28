package com.apple.android.music.widget;

import C4.f;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import Qj.C1824b0;
import Qj.y0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p202ja.h1;
import p263mc.O;
import p263mc.P;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\b'\u0018\u0000 *2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¤@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR+\u0010#\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR/\u0010)\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e8G@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelections", "saveAndFinish", "()V", "", "appWidgetId", "I", "getAppWidgetId", "()I", "", "<set-?>", "useDeviceTheme$delegate", "Lz0/t0;", "getUseDeviceTheme", "()Z", "setUseDeviceTheme", "(Z)V", "useDeviceTheme", "vibrantBackgroundAllowed$delegate", "getVibrantBackgroundAllowed", "setVibrantBackgroundAllowed", "vibrantBackgroundAllowed", "previewReady$delegate", "getPreviewReady", "setPreviewReady", "previewReady", "previewTitleRes$delegate", "getPreviewTitleRes", "()Ljava/lang/Integer;", "setPreviewTitleRes", "(Ljava/lang/Integer;)V", "previewTitleRes", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WidgetConfigViewModel extends AndroidViewModel {
    public static final int $stable = 0;
    private static final long PREVIEW_TIMEOUT_MS = 3000;
    private static final String TAG = "WidgetConfigViewModel";
    private final int appWidgetId;

    /* JADX INFO: renamed from: previewReady$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewReady;

    /* JADX INFO: renamed from: previewTitleRes$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewTitleRes;

    /* JADX INFO: renamed from: useDeviceTheme$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 useDeviceTheme;

    /* JADX INFO: renamed from: vibrantBackgroundAllowed$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 vibrantBackgroundAllowed;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.WidgetConfigViewModel$2", f = "WidgetConfigViewModel.kt", l = {67, 71, 81}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WidgetConfigViewModel f51579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51581c;

        /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.widget.WidgetConfigViewModel$2$timeoutJob$1", f = "WidgetConfigViewModel.kt", l = {76}, m = "invokeSuspend")
        public static final class C0621a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WidgetConfigViewModel f51584b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0621a(WidgetConfigViewModel widgetConfigViewModel, Continuation<? super C0621a> continuation) {
                super(2, continuation);
                this.f51584b = widgetConfigViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0621a(this.f51584b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0621a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f51583a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f51583a = 1;
                    if (S.b(WidgetConfigViewModel.PREVIEW_TIMEOUT_MS, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                this.f51584b.setPreviewReady(true);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = WidgetConfigViewModel.this.new a(continuation);
            aVar.f51581c = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x009a  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            G g10;
            WidgetConfigViewModel widgetConfigViewModel;
            WidgetConfigViewModel widgetConfigViewModel2;
            G g11;
            J0 j0C;
            Throwable th2;
            InterfaceC1721r0 interfaceC1721r0;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51580b;
            WidgetConfigViewModel widgetConfigViewModel3 = WidgetConfigViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g12 = (G) this.f51581c;
                O2.e.a<String> aVar2 = h1.f60826a;
                this.f51581c = g12;
                this.f51579a = widgetConfigViewModel3;
                this.f51580b = 1;
                Object objV = Q0.v(h1.c().c(h1.f60827b, Boolean.FALSE), this);
                if (objV != aVar) {
                    g10 = g12;
                    obj = objV;
                    widgetConfigViewModel = widgetConfigViewModel3;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1721r0 = (InterfaceC1721r0) this.f51581c;
                    try {
                        r.b(obj);
                        interfaceC1721r0.a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        return Unit.f62964a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC1721r0.a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        throw th2;
                    }
                }
                widgetConfigViewModel2 = this.f51579a;
                g11 = (G) this.f51581c;
                r.b(obj);
                widgetConfigViewModel2.setVibrantBackgroundAllowed(((Boolean) obj).booleanValue());
                j0C = C1699g.c(g11, null, null, new C0621a(widgetConfigViewModel3, null), 3);
                try {
                    this.f51581c = j0C;
                    this.f51579a = null;
                    this.f51580b = 3;
                    if (widgetConfigViewModel3.loadPreview(this) != aVar) {
                        interfaceC1721r0 = j0C;
                        interfaceC1721r0.a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        return Unit.f62964a;
                    }
                    return aVar;
                } catch (Throwable th4) {
                    th2 = th4;
                    interfaceC1721r0 = j0C;
                    interfaceC1721r0.a(null);
                    widgetConfigViewModel3.setPreviewReady(true);
                    throw th2;
                }
            }
            widgetConfigViewModel = this.f51579a;
            g10 = (G) this.f51581c;
            r.b(obj);
            widgetConfigViewModel.setUseDeviceTheme(((Boolean) obj).booleanValue());
            C1824b0 c1824b0A = h1.a();
            this.f51581c = g10;
            this.f51579a = widgetConfigViewModel3;
            this.f51580b = 2;
            obj = Q0.v(c1824b0A, this);
            if (obj != aVar) {
                widgetConfigViewModel2 = widgetConfigViewModel3;
                g11 = g10;
                widgetConfigViewModel2.setVibrantBackgroundAllowed(((Boolean) obj).booleanValue());
                j0C = C1699g.c(g11, null, null, new C0621a(widgetConfigViewModel3, null), 3);
                this.f51581c = j0C;
                this.f51579a = null;
                this.f51580b = 3;
                if (widgetConfigViewModel3.loadPreview(this) != aVar) {
                    interfaceC1721r0 = j0C;
                    interfaceC1721r0.a(null);
                    widgetConfigViewModel3.setPreviewReady(true);
                    return Unit.f62964a;
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.WidgetConfigViewModel$saveAndFinish$1", f = "WidgetConfigViewModel.kt", l = {114}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51585a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WidgetConfigViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51585a;
            if (i10 == 0) {
                r.b(obj);
                this.f51585a = 1;
                if (WidgetConfigViewModel.this.saveSelections(this) == aVar) {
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
    public static final class d extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WidgetConfigViewModel f51587a;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(WidgetConfigViewModel widgetConfigViewModel) {
            D.a aVar = D.a.f13561a;
            this.f51587a = widgetConfigViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = WidgetConfigViewModel.TAG;
            this.f51587a.setPreviewReady(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        Integer num = (Integer) savedStateHandle.a("appWidgetId");
        int iIntValue = num != null ? num.intValue() : 0;
        this.appWidgetId = iIntValue;
        Boolean bool = Boolean.FALSE;
        this.useDeviceTheme = f.h(bool);
        this.vibrantBackgroundAllowed = f.h(Boolean.TRUE);
        this.previewReady = f.h(bool);
        if (iIntValue != 0) {
            C1699g.c(c0.a(this), new d(this), null, new a(null), 2);
        }
        this.previewTitleRes = f.h(null);
    }

    public static Object saveSelections$suspendImpl(WidgetConfigViewModel widgetConfigViewModel, Continuation<? super Unit> continuation) {
        h1.d(widgetConfigViewModel.getVibrantBackgroundAllowed());
        O o10 = O.f65263a;
        boolean useDeviceTheme = widgetConfigViewModel.getUseDeviceTheme();
        o10.getClass();
        y0 y0Var = O.f65275n;
        Boolean boolValueOf = Boolean.valueOf(useDeviceTheme);
        y0Var.getClass();
        y0Var.j(null, boolValueOf);
        h1.c().h(h1.f60827b, Boolean.valueOf(useDeviceTheme));
        O.l();
        return Unit.f62964a;
    }

    public final int getAppWidgetId() {
        return this.appWidgetId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getPreviewReady() {
        return ((Boolean) this.previewReady.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewTitleRes() {
        return (Integer) this.previewTitleRes.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getUseDeviceTheme() {
        return ((Boolean) this.useDeviceTheme.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getVibrantBackgroundAllowed() {
        return ((Boolean) this.vibrantBackgroundAllowed.getValue()).booleanValue();
    }

    public abstract Object loadPreview(Continuation<? super Unit> continuation);

    public final void saveAndFinish() {
        O o10 = O.f65263a;
        c cVar = new c(null);
        o10.getClass();
        J0 j10 = O.f65265c;
        if (j10 != null) {
            j10.a(null);
        }
        O.f65265c = C1699g.c(O.f65266d, new P(D.a.f13561a), null, cVar, 2);
    }

    public Object saveSelections(Continuation<? super Unit> continuation) {
        return saveSelections$suspendImpl(this, continuation);
    }

    public final void setPreviewReady(boolean z10) {
        this.previewReady.setValue(Boolean.valueOf(z10));
    }

    public final void setPreviewTitleRes(Integer num) {
        this.previewTitleRes.setValue(num);
    }

    public final void setUseDeviceTheme(boolean z10) {
        this.useDeviceTheme.setValue(Boolean.valueOf(z10));
    }

    public final void setVibrantBackgroundAllowed(boolean z10) {
        this.vibrantBackgroundAllowed.setValue(Boolean.valueOf(z10));
    }
}
