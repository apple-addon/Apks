package p228Kf;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.Objects;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ResultReceiverC3306l extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7202l f11115a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC3306l(C3310p c3310p, Handler handler, C7202l c7202l) {
        super(handler);
        this.f11115a = c7202l;
        Objects.requireNonNull(c3310p);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        C7202l c7202l = this.f11115a;
        if (i10 == 1) {
            c7202l.m9688d(new C3312r(1));
        } else {
            c7202l.m9688d(new C3312r(2));
        }
    }
}
