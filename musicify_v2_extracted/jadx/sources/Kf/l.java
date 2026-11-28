package Kf;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10990a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Handler handler, Ve.l lVar) {
        super(handler);
        this.f10990a = lVar;
        Objects.requireNonNull(pVar);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        Ve.l lVar = this.f10990a;
        if (i10 == 1) {
            lVar.d(new r(1));
        } else {
            lVar.d(new r(2));
        }
    }
}
