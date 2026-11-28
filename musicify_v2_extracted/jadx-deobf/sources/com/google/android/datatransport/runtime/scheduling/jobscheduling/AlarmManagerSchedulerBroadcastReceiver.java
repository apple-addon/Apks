package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import p163Hd.AbstractC1958u;
import p163Hd.C1949l;
import p163Hd.C1962y;
import p286Nd.C3982l;
import p286Nd.RunnableC3971a;
import p286Nd.RunnableC3976f;
import p370Rd.C5112a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f53894a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        C1962y.m3270b(context);
        C1949l.a aVarM3265a = AbstractC1958u.m3265a();
        aVarM3265a.m3258b(queryParameter);
        aVarM3265a.f6332c = C5112a.m7409b(iIntValue);
        if (queryParameter2 != null) {
            aVarM3265a.f6331b = Base64.decode(queryParameter2, 0);
        }
        C3982l c3982l = C1962y.m3269a().f6359d;
        C1949l c1949lM3257a = aVarM3265a.m3257a();
        RunnableC3971a runnableC3971a = new RunnableC3971a();
        c3982l.getClass();
        c3982l.f13582e.execute(new RunnableC3976f(c3982l, c1949lM3257a, i10, runnableC3971a));
    }
}
