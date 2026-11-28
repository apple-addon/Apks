package H0;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5951a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(String str, int i10) {
        super(str);
        this.f5951a = i10;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f5951a) {
            case 0:
                setStackTrace(n.f5952a);
                break;
            case 1:
                setStackTrace(R.e.f16283a);
                break;
            default:
                setStackTrace(p234l1.b.f63405a);
                break;
        }
        return this;
    }
}
