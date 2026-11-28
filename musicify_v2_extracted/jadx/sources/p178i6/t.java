package p178i6;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.O;
import X5.i;
import X5.n;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import kotlin.jvm.internal.l;
import p219k6.a;
import p219k6.b;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f59673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f59674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1721r0 f59675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f59676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59677e;

    public t(View view) {
        this.f59673a = view;
    }

    public final synchronized q a(O o10) {
        q qVar = this.f59674b;
        if (qVar != null) {
            Bitmap.Config[] configArr = g.f65741a;
            if (l.c(Looper.myLooper(), Looper.getMainLooper()) && this.f59677e) {
                this.f59677e = false;
                return qVar;
            }
        }
        InterfaceC1721r0 interfaceC1721r0 = this.f59675c;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.f59675c = null;
        q qVar2 = new q(this.f59673a, o10);
        this.f59674b = qVar2;
        return qVar2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        r rVar = this.f59676d;
        if (rVar == null) {
            return;
        }
        this.f59677e = true;
        n nVar = rVar.f59667a;
        g gVar = rVar.f59668b;
        O oA = C1699g.a(nVar.f25839f, null, null, new i(nVar, gVar, null), 3);
        a aVar = gVar.f59592c;
        if (aVar instanceof b) {
            g.c(((b) aVar).getView()).a(oA);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        r rVar = this.f59676d;
        if (rVar != null) {
            rVar.f59671e.a(null);
            b<?> bVar = rVar.f59669c;
            boolean z10 = bVar instanceof B;
            AbstractC2922u abstractC2922u = rVar.f59670d;
            if (z10) {
                abstractC2922u.d((B) bVar);
            }
            abstractC2922u.d(rVar);
        }
    }
}
