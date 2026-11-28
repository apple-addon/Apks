package p151H0;

import java.util.concurrent.CancellationException;
import p356R.C4908e;
import p741l1.C20116b;

/* JADX INFO: renamed from: H0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1857m extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5997a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractC1857m(String str, int i10) {
        super(str);
        this.f5997a = i10;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f5997a) {
            case 0:
                setStackTrace(C1858n.f5998a);
                break;
            case 1:
                setStackTrace(C4908e.f16483a);
                break;
            default:
                setStackTrace(C20116b.f65029a);
                break;
        }
        return this;
    }
}
