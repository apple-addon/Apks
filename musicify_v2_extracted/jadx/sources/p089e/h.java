package p089e;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f56996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f56997b;

    public /* synthetic */ h(y yVar, i iVar) {
        this.f56996a = yVar;
        this.f56997b = iVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        int i10 = i.f56998V;
        if (aVar == AbstractC2922u.a.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = i.b.a(this.f56997b);
            y yVar = this.f56996a;
            yVar.f57050e = onBackInvokedDispatcherA;
            yVar.e(yVar.f57052g);
        }
    }
}
