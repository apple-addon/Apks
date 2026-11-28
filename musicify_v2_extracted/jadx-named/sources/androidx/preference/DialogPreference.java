package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import p462W4.C7408a;
import p462W4.C7410c;
import p462W4.C7411d;
import p462W4.C7416i;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {

    /* JADX INFO: renamed from: p0 */
    public final CharSequence f33386p0;

    /* JADX INFO: renamed from: q0 */
    public final String f33387q0;

    /* JADX INFO: renamed from: r0 */
    public final Drawable f33388r0;

    /* JADX INFO: renamed from: s0 */
    public final String f33389s0;

    /* JADX INFO: renamed from: t0 */
    public final String f33390t0;

    /* JADX INFO: renamed from: u0 */
    public final int f33391u0;

    /* JADX INFO: renamed from: androidx.preference.DialogPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9349a {
        /* JADX INFO: renamed from: r0 */
        Preference mo13225r0(String str);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25109c, i10, i11);
        String string = typedArrayObtainStyledAttributes.getString(9);
        string = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        this.f33386p0 = string;
        if (string == null) {
            this.f33386p0 = this.f33435h;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(8);
        this.f33387q0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.f33388r0 = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        String string3 = typedArrayObtainStyledAttributes.getString(11);
        this.f33389s0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(10);
        this.f33390t0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        this.f33391u0 = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public void mo13224w() {
        DialogFragment c7411d;
        AbstractC9370b abstractC9370b = this.f33423b.f25096i;
        if (abstractC9370b != null) {
            boolean zM13267a = false;
            for (ComponentCallbacksC9028o parentFragment = abstractC9370b; !zM13267a && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof AbstractC9370b.d) {
                    zM13267a = ((AbstractC9370b.d) parentFragment).m13267a();
                }
            }
            if (!zM13267a && (abstractC9370b.getContext() instanceof AbstractC9370b.d)) {
                zM13267a = ((AbstractC9370b.d) abstractC9370b.getContext()).m13267a();
            }
            if (!zM13267a && (abstractC9370b.getActivity() instanceof AbstractC9370b.d)) {
                zM13267a = ((AbstractC9370b.d) abstractC9370b.getActivity()).m13267a();
            }
            if (!zM13267a && abstractC9370b.getParentFragmentManager().m12158E("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (this instanceof EditTextPreference) {
                    c7411d = new C7408a();
                    Bundle bundle = new Bundle(1);
                    bundle.putString("key", this.f33447x);
                    c7411d.setArguments(bundle);
                } else if (this instanceof ListPreference) {
                    c7411d = new C7410c();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", this.f33447x);
                    c7411d.setArguments(bundle2);
                } else {
                    if (!(this instanceof MultiSelectListPreference)) {
                        throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                    }
                    c7411d = new C7411d();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", this.f33447x);
                    c7411d.setArguments(bundle3);
                }
                c7411d.setTargetFragment(abstractC9370b, 0);
                c7411d.show(abstractC9370b.getParentFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
            }
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C20567i.m27117a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public DialogPreference(Context context) {
        this(context, null);
    }
}
