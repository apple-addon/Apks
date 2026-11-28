package p491Xe;

import android.util.Property;
import android.view.ViewGroup;
import com.apple.android.music.R;

/* JADX INFO: renamed from: Xe.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7831d extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: a */
    public static final C7831d f26714a = new C7831d(Float.class, "childrenAlpha");

    @Override // android.util.Property
    public final Float get(ViewGroup viewGroup) {
        Float f10 = (Float) viewGroup.getTag(R.id.mtrl_internal_children_alpha_tag);
        return f10 != null ? f10 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public final void set(ViewGroup viewGroup, Float f10) {
        ViewGroup viewGroup2 = viewGroup;
        Float f11 = f10;
        float fFloatValue = f11.floatValue();
        viewGroup2.setTag(R.id.mtrl_internal_children_alpha_tag, f11);
        int childCount = viewGroup2.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            viewGroup2.getChildAt(i10).setAlpha(fFloatValue);
        }
    }
}
