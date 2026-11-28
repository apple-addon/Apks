package com.apple.android.music.common.activity;

import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.download.controller.C12357a;
import ec.EnumC18267b;
import java.util.ArrayList;
import p487Xa.C7754c;
import p712ja.C19383J;
import p712ja.C19403T0;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC11802j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42514a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42515b;

    public /* synthetic */ RunnableC11802j(Object obj, int i10) {
        this.f42514a = i10;
        this.f42515b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f42515b;
        switch (this.f42514a) {
            case 0:
                int i10 = BaseActivity.f42337R0;
                final BaseActivity baseActivity = (BaseActivity) obj;
                C7754c.m10237e();
                C19403T0.m25720h();
                ((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62146n, Boolean.TRUE)).getClass();
                final boolean zM25782h = C19422c.m25782h();
                C19383J.f62054a.getClass();
                final boolean zBooleanValue = ((Boolean) C19383J.m25691g().m25679d(C19383J.f62063j, Boolean.FALSE)).booleanValue();
                baseActivity.runOnUiThread(new Runnable() { // from class: com.apple.android.music.common.activity.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i11 = BaseActivity.f42337R0;
                        BaseActivity baseActivity2 = baseActivity;
                        if (baseActivity2.isFinishing() || baseActivity2.isDestroyed() || baseActivity2.m12337M().m12166Q()) {
                            return;
                        }
                        if (zM25782h) {
                            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
                            arrayList.add(new C11378b.d(baseActivity2.getString(R.string.tracking_logs__on_dialog_button_negative), new ViewOnClickListenerC11809q()));
                            arrayList.add(new C11378b.d(baseActivity2.getString(R.string.tracking_logs__on_dialog_button_positive), new ViewOnClickListenerC11810r(baseActivity2)));
                            if (!baseActivity2.isFinishing()) {
                                C11378b.c cVar = new C11378b.c();
                                cVar.f41406a = baseActivity2.getString(R.string.tracking_logs__on_dialog_title);
                                cVar.f41407b = baseActivity2.getString(R.string.tracking_logs__on_dialog_message);
                                cVar.f41408c = arrayList;
                                cVar.f41410e = new DialogInterfaceOnDismissListenerC11811s();
                                C11378b.m15723e1(cVar).show(baseActivity2.m12337M(), "SendLogsDialog");
                            }
                        }
                        if (zBooleanValue) {
                            C12357a c12357a = C12357a.f44236a;
                        }
                    }
                });
                break;
            default:
                EnumC18267b.m24268a((EnumC18267b) obj);
                break;
        }
    }
}
