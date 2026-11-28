package p808p1;

import ai.C8531h;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.player2.FullScreenVideoActivity;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p204Jc.C2859a;
import p741l1.C20115a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21454i1 {

    /* JADX INFO: renamed from: p1.i1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21454i1 {

        /* JADX INFO: renamed from: a */
        public final AbstractC9187u f69619a;

        public b(FullScreenVideoActivity fullScreenVideoActivity) {
            this.f69619a = fullScreenVideoActivity.f63366a;
        }

        @Override // p808p1.InterfaceC21454i1
        /* JADX INFO: renamed from: a */
        public final InterfaceC21222a<Unit> mo28191a(AbstractC21428a abstractC21428a) {
            return C21472o1.m28195a(abstractC21428a, this.f69619a);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC21222a<Unit> mo28191a(AbstractC21428a abstractC21428a);

    /* JADX INFO: renamed from: p1.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21454i1 {

        /* JADX INFO: renamed from: a */
        public static final a f69615a = new a();

        /* JADX INFO: renamed from: p1.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26258a extends AbstractC19983n implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC21428a f69616a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ b f69617b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26258a(AbstractC21428a abstractC21428a, b bVar) {
                super(0);
                this.f69616a = abstractC21428a;
                this.f69617b = bVar;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                this.f69616a.removeOnAttachStateChangeListener(this.f69617b);
                return Unit.f64582a;
            }
        }

        @Override // p808p1.InterfaceC21454i1
        /* JADX INFO: renamed from: a */
        public final InterfaceC21222a<Unit> mo28191a(AbstractC21428a abstractC21428a) {
            b bVar = new b(abstractC21428a);
            abstractC21428a.addOnAttachStateChangeListener(bVar);
            return new C26258a(abstractC21428a, bVar);
        }

        /* JADX INFO: renamed from: p1.i1$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC21428a f69618a;

            public b(AbstractC21428a abstractC21428a) {
                this.f69618a = abstractC21428a;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.f69618a.m28173d();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }
        }
    }

    /* JADX INFO: renamed from: p1.i1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21454i1 {

        /* JADX INFO: renamed from: a */
        public static final c f69620a = new c();

        /* JADX INFO: renamed from: p1.i1$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC21428a f69621a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewOnAttachStateChangeListenerC26259c f69622b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC21428a abstractC21428a, ViewOnAttachStateChangeListenerC26259c viewOnAttachStateChangeListenerC26259c) {
                super(0);
                this.f69621a = abstractC21428a;
                this.f69622b = viewOnAttachStateChangeListenerC26259c;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                this.f69621a.removeOnAttachStateChangeListener(this.f69622b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: p1.i1$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19964F<InterfaceC21222a<Unit>> f69623a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C19964F<InterfaceC21222a<Unit>> c19964f) {
                super(0);
                this.f69623a = c19964f;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                this.f69623a.f64587a.invoke();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, p1.i1$c$a] */
        @Override // p808p1.InterfaceC21454i1
        /* JADX INFO: renamed from: a */
        public final InterfaceC21222a<Unit> mo28191a(AbstractC21428a abstractC21428a) {
            if (!abstractC21428a.isAttachedToWindow()) {
                C19964F c19964f = new C19964F();
                ViewOnAttachStateChangeListenerC26259c viewOnAttachStateChangeListenerC26259c = new ViewOnAttachStateChangeListenerC26259c(abstractC21428a, c19964f);
                abstractC21428a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC26259c);
                c19964f.f64587a = new a(abstractC21428a, viewOnAttachStateChangeListenerC26259c);
                return new b(c19964f);
            }
            InterfaceC9131C interfaceC9131CM4704b = C2859a.m4704b(abstractC21428a);
            if (interfaceC9131CM4704b != null) {
                return C21472o1.m28195a(abstractC21428a, interfaceC9131CM4704b.getLifecycle());
            }
            C20115a.m26658c("View tree for " + abstractC21428a + " has no ViewTreeLifecycleOwner");
            throw new C8531h();
        }

        /* JADX INFO: renamed from: p1.i1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewOnAttachStateChangeListenerC26259c implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC21428a f69624a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C19964F<InterfaceC21222a<Unit>> f69625b;

            public ViewOnAttachStateChangeListenerC26259c(AbstractC21428a abstractC21428a, C19964F<InterfaceC21222a<Unit>> c19964f) {
                this.f69624a = abstractC21428a;
                this.f69625b = c19964f;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, p1.n1] */
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                AbstractC21428a abstractC21428a = this.f69624a;
                InterfaceC9131C interfaceC9131CM4704b = C2859a.m4704b(abstractC21428a);
                if (interfaceC9131CM4704b != null) {
                    this.f69625b.f64587a = C21472o1.m28195a(abstractC21428a, interfaceC9131CM4704b.getLifecycle());
                    abstractC21428a.removeOnAttachStateChangeListener(this);
                } else {
                    C20115a.m26658c("View tree for " + abstractC21428a + " has no ViewTreeLifecycleOwner");
                    throw new C8531h();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }
        }
    }
}
