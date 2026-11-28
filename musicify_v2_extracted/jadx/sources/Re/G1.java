package Re;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4720x0;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4720x0 f17279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f17281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f17282j;

    public G1(Context context, C4720x0 c4720x0, Long l) {
        this.f17280h = true;
        C5538m.h(context);
        Context applicationContext = context.getApplicationContext();
        C5538m.h(applicationContext);
        this.f17273a = applicationContext;
        this.f17281i = l;
        if (c4720x0 != null) {
            this.f17279g = c4720x0;
            this.f17274b = c4720x0.f53922f;
            this.f17275c = c4720x0.f53921e;
            this.f17276d = c4720x0.f53920d;
            this.f17280h = c4720x0.f53919c;
            this.f17278f = c4720x0.f53918b;
            this.f17282j = c4720x0.f53924h;
            Bundle bundle = c4720x0.f53923g;
            if (bundle != null) {
                this.f17277e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
