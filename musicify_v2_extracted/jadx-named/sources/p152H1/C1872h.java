package p152H1;

import android.text.style.ClickableSpan;
import android.view.View;
import p985z1.AbstractC25684o;
import p985z1.InterfaceC25685p;

/* JADX INFO: renamed from: H1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1872h extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final AbstractC25684o f6044a;

    public C1872h(AbstractC25684o abstractC25684o) {
        this.f6044a = abstractC25684o;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        AbstractC25684o abstractC25684o = this.f6044a;
        InterfaceC25685p interfaceC25685pMo32032a = abstractC25684o.mo32032a();
        if (interfaceC25685pMo32032a != null) {
            interfaceC25685pMo32032a.mo14716a(abstractC25684o);
        }
    }
}
