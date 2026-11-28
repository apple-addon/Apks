package p725k2;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: k2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19650j {

    /* JADX INFO: renamed from: a */
    public final Bundle f63368a;

    /* JADX INFO: renamed from: b */
    public IconCompat f63369b;

    /* JADX INFO: renamed from: c */
    public final C19662v[] f63370c;

    /* JADX INFO: renamed from: d */
    public final boolean f63371d;

    /* JADX INFO: renamed from: e */
    public final boolean f63372e;

    /* JADX INFO: renamed from: f */
    @Deprecated
    public final int f63373f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f63374g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f63375h;

    /* JADX INFO: renamed from: k2.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final IconCompat f63376a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f63377b;

        /* JADX INFO: renamed from: c */
        public final PendingIntent f63378c;

        /* JADX INFO: renamed from: d */
        public final boolean f63379d;

        /* JADX INFO: renamed from: e */
        public final Bundle f63380e;

        /* JADX INFO: renamed from: f */
        public final ArrayList<C19662v> f63381f;

        /* JADX INFO: renamed from: g */
        public final boolean f63382g;

        public a(int i10, PendingIntent pendingIntent, String str) {
            this(i10 != 0 ? IconCompat.m11640c(null, "", i10) : null, str, pendingIntent, new Bundle());
        }

        /* JADX INFO: renamed from: a */
        public final C19650j m26219a() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList<C19662v> arrayList3 = this.f63381f;
            if (arrayList3 != null) {
                for (C19662v c19662v : arrayList3) {
                    c19662v.getClass();
                    arrayList2.add(c19662v);
                }
            }
            return new C19650j(this.f63376a, this.f63377b, this.f63378c, this.f63380e, arrayList2.isEmpty() ? null : (C19662v[]) arrayList2.toArray(new C19662v[arrayList2.size()]), arrayList.isEmpty() ? null : (C19662v[]) arrayList.toArray(new C19662v[arrayList.size()]), this.f63379d, this.f63382g);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
            this.f63379d = true;
            this.f63382g = true;
            this.f63376a = iconCompat;
            this.f63377b = C19653m.m26225b(charSequence);
            this.f63378c = pendingIntent;
            this.f63380e = bundle;
            this.f63381f = null;
            this.f63379d = true;
            this.f63382g = true;
        }
    }

    public C19650j(int i10, PendingIntent pendingIntent, String str) {
        this(i10 != 0 ? IconCompat.m11640c(null, "", i10) : null, str, pendingIntent);
    }

    public C19650j(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, true);
    }

    public C19650j(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C19662v[] c19662vArr, C19662v[] c19662vArr2, boolean z10, boolean z11) {
        this.f63372e = true;
        this.f63369b = iconCompat;
        if (iconCompat != null && iconCompat.m11643f() == 2) {
            this.f63373f = iconCompat.m11641d();
        }
        this.f63374g = C19653m.m26225b(charSequence);
        this.f63375h = pendingIntent;
        this.f63368a = bundle == null ? new Bundle() : bundle;
        this.f63370c = c19662vArr;
        this.f63371d = z10;
        this.f63372e = z11;
    }
}
