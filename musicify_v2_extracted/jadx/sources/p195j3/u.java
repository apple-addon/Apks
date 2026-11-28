package p195j3;

import Nj.C1699g;
import Nj.D;
import android.content.Context;
import p108ei.a;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends a implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f60112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5090j f60113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f60114c;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(G g10, AbstractC5090j abstractC5090j, Context context) {
        D.a aVar = D.a.f13561a;
        this.f60112a = g10;
        this.f60113b = abstractC5090j;
        this.f60114c = context;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(e eVar, Throwable th2) {
        AbstractC5090j abstractC5090j = this.f60113b;
        Context context = this.f60114c;
        G g10 = this.f60112a;
        C1699g.c(g10, null, null, new A(abstractC5090j, context, th2, g10, null), 3);
    }
}
