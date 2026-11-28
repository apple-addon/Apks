package p215k2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f61785a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f61789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f61790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f61791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f61792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61794j;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f61796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f61797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f61798o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bundle f61800q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f61803t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f61805v;
    public final Notification w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Deprecated
    public final ArrayList<String> f61806x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<j> f61786b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<t> f61787c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<j> f61788d = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61795k = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f61799p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f61801r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f61802s = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f61804u = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static AudioAttributes a(AudioAttributes.Builder builder) {
            return builder.build();
        }

        public static AudioAttributes.Builder b() {
            return new AudioAttributes.Builder();
        }

        public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
            return builder.setContentType(i10);
        }

        public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
            return builder.setUsage(i10);
        }
    }

    public m(Context context, String str) {
        Notification notification = new Notification();
        this.w = notification;
        this.f61785a = context;
        this.f61803t = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f61794j = 0;
        this.f61806x = new ArrayList<>();
        this.f61805v = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        p pVar = new p(this);
        m mVar = pVar.f61809b;
        o oVar = mVar.f61796m;
        if (oVar != null) {
            oVar.b(pVar);
        }
        Notification notificationBuild = pVar.f61808a.build();
        if (oVar != null) {
            mVar.f61796m.getClass();
        }
        if (oVar != null && (bundle = notificationBuild.extras) != null) {
            oVar.a(bundle);
        }
        return notificationBuild;
    }

    public final void c(CharSequence charSequence) {
        this.f61790f = b(charSequence);
    }

    public final void d(int i10, boolean z10) {
        Notification notification = this.w;
        if (z10) {
            notification.flags = i10 | notification.flags;
        } else {
            notification.flags = (~i10) & notification.flags;
        }
    }

    public final void e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f30493b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f61792h = iconCompat;
    }

    public final void f(o oVar) {
        if (this.f61796m != oVar) {
            this.f61796m = oVar;
            if (oVar == null || oVar.f61807a == this) {
                return;
            }
            oVar.f61807a = this;
            f(oVar);
        }
    }
}
