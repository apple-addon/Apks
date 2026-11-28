package p491Xe;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: Xe.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7832e extends Property<Drawable, Integer> {

    /* JADX INFO: renamed from: a */
    public static final C7832e f26715a;

    static {
        C7832e c7832e = new C7832e(Integer.class, "drawableAlphaCompat");
        new WeakHashMap();
        f26715a = c7832e;
    }

    @Override // android.util.Property
    public final Integer get(Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }

    @Override // android.util.Property
    public final void set(Drawable drawable, Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
