package p688i6;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import java.util.concurrent.CancellationException;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6890q;
import p483X5.C7675n;
import p496Xj.C7858c;
import p729k6.InterfaceC19682b;
import p775n6.C20758g;

/* JADX INFO: renamed from: i6.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19113r implements InterfaceC19108m {

    /* JADX INFO: renamed from: a */
    public final C7675n f61235a;

    /* JADX INFO: renamed from: b */
    public final C19102g f61236b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19682b<?> f61237c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9187u f61238d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4124r0 f61239e;

    public C19113r(C7675n c7675n, C19102g c19102g, InterfaceC19682b interfaceC19682b, AbstractC9187u abstractC9187u, InterfaceC4124r0 interfaceC4124r0) {
        this.f61235a = c7675n;
        this.f61236b = c19102g;
        this.f61237c = interfaceC19682b;
        this.f61238d = abstractC9187u;
        this.f61239e = interfaceC4124r0;
    }

    @Override // p688i6.InterfaceC19108m
    /* JADX INFO: renamed from: m */
    public final void mo25315m() {
        InterfaceC19682b<?> interfaceC19682b = this.f61237c;
        if (interfaceC19682b.getView().isAttachedToWindow()) {
            return;
        }
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115tM27351c = C20758g.m27351c(interfaceC19682b.getView());
        C19113r c19113r = viewOnAttachStateChangeListenerC19115tM27351c.f61244d;
        if (c19113r != null) {
            c19113r.f61239e.mo6132a(null);
            InterfaceC19682b<?> interfaceC19682b2 = c19113r.f61237c;
            boolean z10 = interfaceC19682b2 instanceof InterfaceC9130B;
            AbstractC9187u abstractC9187u = c19113r.f61238d;
            if (z10) {
                abstractC9187u.mo12772d((InterfaceC9130B) interfaceC19682b2);
            }
            abstractC9187u.mo12772d(c19113r);
        }
        viewOnAttachStateChangeListenerC19115tM27351c.f61244d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115tM27351c = C20758g.m27351c(this.f61237c.getView());
        synchronized (viewOnAttachStateChangeListenerC19115tM27351c) {
            InterfaceC4124r0 interfaceC4124r0 = viewOnAttachStateChangeListenerC19115tM27351c.f61243c;
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            C4110k0 c4110k0 = C4110k0.f13810a;
            C7858c c7858c = C4087Y.f13770a;
            viewOnAttachStateChangeListenerC19115tM27351c.f61243c = C4101g.m6221c(c4110k0, C6890q.f23247a.mo6852z0(), null, new C19114s(viewOnAttachStateChangeListenerC19115tM27351c, null), 2);
            viewOnAttachStateChangeListenerC19115tM27351c.f61242b = null;
        }
    }

    @Override // p688i6.InterfaceC19108m
    public final void start() {
        AbstractC9187u abstractC9187u = this.f61238d;
        abstractC9187u.mo12769a(this);
        InterfaceC19682b<?> interfaceC19682b = this.f61237c;
        if (interfaceC19682b instanceof InterfaceC9130B) {
            InterfaceC9130B interfaceC9130B = (InterfaceC9130B) interfaceC19682b;
            abstractC9187u.mo12772d(interfaceC9130B);
            abstractC9187u.mo12769a(interfaceC9130B);
        }
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115tM27351c = C20758g.m27351c(interfaceC19682b.getView());
        C19113r c19113r = viewOnAttachStateChangeListenerC19115tM27351c.f61244d;
        if (c19113r != null) {
            c19113r.f61239e.mo6132a(null);
            InterfaceC19682b<?> interfaceC19682b2 = c19113r.f61237c;
            boolean z10 = interfaceC19682b2 instanceof InterfaceC9130B;
            AbstractC9187u abstractC9187u2 = c19113r.f61238d;
            if (z10) {
                abstractC9187u2.mo12772d((InterfaceC9130B) interfaceC19682b2);
            }
            abstractC9187u2.mo12772d(c19113r);
        }
        viewOnAttachStateChangeListenerC19115tM27351c.f61244d = this;
    }
}
