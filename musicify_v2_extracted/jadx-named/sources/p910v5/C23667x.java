package p910v5;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: v5.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23667x {

    /* JADX INFO: renamed from: a */
    public static final a f79149a = new a(Float.class, "translationAlpha");

    /* JADX INFO: renamed from: b */
    public static final b f79150b = new b(Rect.class, "clipBounds");

    /* JADX INFO: renamed from: v5.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(view.getTransitionAlpha());
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            view.setTransitionAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: v5.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Property<View, Rect> {
        @Override // android.util.Property
        public final Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }
}
