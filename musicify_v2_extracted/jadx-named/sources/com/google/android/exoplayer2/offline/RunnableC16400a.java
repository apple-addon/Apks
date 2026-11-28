package com.google.android.exoplayer2.offline;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import p108F.C1201b;
import p722k.AbstractC19611f;
import p725k2.C19645e;
import p843r2.C22905f;
import p843r2.C22907h;

/* JADX INFO: renamed from: com.google.android.exoplayer2.offline.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC16400a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53958b;

    public /* synthetic */ RunnableC16400a(Object obj, int i10) {
        this.f53957a = i10;
        this.f53958b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C22905f c22905f;
        Object systemService;
        Context contextMo26109f;
        switch (this.f53957a) {
            case 0:
                ((DownloadHelper) this.f53958b).lambda$onMediaPrepared$2();
                break;
            default:
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33) {
                    Context context = (Context) this.f53958b;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i10 >= 33) {
                            C1201b<WeakReference<AbstractC19611f>> c1201b = AbstractC19611f.f63155g;
                            c1201b.getClass();
                            C1201b.a aVar = new C1201b.a();
                            while (true) {
                                if (aVar.hasNext()) {
                                    AbstractC19611f abstractC19611f = (AbstractC19611f) ((WeakReference) aVar.next()).get();
                                    if (abstractC19611f != null && (contextMo26109f = abstractC19611f.mo26109f()) != null) {
                                        systemService = contextMo26109f.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                c22905f = new C22905f(new C22907h(AbstractC19611f.b.m26122a(systemService)));
                            } else {
                                c22905f = C22905f.f76386b;
                            }
                        } else {
                            c22905f = AbstractC19611f.f63151c;
                            if (c22905f == null) {
                                c22905f = C22905f.f76386b;
                            }
                        }
                        if (c22905f.f76387a.f76389a.isEmpty()) {
                            String strM26213b = C19645e.m26213b(context);
                            Object systemService2 = context.getSystemService("locale");
                            if (systemService2 != null) {
                                AbstractC19611f.b.m26123b(systemService2, AbstractC19611f.a.m26121a(strM26213b));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                AbstractC19611f.f63154f = true;
                break;
        }
    }
}
