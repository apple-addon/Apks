package p371Re;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C17279x0;
import ne.C20856m;

/* JADX INFO: renamed from: Re.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5145G1 {

    /* JADX INFO: renamed from: a */
    public final Context f17494a;

    /* JADX INFO: renamed from: b */
    public final String f17495b;

    /* JADX INFO: renamed from: c */
    public final String f17496c;

    /* JADX INFO: renamed from: d */
    public final String f17497d;

    /* JADX INFO: renamed from: e */
    public final Boolean f17498e;

    /* JADX INFO: renamed from: f */
    public final long f17499f;

    /* JADX INFO: renamed from: g */
    public final C17279x0 f17500g;

    /* JADX INFO: renamed from: h */
    public final boolean f17501h;

    /* JADX INFO: renamed from: i */
    public final Long f17502i;

    /* JADX INFO: renamed from: j */
    public final String f17503j;

    public C5145G1(Context context, C17279x0 c17279x0, Long l) {
        this.f17501h = true;
        C20856m.m27427h(context);
        Context applicationContext = context.getApplicationContext();
        C20856m.m27427h(applicationContext);
        this.f17494a = applicationContext;
        this.f17502i = l;
        if (c17279x0 != null) {
            this.f17500g = c17279x0;
            this.f17495b = c17279x0.f55367f;
            this.f17496c = c17279x0.f55366e;
            this.f17497d = c17279x0.f55365d;
            this.f17501h = c17279x0.f55364c;
            this.f17499f = c17279x0.f55363b;
            this.f17503j = c17279x0.f55369h;
            Bundle bundle = c17279x0.f55368g;
            if (bundle != null) {
                this.f17498e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
