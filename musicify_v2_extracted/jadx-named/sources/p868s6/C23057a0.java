package p868s6;

import android.content.Context;
import com.google.android.gms.internal.play_billing.AbstractC17327H;
import com.google.android.gms.internal.play_billing.C17359P;

/* JADX INFO: renamed from: s6.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23057a0 {

    /* JADX INFO: renamed from: a */
    public final Context f77004a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23070n f77005b;

    /* JADX INFO: renamed from: c */
    public final C23049T f77006c;

    /* JADX INFO: renamed from: d */
    public final C23055Z f77007d;

    /* JADX INFO: renamed from: e */
    public final C23055Z f77008e;

    /* JADX INFO: renamed from: f */
    public boolean f77009f;

    /* JADX INFO: renamed from: g */
    public AbstractC17327H f77010g;

    public C23057a0(Context context, InterfaceC23070n interfaceC23070n, C23049T c23049t) {
        int i10 = AbstractC17327H.f55402c;
        this.f77010g = C17359P.f55447k;
        this.f77004a = context;
        this.f77005b = interfaceC23070n;
        this.f77006c = c23049t;
        this.f77007d = new C23055Z(this, true);
        this.f77008e = new C23055Z(this, false);
    }
}
