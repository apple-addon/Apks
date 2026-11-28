package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import p218k5.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends DialogFragment implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogPreference f32989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f32990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f32991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f32992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f32993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BitmapDrawable f32995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32996h;

    /* JADX INFO: renamed from: androidx.preference.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0394a {
        public static void a(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    public final DialogPreference d1() {
        if (this.f32989a == null) {
            this.f32989a = (DialogPreference) ((DialogPreference.a) getTargetFragment()).r0(requireArguments().getString("key"));
        }
        return this.f32989a;
    }

    public void e1(View view) {
        int i10;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f32993e;
            if (TextUtils.isEmpty(charSequence)) {
                i10 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i10 = 0;
            }
            if (viewFindViewById.getVisibility() != i10) {
                viewFindViewById.setVisibility(i10);
            }
        }
    }

    public abstract void f1(boolean z10);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f32996h = i10;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.a aVar = (DialogPreference.a) targetFragment;
        String string = requireArguments().getString("key");
        if (bundle != null) {
            this.f32990b = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f32991c = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f32992d = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f32993e = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f32994f = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f32995g = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.r0(string);
        this.f32989a = dialogPreference;
        this.f32990b = dialogPreference.f32886p0;
        this.f32991c = dialogPreference.f32889s0;
        this.f32992d = dialogPreference.f32890t0;
        this.f32993e = dialogPreference.f32887q0;
        this.f32994f = dialogPreference.f32891u0;
        Drawable drawable = dialogPreference.f32888r0;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f32995g = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f32995g = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.f32996h = -2;
        androidx.appcompat.app.d.a title = new androidx.appcompat.app.d.a(requireContext()).setTitle(this.f32990b);
        title.f29340a.f29314c = this.f32995g;
        title.c(this.f32991c, this);
        title.b(this.f32992d, this);
        requireContext();
        int i10 = this.f32994f;
        View viewInflate = i10 != 0 ? getLayoutInflater().inflate(i10, (ViewGroup) null) : null;
        if (viewInflate != null) {
            e1(viewInflate);
            title.setView(viewInflate);
        } else {
            title.f29340a.f29317f = this.f32993e;
        }
        g1(title);
        androidx.appcompat.app.d dVarCreate = title.create();
        if (this instanceof W4.a) {
            C0394a.a(dVarCreate.getWindow());
        }
        return dVarCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        f1(this.f32996h == -1);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f32990b);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f32991c);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f32992d);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f32993e);
        bundle.putInt("PreferenceDialogFragment.layout", this.f32994f);
        BitmapDrawable bitmapDrawable = this.f32995g;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    public void g1(androidx.appcompat.app.d.a aVar) {
    }
}
