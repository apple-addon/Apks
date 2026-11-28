package Re;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Bundle f17556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f17557c;

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17555a;
        if (TextUtils.isEmpty(i10.f18141a.o().q())) {
            i10.v(this.f17556b, 0, this.f17557c);
        } else {
            i10.j().l.b("Using developer consent only; google app id found");
        }
    }
}
