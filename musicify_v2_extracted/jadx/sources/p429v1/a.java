package p429v1;

import A1.m;
import Nj.C0;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import O1.k;
import S0.u;
import Uj.C2505d;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.playback.BR;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p447w1.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f77148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f77149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0844a f77150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f77151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2505d f77152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f77153f;

    /* JADX INFO: renamed from: v1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0844a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", l = {BR.imageWidth}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77154a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f77156c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f77156c = runnable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.f77156c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f77154a;
            a aVar2 = a.this;
            if (i10 == 0) {
                r.b(obj);
                m mVar = aVar2.f77153f;
                this.f77154a = 1;
                Object objB = mVar.b(0.0f - mVar.f142b, this);
                if (objB != aVar) {
                    objB = Unit.f62964a;
                }
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            aVar2.f77150c.a();
            this.f77156c.run();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", l = {121}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77157a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ScrollCaptureSession f77159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Rect f77160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Consumer<Rect> f77161e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f77159c = scrollCaptureSession;
            this.f77160d = rect;
            this.f77161e = consumer;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.f77159c, this.f77160d, this.f77161e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f77157a;
            if (i10 == 0) {
                r.b(obj);
                ScrollCaptureSession scrollCaptureSession = this.f77159c;
                Rect rect = this.f77160d;
                k kVar = new k(rect.left, rect.top, rect.right, rect.bottom);
                this.f77157a = 1;
                obj = a.a(a.this, scrollCaptureSession, kVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.f77161e.accept(q.p((k) obj));
            return Unit.f62964a;
        }
    }

    public a(y yVar, k kVar, C2505d c2505d, InterfaceC0844a interfaceC0844a, androidx.compose.ui.platform.a aVar) {
        this.f77148a = yVar;
        this.f77149b = kVar;
        this.f77150c = interfaceC0844a;
        this.f77151d = aVar;
        this.f77152e = new C2505d(c2505d.getCoroutineContext().plus(f.f77174a));
        this.f77153f = new m(kVar.b(), new d(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r2 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(p429v1.a r11, android.view.ScrollCaptureSession r12, O1.k r13, p150gi.c r14) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p429v1.a.a(v1.a, android.view.ScrollCaptureSession, O1.k, gi.c):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        C1699g.c(this.f77152e, C0.f13560a, null, new b(runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer<Rect> consumer) {
        final J0 j0C = C1699g.c(this.f77152e, null, null, new c(scrollCaptureSession, rect, consumer, null), 3);
        j0C.G(new u(cancellationSignal, 2));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: v1.e
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                j0C.a(null);
            }
        });
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer<Rect> consumer) {
        consumer.accept(q.p(this.f77149b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f77153f.f142b = 0.0f;
        this.f77150c.b();
        runnable.run();
    }
}
