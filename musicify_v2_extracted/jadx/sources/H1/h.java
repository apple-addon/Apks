package H1;

import android.text.style.ClickableSpan;
import android.view.View;
import p507z1.AbstractC7027o;
import p507z1.InterfaceC7028p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC7027o f5997a;

    public h(AbstractC7027o abstractC7027o) {
        this.f5997a = abstractC7027o;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        AbstractC7027o abstractC7027o = this.f5997a;
        InterfaceC7028p interfaceC7028pA = abstractC7027o.a();
        if (interfaceC7028pA != null) {
            interfaceC7028pA.a(abstractC7027o);
        }
    }
}
