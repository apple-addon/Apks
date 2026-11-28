package p725k2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: k2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19653m {

    /* JADX INFO: renamed from: a */
    public final Context f63387a;

    /* JADX INFO: renamed from: e */
    public CharSequence f63391e;

    /* JADX INFO: renamed from: f */
    public CharSequence f63392f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f63393g;

    /* JADX INFO: renamed from: h */
    public IconCompat f63394h;

    /* JADX INFO: renamed from: i */
    public int f63395i;

    /* JADX INFO: renamed from: j */
    public int f63396j;

    /* JADX INFO: renamed from: l */
    public boolean f63398l;

    /* JADX INFO: renamed from: m */
    public AbstractC19655o f63399m;

    /* JADX INFO: renamed from: n */
    public String f63400n;

    /* JADX INFO: renamed from: o */
    public boolean f63401o;

    /* JADX INFO: renamed from: q */
    public Bundle f63403q;

    /* JADX INFO: renamed from: t */
    public String f63406t;

    /* JADX INFO: renamed from: v */
    public final boolean f63408v;

    /* JADX INFO: renamed from: w */
    public final Notification f63409w;

    /* JADX INFO: renamed from: x */
    @Deprecated
    public final ArrayList<String> f63410x;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C19650j> f63388b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final ArrayList<C19660t> f63389c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final ArrayList<C19650j> f63390d = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public boolean f63397k = true;

    /* JADX INFO: renamed from: p */
    public boolean f63402p = false;

    /* JADX INFO: renamed from: r */
    public int f63404r = 0;

    /* JADX INFO: renamed from: s */
    public int f63405s = 0;

    /* JADX INFO: renamed from: u */
    public int f63407u = 0;

    /* JADX INFO: renamed from: k2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static AudioAttributes m26231a(AudioAttributes.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: b */
        public static AudioAttributes.Builder m26232b() {
            return new AudioAttributes.Builder();
        }

        /* JADX INFO: renamed from: c */
        public static AudioAttributes.Builder m26233c(AudioAttributes.Builder builder, int i10) {
            return builder.setContentType(i10);
        }

        /* JADX INFO: renamed from: d */
        public static AudioAttributes.Builder m26234d(AudioAttributes.Builder builder, int i10) {
            return builder.setUsage(i10);
        }
    }

    public C19653m(Context context, String str) {
        Notification notification = new Notification();
        this.f63409w = notification;
        this.f63387a = context;
        this.f63406t = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f63396j = 0;
        this.f63410x = new ArrayList<>();
        this.f63408v = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m26225b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m26226a() {
        Bundle bundle;
        C19656p c19656p = new C19656p(this);
        C19653m c19653m = c19656p.f63413b;
        AbstractC19655o abstractC19655o = c19653m.f63399m;
        if (abstractC19655o != null) {
            abstractC19655o.mo4458b(c19656p);
        }
        Notification notificationBuild = c19656p.f63412a.build();
        if (abstractC19655o != null) {
            c19653m.f63399m.getClass();
        }
        if (abstractC19655o != null && (bundle = notificationBuild.extras) != null) {
            abstractC19655o.mo26235a(bundle);
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m26227c(CharSequence charSequence) {
        this.f63392f = m26225b(charSequence);
    }

    /* JADX INFO: renamed from: d */
    public final void m26228d(int i10, boolean z10) {
        Notification notification = this.f63409w;
        if (z10) {
            notification.flags = i10 | notification.flags;
        } else {
            notification.flags = (~i10) & notification.flags;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26229e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f30945b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f63394h = iconCompat;
    }

    /* JADX INFO: renamed from: f */
    public final void m26230f(AbstractC19655o abstractC19655o) {
        if (this.f63399m != abstractC19655o) {
            this.f63399m = abstractC19655o;
            if (abstractC19655o == null || abstractC19655o.f63411a == this) {
                return;
            }
            abstractC19655o.f63411a = this;
            m26230f(abstractC19655o);
        }
    }
}
