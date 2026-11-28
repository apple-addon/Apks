package com.apple.android.music.widget;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import mc.C20619P;
import p048C4.C0558f;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p296O2.AbstractC4310e;
import p355Qj.C4855b0;
import p355Qj.C4901y0;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19439h1;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\b'\u0018\u0000 *2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¤@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR+\u0010#\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR/\u0010)\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e8G@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelections", "saveAndFinish", "()V", "", "appWidgetId", "I", "getAppWidgetId", "()I", "", "<set-?>", "useDeviceTheme$delegate", "Lz0/t0;", "getUseDeviceTheme", "()Z", "setUseDeviceTheme", "(Z)V", "useDeviceTheme", "vibrantBackgroundAllowed$delegate", "getVibrantBackgroundAllowed", "setVibrantBackgroundAllowed", "vibrantBackgroundAllowed", "previewReady$delegate", "getPreviewReady", "setPreviewReady", "previewReady", "previewTitleRes$delegate", "getPreviewTitleRes", "()Ljava/lang/Integer;", "setPreviewTitleRes", "(Ljava/lang/Integer;)V", "previewTitleRes", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class WidgetConfigViewModel extends AndroidViewModel {
    public static final int $stable = 0;
    private static final long PREVIEW_TIMEOUT_MS = 3000;
    private static final String TAG = "WidgetConfigViewModel";
    private final int appWidgetId;

    /* JADX INFO: renamed from: previewReady$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewReady;

    /* JADX INFO: renamed from: previewTitleRes$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewTitleRes;

    /* JADX INFO: renamed from: useDeviceTheme$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 useDeviceTheme;

    /* JADX INFO: renamed from: vibrantBackgroundAllowed$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 vibrantBackgroundAllowed;

    /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetConfigViewModel$2", m24904f = "WidgetConfigViewModel.kt", m24905l = {67, 71, 81}, m24906m = "invokeSuspend")
    public static final class C15625a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public WidgetConfigViewModel f52967a;

        /* JADX INFO: renamed from: b */
        public int f52968b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f52969c;

        /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetConfigViewModel$2$timeoutJob$1", m24904f = "WidgetConfigViewModel.kt", m24905l = {76}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f52971a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WidgetConfigViewModel f52972b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(WidgetConfigViewModel widgetConfigViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f52972b = widgetConfigViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f52972b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f52971a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f52971a = 1;
                    if (C4075S.m6178b(WidgetConfigViewModel.PREVIEW_TIMEOUT_MS, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                this.f52972b.setPreviewReady(true);
                return Unit.f64582a;
            }
        }

        public C15625a(Continuation<? super C15625a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15625a c15625a = WidgetConfigViewModel.this.new C15625a(continuation);
            c15625a.f52969c = obj;
            return c15625a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15625a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x009a  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4052G interfaceC4052G;
            WidgetConfigViewModel widgetConfigViewModel;
            WidgetConfigViewModel widgetConfigViewModel2;
            InterfaceC4052G interfaceC4052G2;
            C4059J0 c4059j0M6221c;
            Throwable th2;
            InterfaceC4124r0 interfaceC4124r0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52968b;
            WidgetConfigViewModel widgetConfigViewModel3 = WidgetConfigViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f52969c;
                AbstractC4310e.a<String> aVar = C19439h1.f62409a;
                this.f52969c = interfaceC4052G3;
                this.f52967a = widgetConfigViewModel3;
                this.f52968b = 1;
                Object objM16692v = C12947Q0.m16692v(C19439h1.m25787c().m25678c(C19439h1.f62410b, Boolean.FALSE), this);
                if (objM16692v != enumC18475a) {
                    interfaceC4052G = interfaceC4052G3;
                    obj = objM16692v;
                    widgetConfigViewModel = widgetConfigViewModel3;
                }
                return enumC18475a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4124r0 = (InterfaceC4124r0) this.f52969c;
                    try {
                        C8541r.m11034b(obj);
                        interfaceC4124r0.mo6132a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        return Unit.f64582a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC4124r0.mo6132a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        throw th2;
                    }
                }
                widgetConfigViewModel2 = this.f52967a;
                interfaceC4052G2 = (InterfaceC4052G) this.f52969c;
                C8541r.m11034b(obj);
                widgetConfigViewModel2.setVibrantBackgroundAllowed(((Boolean) obj).booleanValue());
                c4059j0M6221c = C4101g.m6221c(interfaceC4052G2, null, null, new a(widgetConfigViewModel3, null), 3);
                try {
                    this.f52969c = c4059j0M6221c;
                    this.f52967a = null;
                    this.f52968b = 3;
                    if (widgetConfigViewModel3.loadPreview(this) != enumC18475a) {
                        interfaceC4124r0 = c4059j0M6221c;
                        interfaceC4124r0.mo6132a(null);
                        widgetConfigViewModel3.setPreviewReady(true);
                        return Unit.f64582a;
                    }
                    return enumC18475a;
                } catch (Throwable th4) {
                    th2 = th4;
                    interfaceC4124r0 = c4059j0M6221c;
                    interfaceC4124r0.mo6132a(null);
                    widgetConfigViewModel3.setPreviewReady(true);
                    throw th2;
                }
            }
            widgetConfigViewModel = this.f52967a;
            interfaceC4052G = (InterfaceC4052G) this.f52969c;
            C8541r.m11034b(obj);
            widgetConfigViewModel.setUseDeviceTheme(((Boolean) obj).booleanValue());
            C4855b0 c4855b0M25785a = C19439h1.m25785a();
            this.f52969c = interfaceC4052G;
            this.f52967a = widgetConfigViewModel3;
            this.f52968b = 2;
            obj = C12947Q0.m16692v(c4855b0M25785a, this);
            if (obj != enumC18475a) {
                widgetConfigViewModel2 = widgetConfigViewModel3;
                interfaceC4052G2 = interfaceC4052G;
                widgetConfigViewModel2.setVibrantBackgroundAllowed(((Boolean) obj).booleanValue());
                c4059j0M6221c = C4101g.m6221c(interfaceC4052G2, null, null, new a(widgetConfigViewModel3, null), 3);
                this.f52969c = c4059j0M6221c;
                this.f52967a = null;
                this.f52968b = 3;
                if (widgetConfigViewModel3.loadPreview(this) != enumC18475a) {
                    interfaceC4124r0 = c4059j0M6221c;
                    interfaceC4124r0.mo6132a(null);
                    widgetConfigViewModel3.setPreviewReady(true);
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetConfigViewModel$saveAndFinish$1", m24904f = "WidgetConfigViewModel.kt", m24905l = {114}, m24906m = "invokeSuspend")
    public static final class C15627c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52973a;

        public C15627c(Continuation<? super C15627c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WidgetConfigViewModel.this.new C15627c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15627c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52973a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f52973a = 1;
                if (WidgetConfigViewModel.this.saveSelections(this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15628d extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WidgetConfigViewModel f52975a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15628d(WidgetConfigViewModel widgetConfigViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f52975a = widgetConfigViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = WidgetConfigViewModel.TAG;
            this.f52975a.setPreviewReady(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        Integer num = (Integer) savedStateHandle.m12790a("appWidgetId");
        int iIntValue = num != null ? num.intValue() : 0;
        this.appWidgetId = iIntValue;
        Boolean bool = Boolean.FALSE;
        this.useDeviceTheme = C0558f.m1093h(bool);
        this.vibrantBackgroundAllowed = C0558f.m1093h(Boolean.TRUE);
        this.previewReady = C0558f.m1093h(bool);
        if (iIntValue != 0) {
            C4101g.m6221c(C9161c0.m12808a(this), new C15628d(this), null, new C15625a(null), 2);
        }
        this.previewTitleRes = C0558f.m1093h(null);
    }

    public static Object saveSelections$suspendImpl(WidgetConfigViewModel widgetConfigViewModel, Continuation<? super Unit> continuation) {
        C19439h1.m25788d(widgetConfigViewModel.getVibrantBackgroundAllowed());
        C20618O c20618o = C20618O.f66915a;
        boolean useDeviceTheme = widgetConfigViewModel.getUseDeviceTheme();
        c20618o.getClass();
        C4901y0 c4901y0 = C20618O.f66928n;
        Boolean boolValueOf = Boolean.valueOf(useDeviceTheme);
        c4901y0.getClass();
        c4901y0.m7131j(null, boolValueOf);
        C19439h1.m25787c().m25683h(C19439h1.f62410b, Boolean.valueOf(useDeviceTheme));
        C20618O.m27183l();
        return Unit.f64582a;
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
        C20618O c20618o = C20618O.f66915a;
        C15627c c15627c = new C15627c(null);
        c20618o.getClass();
        C4059J0 c4059j0 = C20618O.f66917c;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        C20618O.f66917c = C4101g.m6221c(C20618O.f66918d, new C20619P(InterfaceC4046D.a.f13735a), null, c15627c, 2);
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
