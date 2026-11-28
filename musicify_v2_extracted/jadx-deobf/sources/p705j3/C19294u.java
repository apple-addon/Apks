package p705j3;

import android.content.Context;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: j3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19294u extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19269G f61682a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC19283j f61683b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f61684c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19294u(InterfaceC19269G interfaceC19269G, AbstractC19283j abstractC19283j, Context context) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f61682a = interfaceC19269G;
        this.f61683b = abstractC19283j;
        this.f61684c = context;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        AbstractC19283j abstractC19283j = this.f61683b;
        Context context = this.f61684c;
        InterfaceC19269G interfaceC19269G = this.f61682a;
        C4101g.m6221c(interfaceC19269G, null, null, new C19263A(abstractC19283j, context, th2, interfaceC19269G, null), 3);
    }
}
