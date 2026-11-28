package com.google.android.exoplayer2.offline;

import F.C1094b;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import p352r2.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52532b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f52531a = i10;
        this.f52532b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p352r2.f fVar;
        Object systemService;
        Context contextF;
        switch (this.f52531a) {
            case 0:
                ((DownloadHelper) this.f52532b).lambda$onMediaPrepared$2();
                break;
            default:
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33) {
                    Context context = (Context) this.f52532b;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i10 >= 33) {
                            C1094b<WeakReference<p212k.f>> c1094b = p212k.f.f61557g;
                            c1094b.getClass();
                            C1094b.a aVar = new C1094b.a();
                            while (true) {
                                if (aVar.hasNext()) {
                                    p212k.f fVar2 = (p212k.f) ((WeakReference) aVar.next()).get();
                                    if (fVar2 != null && (contextF = fVar2.f()) != null) {
                                        systemService = contextF.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                fVar = new p352r2.f(new h(k.f.b.a(systemService)));
                            } else {
                                fVar = p352r2.f.f74668b;
                            }
                        } else {
                            fVar = p212k.f.f61553c;
                            if (fVar == null) {
                                fVar = p352r2.f.f74668b;
                            }
                        }
                        if (fVar.f74669a.f74671a.isEmpty()) {
                            String strB = p215k2.e.b(context);
                            Object systemService2 = context.getSystemService("locale");
                            if (systemService2 != null) {
                                k.f.b.b(systemService2, k.f.a.a(strB));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                p212k.f.f61556f = true;
                break;
        }
    }
}
