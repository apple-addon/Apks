package p438V0;

import android.content.Context;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.Unit;
import p498Y0.C7880e;
import p498Y0.C7883h;
import p540a1.C8366a;
import p540a1.InterfaceC8376k;

/* JADX INFO: renamed from: V0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6990f implements InterfaceC6963I {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f23550a;

    /* JADX INFO: renamed from: b */
    public final Object f23551b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f23552c;

    /* JADX INFO: renamed from: d */
    public C8366a f23553d;

    /* JADX INFO: renamed from: e */
    public final ComponentCallbacks2C6986d f23554e;

    public C6990f(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        this.f23550a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        ComponentCallbacks2C6986d componentCallbacks2C6986d = new ComponentCallbacks2C6986d(this);
        this.f23554e = componentCallbacks2C6986d;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a.isAttachedToWindow()) {
            Context context = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext();
            if (!this.f23552c) {
                context.getApplicationContext().registerComponentCallbacks(componentCallbacks2C6986d);
                this.f23552c = true;
            }
        }
        viewTreeObserverOnGlobalLayoutListenerC8824a.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC6988e(this));
    }

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: a */
    public final void mo8264a(C7880e c7880e) {
        synchronized (this.f23551b) {
            if (!c7880e.f26914s) {
                c7880e.f26914s = true;
                c7880e.m10321b();
            }
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: b */
    public final InterfaceC8376k mo8265b() {
        C8366a c8366a = this.f23553d;
        if (c8366a != null) {
            return c8366a;
        }
        C8366a c8366a2 = new C8366a();
        this.f23553d = c8366a2;
        return c8366a2;
    }

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: c */
    public final C7880e mo8266c() {
        C7880e c7880e;
        synchronized (this.f23551b) {
            this.f23550a.getUniqueDrawingId();
            c7880e = new C7880e(new C7883h());
        }
        return c7880e;
    }
}
