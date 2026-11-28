package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import Hd.l;
import Hd.u;
import Hd.y;
import Nd.f;
import Rd.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f52478a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        y.b(context);
        l.a aVarA = u.a();
        aVarA.b(queryParameter);
        aVarA.f6278c = a.b(iIntValue);
        if (queryParameter2 != null) {
            aVarA.f6277b = Base64.decode(queryParameter2, 0);
        }
        Nd.l lVar = y.a().f6305d;
        l lVarA = aVarA.a();
        Nd.a aVar = new Nd.a();
        lVar.getClass();
        lVar.f13412e.execute(new f(lVar, lVarA, i10, aVar));
    }
}
