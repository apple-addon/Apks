package p943x2;

import android.view.View;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: x2.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24870N {

    /* JADX INFO: renamed from: x2.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l f84650a;

        public a(InterfaceC21233l interfaceC21233l) {
            this.f84650a = interfaceC21233l;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            this.f84650a.invoke(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m30969a(View view, InterfaceC21233l<? super View, Unit> interfaceC21233l) {
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(interfaceC21233l));
        } else {
            interfaceC21233l.invoke(view);
        }
    }
}
