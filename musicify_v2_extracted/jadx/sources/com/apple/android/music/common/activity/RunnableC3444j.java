package com.apple.android.music.common.activity;

import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import java.util.ArrayList;
import p202ja.C5107c;
import p202ja.T0;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3444j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41323b;

    public /* synthetic */ RunnableC3444j(Object obj, int i10) {
        this.f41322a = i10;
        this.f41323b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f41323b;
        switch (this.f41322a) {
            case 0:
                int i10 = BaseActivity.f41145R0;
                final BaseActivity baseActivity = (BaseActivity) obj;
                Xa.c.e();
                T0.h();
                ((Boolean) T0.e().d(T0.f60570n, Boolean.TRUE)).getClass();
                final boolean zH = C5107c.h();
                p202ja.J.f60481a.getClass();
                final boolean zBooleanValue = ((Boolean) p202ja.J.g().d(p202ja.J.f60490j, Boolean.FALSE)).booleanValue();
                baseActivity.runOnUiThread(new Runnable() { // from class: com.apple.android.music.common.activity.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i11 = BaseActivity.f41145R0;
                        BaseActivity baseActivity2 = baseActivity;
                        if (baseActivity2.isFinishing() || baseActivity2.isDestroyed() || baseActivity2.M().Q()) {
                            return;
                        }
                        if (zH) {
                            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
                            arrayList.add(new C3368b.d(baseActivity2.getString(R.string.tracking_logs__on_dialog_button_negative), new q()));
                            arrayList.add(new C3368b.d(baseActivity2.getString(R.string.tracking_logs__on_dialog_button_positive), new r(baseActivity2)));
                            if (!baseActivity2.isFinishing()) {
                                C3368b.c cVar = new C3368b.c();
                                cVar.f40223a = baseActivity2.getString(R.string.tracking_logs__on_dialog_title);
                                cVar.f40224b = baseActivity2.getString(R.string.tracking_logs__on_dialog_message);
                                cVar.f40225c = arrayList;
                                cVar.f40227e = new s();
                                C3368b.e1(cVar).show(baseActivity2.M(), "SendLogsDialog");
                            }
                        }
                        if (zBooleanValue) {
                            com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                        }
                    }
                });
                break;
            default:
                p102ec.b.a((p102ec.b) obj);
                break;
        }
    }
}
