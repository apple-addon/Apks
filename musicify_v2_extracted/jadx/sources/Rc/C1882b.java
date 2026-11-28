package Rc;

import android.graphics.drawable.BitmapDrawable;
import com.google.android.gms.internal.measurement.C4646m2;
import com.google.android.gms.internal.measurement.InterfaceC4671q;
import com.google.android.gms.internal.measurement.L;
import java.io.File;

/* JADX INFO: renamed from: Rc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1882b implements Ic.l, L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17102b;

    public /* synthetic */ C1882b(Object obj, Object obj2) {
        this.f17101a = obj;
        this.f17102b = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.L
    public C4646m2 a(InterfaceC4671q interfaceC4671q) {
        String str = (String) this.f17102b;
        C4646m2 c4646m2 = (C4646m2) this.f17101a;
        c4646m2.e(str, interfaceC4671q);
        return c4646m2;
    }

    @Override // Ic.l
    public Ic.c b(Ic.i iVar) {
        return Ic.c.TRANSFORMED;
    }

    @Override // Ic.d
    public boolean c(Object obj, File file, Ic.i iVar) {
        return ((C1883c) this.f17102b).c(new C1885e((Lc.b) this.f17101a, ((BitmapDrawable) ((Kc.v) obj).get()).getBitmap()), file, iVar);
    }

    public C1882b(Object obj) {
        this.f17101a = obj;
        this.f17102b = Thread.currentThread();
    }
}
