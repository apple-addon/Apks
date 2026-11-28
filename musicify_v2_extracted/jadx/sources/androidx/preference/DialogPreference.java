package androidx.preference;

import W4.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final CharSequence f32886p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final String f32887q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final Drawable f32888r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final String f32889s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final String f32890t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int f32891u0;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Preference r0(String str);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24780c, i10, i11);
        String string = typedArrayObtainStyledAttributes.getString(9);
        string = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        this.f32886p0 = string;
        if (string == null) {
            this.f32886p0 = this.f32935h;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(8);
        this.f32887q0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.f32888r0 = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        String string3 = typedArrayObtainStyledAttributes.getString(11);
        this.f32889s0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(10);
        this.f32890t0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        this.f32891u0 = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void w() {
        DialogFragment dVar;
        b bVar = this.f32923b.f24768i;
        if (bVar != null) {
            boolean zA = false;
            for (ComponentCallbacksC2867o parentFragment = bVar; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof b.d) {
                    zA = ((b.d) parentFragment).a();
                }
            }
            if (!zA && (bVar.getContext() instanceof b.d)) {
                zA = ((b.d) bVar.getContext()).a();
            }
            if (!zA && (bVar.getActivity() instanceof b.d)) {
                zA = ((b.d) bVar.getActivity()).a();
            }
            if (!zA && bVar.getParentFragmentManager().E("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (this instanceof EditTextPreference) {
                    dVar = new W4.a();
                    Bundle bundle = new Bundle(1);
                    bundle.putString("key", this.f32946x);
                    dVar.setArguments(bundle);
                } else if (this instanceof ListPreference) {
                    dVar = new W4.c();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", this.f32946x);
                    dVar.setArguments(bundle2);
                } else {
                    if (!(this instanceof MultiSelectListPreference)) {
                        throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                    }
                    dVar = new W4.d();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", this.f32946x);
                    dVar.setArguments(bundle3);
                }
                dVar.setTargetFragment(bVar, 0);
                dVar.show(bVar.getParentFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
            }
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p253m2.i.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public DialogPreference(Context context) {
        this(context, null);
    }
}
