package p906v1;

import ai.C8541r;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p002A1.C0032m;
import p195J3.C2506j0;
import p195J3.C2521r;
import p292Nj.C4045C0;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4297k;
import p378S0.C5671u;
import p436Uj.C6877d;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p902ui.C23539j;
import p921w1.C24284y;
import p984z0.C25602m0;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollCaptureCallbackC23623a implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a */
    public final C24284y f78904a;

    /* JADX INFO: renamed from: b */
    public final C4297k f78905b;

    /* JADX INFO: renamed from: c */
    public final a f78906c;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f78907d;

    /* JADX INFO: renamed from: e */
    public final C6877d f78908e;

    /* JADX INFO: renamed from: f */
    public final C0032m f78909f;

    /* JADX INFO: renamed from: v1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo29973a();

        /* JADX INFO: renamed from: b */
        void mo29974b();
    }

    /* JADX INFO: renamed from: v1.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", m24904f = "ComposeScrollCaptureCallback.android.kt", m24905l = {C13449BR.imageWidth}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f78910a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Runnable f78912c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f78912c = runnable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScrollCaptureCallbackC23623a.this.new b(this.f78912c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f78910a;
            ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a = ScrollCaptureCallbackC23623a.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0032m c0032m = scrollCaptureCallbackC23623a.f78909f;
                this.f78910a = 1;
                Object objM110b = c0032m.m110b(0.0f - c0032m.f103b, this);
                if (objM110b != enumC18475a) {
                    objM110b = Unit.f64582a;
                }
                if (objM110b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            scrollCaptureCallbackC23623a.f78906c.mo29973a();
            this.f78912c.run();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: v1.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", m24904f = "ComposeScrollCaptureCallback.android.kt", m24905l = {121}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f78913a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ScrollCaptureSession f78915c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Rect f78916d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Consumer<Rect> f78917e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f78915c = scrollCaptureSession;
            this.f78916d = rect;
            this.f78917e = consumer;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScrollCaptureCallbackC23623a.this.new c(this.f78915c, this.f78916d, this.f78917e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f78913a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ScrollCaptureSession scrollCaptureSession = this.f78915c;
                Rect rect = this.f78916d;
                C4297k c4297k = new C4297k(rect.left, rect.top, rect.right, rect.bottom);
                this.f78913a = 1;
                obj = ScrollCaptureCallbackC23623a.m29972a(ScrollCaptureCallbackC23623a.this, scrollCaptureSession, c4297k, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f78917e.accept(C13019q.m16768p((C4297k) obj));
            return Unit.f64582a;
        }
    }

    public ScrollCaptureCallbackC23623a(C24284y c24284y, C4297k c4297k, C6877d c6877d, a aVar, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        this.f78904a = c24284y;
        this.f78905b = c4297k;
        this.f78906c = aVar;
        this.f78907d = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f78908e = new C6877d(c6877d.getCoroutineContext().plus(C23628f.f78930a));
        this.f78909f = new C0032m(c4297k.m6487b(), new C23626d(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r2 == r1) goto L39;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m29972a(ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a, ScrollCaptureSession scrollCaptureSession, C4297k c4297k, AbstractC18775c abstractC18775c) {
        C23624b c23624b;
        int i10;
        int i11;
        Object objM110b;
        ScrollCaptureSession scrollCaptureSessionM4005e;
        C4297k c4297k2;
        int i12;
        int i13;
        C4297k c4297k3;
        ScrollCaptureSession scrollCaptureSessionM4005e2;
        int iM29860h;
        int iM29860h2;
        int i14;
        Canvas canvasLockHardwareCanvas;
        if (abstractC18775c instanceof C23624b) {
            c23624b = (C23624b) abstractC18775c;
            int i15 = c23624b.f78924g;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c23624b.f78924g = i15 - Integer.MIN_VALUE;
            } else {
                c23624b = new C23624b(scrollCaptureCallbackC23623a, abstractC18775c);
            }
        } else {
            c23624b = new C23624b(scrollCaptureCallbackC23623a, abstractC18775c);
        }
        Object obj = c23624b.f78922e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i16 = c23624b.f78924g;
        if (i16 != 0) {
            if (i16 == 1) {
                int i17 = c23624b.f78921d;
                int i18 = c23624b.f78920c;
                C4297k c4297k4 = c23624b.f78919b;
                ScrollCaptureSession scrollCaptureSessionM4005e3 = C2506j0.m4005e(c23624b.f78918a);
                C8541r.m11034b(obj);
                i11 = i17;
                i10 = i18;
                c4297k = c4297k4;
                scrollCaptureSession = scrollCaptureSessionM4005e3;
            } else {
                if (i16 == 2) {
                    i13 = c23624b.f78921d;
                    i12 = c23624b.f78920c;
                    c4297k2 = c23624b.f78919b;
                    scrollCaptureSessionM4005e = C2506j0.m4005e(c23624b.f78918a);
                    C8541r.m11034b(obj);
                    c23624b.f78918a = scrollCaptureSessionM4005e;
                    c23624b.f78919b = c4297k2;
                    c23624b.f78920c = i12;
                    c23624b.f78921d = i13;
                    c23624b.f78924g = 3;
                    if (C25602m0.m31793a(c23624b.getContext()).mo25628o(C23625c.f78925a, c23624b) != enumC18475a) {
                        c4297k3 = c4297k2;
                        scrollCaptureSessionM4005e2 = scrollCaptureSessionM4005e;
                    }
                    return enumC18475a;
                }
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i13 = c23624b.f78921d;
                i12 = c23624b.f78920c;
                c4297k3 = c23624b.f78919b;
                scrollCaptureSessionM4005e2 = C2506j0.m4005e(c23624b.f78918a);
                C8541r.m11034b(obj);
            }
            C0032m c0032m = scrollCaptureCallbackC23623a.f78909f;
            iM29860h = C23539j.m29860h(i12 - C22829a.m29134b(c0032m.f103b), 0, c0032m.f102a);
            C0032m c0032m2 = scrollCaptureCallbackC23623a.f78909f;
            iM29860h2 = C23539j.m29860h(i13 - C22829a.m29134b(c0032m2.f103b), 0, c0032m2.f102a);
            i14 = c4297k3.f14585a;
            if (iM29860h == iM29860h2) {
                return C4297k.f14584e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionM4005e2.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.save();
                canvasLockHardwareCanvas.translate(-i14, -iM29860h);
                C4297k c4297k5 = scrollCaptureCallbackC23623a.f78905b;
                canvasLockHardwareCanvas.translate(-c4297k5.f14585a, -c4297k5.f14586b);
                scrollCaptureCallbackC23623a.f78907d.getRootView().draw(canvasLockHardwareCanvas);
                int iM29134b = C22829a.m29134b(scrollCaptureCallbackC23623a.f78909f.f103b);
                return new C4297k(i14, iM29860h + iM29134b, c4297k3.f14587c, iM29860h2 + iM29134b);
            } finally {
                scrollCaptureSessionM4005e2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        C8541r.m11034b(obj);
        i10 = c4297k.f14586b;
        C0032m c0032m3 = scrollCaptureCallbackC23623a.f78909f;
        c23624b.f78918a = scrollCaptureSession;
        c23624b.f78919b = c4297k;
        c23624b.f78920c = i10;
        i11 = c4297k.f14588d;
        c23624b.f78921d = i11;
        c23624b.f78924g = 1;
        if (i10 > i11) {
            c0032m3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i10 + " ≤ max=" + i11).toString());
        }
        int i19 = i11 - i10;
        int i20 = c0032m3.f102a;
        if (i19 > i20) {
            throw new IllegalArgumentException(C2521r.m4025d(i19, i20, "Expected range (", ") to be ≤ viewportSize=").toString());
        }
        float f10 = i10;
        float f11 = c0032m3.f103b;
        if (f10 < f11 || i11 > i20 + f11) {
            objM110b = c0032m3.m110b((((i19 / 2) + i10) - (i20 / 2)) - f11, c23624b);
            if (objM110b != enumC18475a) {
                objM110b = Unit.f64582a;
            }
            if (objM110b != enumC18475a) {
                objM110b = Unit.f64582a;
            }
        } else {
            objM110b = Unit.f64582a;
        }
        scrollCaptureSessionM4005e = scrollCaptureSession;
        c4297k2 = c4297k;
        i12 = i10;
        i13 = i11;
        c23624b.f78918a = scrollCaptureSessionM4005e;
        c23624b.f78919b = c4297k2;
        c23624b.f78920c = i12;
        c23624b.f78921d = i13;
        c23624b.f78924g = 3;
        if (C25602m0.m31793a(c23624b.getContext()).mo25628o(C23625c.f78925a, c23624b) != enumC18475a) {
            c4297k3 = c4297k2;
            scrollCaptureSessionM4005e2 = scrollCaptureSessionM4005e;
            C0032m c0032m4 = scrollCaptureCallbackC23623a.f78909f;
            iM29860h = C23539j.m29860h(i12 - C22829a.m29134b(c0032m4.f103b), 0, c0032m4.f102a);
            C0032m c0032m5 = scrollCaptureCallbackC23623a.f78909f;
            iM29860h2 = C23539j.m29860h(i13 - C22829a.m29134b(c0032m5.f103b), 0, c0032m5.f102a);
            i14 = c4297k3.f14585a;
            if (iM29860h == iM29860h2) {
                return C4297k.f14584e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionM4005e2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i14, -iM29860h);
            C4297k c4297k6 = scrollCaptureCallbackC23623a.f78905b;
            canvasLockHardwareCanvas.translate(-c4297k6.f14585a, -c4297k6.f14586b);
            scrollCaptureCallbackC23623a.f78907d.getRootView().draw(canvasLockHardwareCanvas);
            int iM29134b2 = C22829a.m29134b(scrollCaptureCallbackC23623a.f78909f.f103b);
            return new C4297k(i14, iM29860h + iM29134b2, c4297k3.f14587c, iM29860h2 + iM29134b2);
        }
        return enumC18475a;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        C4101g.m6221c(this.f78908e, C4045C0.f13734a, null, new b(runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer<Rect> consumer) {
        final C4059J0 c4059j0M6221c = C4101g.m6221c(this.f78908e, null, null, new c(scrollCaptureSession, rect, consumer, null), 3);
        c4059j0M6221c.mo6129G(new C5671u(cancellationSignal, 2));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: v1.e
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                c4059j0M6221c.mo6132a(null);
            }
        });
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer<Rect> consumer) {
        consumer.accept(C13019q.m16768p(this.f78905b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f78909f.f103b = 0.0f;
        this.f78906c.mo29974b();
        runnable.run();
    }
}
