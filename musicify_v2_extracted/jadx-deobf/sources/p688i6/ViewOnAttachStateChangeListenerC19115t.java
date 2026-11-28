package p688i6;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4068O;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p483X5.C7670i;
import p483X5.C7675n;
import p729k6.InterfaceC19681a;
import p729k6.InterfaceC19682b;
import p775n6.C20758g;

/* JADX INFO: renamed from: i6.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC19115t implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f61241a;

    /* JADX INFO: renamed from: b */
    public C19112q f61242b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4124r0 f61243c;

    /* JADX INFO: renamed from: d */
    public C19113r f61244d;

    /* JADX INFO: renamed from: e */
    public boolean f61245e;

    public ViewOnAttachStateChangeListenerC19115t(View view) {
        this.f61241a = view;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C19112q m25322a(C4068O c4068o) {
        C19112q c19112q = this.f61242b;
        if (c19112q != null) {
            Bitmap.Config[] configArr = C20758g.f67397a;
            if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper()) && this.f61245e) {
                this.f61245e = false;
                return c19112q;
            }
        }
        InterfaceC4124r0 interfaceC4124r0 = this.f61243c;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.f61243c = null;
        C19112q c19112q2 = new C19112q(this.f61241a, c4068o);
        this.f61242b = c19112q2;
        return c19112q2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        C19113r c19113r = this.f61244d;
        if (c19113r == null) {
            return;
        }
        this.f61245e = true;
        C7675n c7675n = c19113r.f61235a;
        C19102g c19102g = c19113r.f61236b;
        C4068O c4068oM6219a = C4101g.m6219a(c7675n.f26188f, null, null, new C7670i(c7675n, c19102g, null), 3);
        InterfaceC19681a interfaceC19681a = c19102g.f61155c;
        if (interfaceC19681a instanceof InterfaceC19682b) {
            C20758g.m27351c(((InterfaceC19682b) interfaceC19681a).getView()).m25322a(c4068oM6219a);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        C19113r c19113r = this.f61244d;
        if (c19113r != null) {
            c19113r.f61239e.mo6132a(null);
            InterfaceC19682b<?> interfaceC19682b = c19113r.f61237c;
            boolean z10 = interfaceC19682b instanceof InterfaceC9130B;
            AbstractC9187u abstractC9187u = c19113r.f61238d;
            if (z10) {
                abstractC9187u.mo12772d((InterfaceC9130B) interfaceC19682b);
            }
            abstractC9187u.mo12772d(c19113r);
        }
    }
}
