package p309Of;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Of.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ResultReceiverC4497e extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7202l f15243a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC4497e(Handler handler, C7202l c7202l) {
        super(handler);
        this.f15243a = c7202l;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f15243a.m9688d(null);
    }
}
