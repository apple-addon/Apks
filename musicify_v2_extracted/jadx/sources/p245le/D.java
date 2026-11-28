package p245le;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.a;
import p016ae.l;
import p227ke.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends C5415u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f64344b;

    public D(f fVar) {
        this.f64344b = fVar;
    }

    public final a a(l lVar) {
        f fVar = this.f64344b;
        fVar.getClass();
        boolean z10 = true;
        if (!lVar.l && !((Boolean) BasePendingResult.f52831m.get()).booleanValue()) {
            z10 = false;
        }
        lVar.l = z10;
        C5400e c5400e = fVar.f62877k;
        c5400e.getClass();
        I i10 = new I(new U(lVar), c5400e.f64413j.get(), fVar);
        Ge.f fVar2 = c5400e.f64403H;
        fVar2.sendMessage(fVar2.obtainMessage(4, i10));
        return lVar;
    }
}
