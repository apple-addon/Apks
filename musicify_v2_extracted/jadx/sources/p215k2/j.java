package p215k2;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f61766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f61767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v[] f61768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final int f61771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f61772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f61773h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IconCompat f61774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f61775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PendingIntent f61776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f61777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f61778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList<v> f61779f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f61780g;

        public a(int i10, PendingIntent pendingIntent, String str) {
            this(i10 != 0 ? IconCompat.c(null, "", i10) : null, str, pendingIntent, new Bundle());
        }

        public final j a() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList<v> arrayList3 = this.f61779f;
            if (arrayList3 != null) {
                for (v vVar : arrayList3) {
                    vVar.getClass();
                    arrayList2.add(vVar);
                }
            }
            return new j(this.f61774a, this.f61775b, this.f61776c, this.f61778e, arrayList2.isEmpty() ? null : (v[]) arrayList2.toArray(new v[arrayList2.size()]), arrayList.isEmpty() ? null : (v[]) arrayList.toArray(new v[arrayList.size()]), this.f61777d, this.f61780g);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
            this.f61777d = true;
            this.f61780g = true;
            this.f61774a = iconCompat;
            this.f61775b = m.b(charSequence);
            this.f61776c = pendingIntent;
            this.f61778e = bundle;
            this.f61779f = null;
            this.f61777d = true;
            this.f61780g = true;
        }
    }

    public j(int i10, PendingIntent pendingIntent, String str) {
        this(i10 != 0 ? IconCompat.c(null, "", i10) : null, str, pendingIntent);
    }

    public j(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, true);
    }

    public j(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, v[] vVarArr2, boolean z10, boolean z11) {
        this.f61770e = true;
        this.f61767b = iconCompat;
        if (iconCompat != null && iconCompat.f() == 2) {
            this.f61771f = iconCompat.d();
        }
        this.f61772g = m.b(charSequence);
        this.f61773h = pendingIntent;
        this.f61766a = bundle == null ? new Bundle() : bundle;
        this.f61768c = vVarArr;
        this.f61769d = z10;
        this.f61770e = z11;
    }
}
