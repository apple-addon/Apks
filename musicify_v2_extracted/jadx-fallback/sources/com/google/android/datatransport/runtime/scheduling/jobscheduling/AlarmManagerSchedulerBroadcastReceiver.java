package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f52478a = 0;

    public AlarmManagerSchedulerBroadcastReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            android.net.Uri r3 = r5.getData()
            java.lang.String r0 = "backendName"
            java.lang.String r3 = r3.getQueryParameter(r0)
            android.net.Uri r0 = r5.getData()
            java.lang.String r1 = "extras"
            java.lang.String r0 = r0.getQueryParameter(r1)
            android.net.Uri r1 = r5.getData()
            java.lang.String r2 = "priority"
            java.lang.String r1 = r1.getQueryParameter(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = r1.intValue()
            android.os.Bundle r5 = r5.getExtras()
            java.lang.String r2 = "attemptNumber"
            int r5 = r5.getInt(r2)
            Hd.y.b(r4)
            Hd.l$a r4 = Hd.u.a()
            r4.b(r3)
            Ed.e r3 = Rd.a.b(r1)
            r4.f6278c = r3
            if (r0 == 0) goto L49
            r3 = 0
            byte[] r3 = android.util.Base64.decode(r0, r3)
            r4.f6277b = r3
        L49:
            Hd.y r3 = Hd.y.a()
            Nd.l r3 = r3.f6305d
            Hd.l r4 = r4.a()
            Nd.a r0 = new Nd.a
            r0.<init>()
            r3.getClass()
            Nd.f r1 = new Nd.f
            r1.<init>(r3, r4, r5, r0)
            java.util.concurrent.Executor r3 = r3.f13412e
            r3.execute(r1)
            return
    }
}
