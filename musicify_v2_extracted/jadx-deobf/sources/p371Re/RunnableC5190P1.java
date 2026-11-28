package p371Re;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: renamed from: Re.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5190P1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17783a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Bundle f17784b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ long f17785c;

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17783a;
        if (TextUtils.isEmpty(c5155i1.f18376a.m7594o().m7643q())) {
            c5155i1.m7475v(this.f17784b, 0, this.f17785c);
        } else {
            c5155i1.mo7589j().f18229l.m7868b("Using developer consent only; google app id found");
        }
    }
}
