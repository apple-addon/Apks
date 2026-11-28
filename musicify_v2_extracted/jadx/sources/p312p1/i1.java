package p312p1;

import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.player2.FullScreenVideoActivity;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p020ai.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2922u f67934a;

        public b(FullScreenVideoActivity fullScreenVideoActivity) {
            this.f67934a = fullScreenVideoActivity.f61764a;
        }

        @Override // p312p1.i1
        public final p308oi.a<Unit> a(AbstractC5643a abstractC5643a) {
            return o1.a(abstractC5643a, this.f67934a);
        }
    }

    p308oi.a<Unit> a(AbstractC5643a abstractC5643a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67930a = new a();

        /* JADX INFO: renamed from: p1.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0795a extends n implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC5643a f67931a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f67932b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0795a(AbstractC5643a abstractC5643a, b bVar) {
                super(0);
                this.f67931a = abstractC5643a;
                this.f67932b = bVar;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                this.f67931a.removeOnAttachStateChangeListener(this.f67932b);
                return Unit.f62964a;
            }
        }

        @Override // p312p1.i1
        public final p308oi.a<Unit> a(AbstractC5643a abstractC5643a) {
            b bVar = new b(abstractC5643a);
            abstractC5643a.addOnAttachStateChangeListener(bVar);
            return new C0795a(abstractC5643a, bVar);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC5643a f67933a;

            public b(AbstractC5643a abstractC5643a) {
                this.f67933a = abstractC5643a;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.f67933a.d();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f67935a = new c();

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends n implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC5643a f67936a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ViewOnAttachStateChangeListenerC0796c f67937b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC5643a abstractC5643a, ViewOnAttachStateChangeListenerC0796c viewOnAttachStateChangeListenerC0796c) {
                super(0);
                this.f67936a = abstractC5643a;
                this.f67937b = viewOnAttachStateChangeListenerC0796c;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                this.f67936a.removeOnAttachStateChangeListener(this.f67937b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends n implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ F<p308oi.a<Unit>> f67938a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(F<p308oi.a<Unit>> f10) {
                super(0);
                this.f67938a = f10;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                this.f67938a.f62969a.invoke();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, p1.i1$c$a] */
        @Override // p312p1.i1
        public final p308oi.a<Unit> a(AbstractC5643a abstractC5643a) {
            if (!abstractC5643a.isAttachedToWindow()) {
                F f10 = new F();
                ViewOnAttachStateChangeListenerC0796c viewOnAttachStateChangeListenerC0796c = new ViewOnAttachStateChangeListenerC0796c(abstractC5643a, f10);
                abstractC5643a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0796c);
                f10.f62969a = new a(abstractC5643a, viewOnAttachStateChangeListenerC0796c);
                return new b(f10);
            }
            C cB = Jc.a.b(abstractC5643a);
            if (cB != null) {
                return o1.a(abstractC5643a, cB.getLifecycle());
            }
            p234l1.a.c("View tree for " + abstractC5643a + " has no ViewTreeLifecycleOwner");
            throw new h();
        }

        /* JADX INFO: renamed from: p1.i1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewOnAttachStateChangeListenerC0796c implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC5643a f67939a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ F<p308oi.a<Unit>> f67940b;

            public ViewOnAttachStateChangeListenerC0796c(AbstractC5643a abstractC5643a, F<p308oi.a<Unit>> f10) {
                this.f67939a = abstractC5643a;
                this.f67940b = f10;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, p1.n1] */
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                AbstractC5643a abstractC5643a = this.f67939a;
                C cB = Jc.a.b(abstractC5643a);
                if (cB != null) {
                    this.f67940b.f62969a = o1.a(abstractC5643a, cB.getLifecycle());
                    abstractC5643a.removeOnAttachStateChangeListener(this);
                } else {
                    p234l1.a.c("View tree for " + abstractC5643a + " has no ViewTreeLifecycleOwner");
                    throw new h();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }
        }
    }
}
