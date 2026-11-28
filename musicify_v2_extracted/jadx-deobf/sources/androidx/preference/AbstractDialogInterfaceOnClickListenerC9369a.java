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
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.fragment.app.DialogFragment;
import p462W4.C7408a;
import p728k5.InterfaceC19679e;

/* JADX INFO: renamed from: androidx.preference.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC9369a extends DialogFragment implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public DialogPreference f33490a;

    /* JADX INFO: renamed from: b */
    public CharSequence f33491b;

    /* JADX INFO: renamed from: c */
    public CharSequence f33492c;

    /* JADX INFO: renamed from: d */
    public CharSequence f33493d;

    /* JADX INFO: renamed from: e */
    public CharSequence f33494e;

    /* JADX INFO: renamed from: f */
    public int f33495f;

    /* JADX INFO: renamed from: g */
    public BitmapDrawable f33496g;

    /* JADX INFO: renamed from: h */
    public int f33497h;

    /* JADX INFO: renamed from: androidx.preference.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m13262a(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final DialogPreference m13261d1() {
        if (this.f33490a == null) {
            this.f33490a = (DialogPreference) ((DialogPreference.InterfaceC9349a) getTargetFragment()).mo13225r0(requireArguments().getString("key"));
        }
        return this.f33490a;
    }

    /* JADX INFO: renamed from: e1 */
    public void mo9844e1(View view) {
        int i10;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f33494e;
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

    /* JADX INFO: renamed from: f1 */
    public abstract void mo9845f1(boolean z10);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f33497h = i10;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC19679e targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.InterfaceC9349a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.InterfaceC9349a interfaceC9349a = (DialogPreference.InterfaceC9349a) targetFragment;
        String string = requireArguments().getString("key");
        if (bundle != null) {
            this.f33491b = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f33492c = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f33493d = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f33494e = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f33495f = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f33496g = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) interfaceC9349a.mo13225r0(string);
        this.f33490a = dialogPreference;
        this.f33491b = dialogPreference.f33386p0;
        this.f33492c = dialogPreference.f33389s0;
        this.f33493d = dialogPreference.f33390t0;
        this.f33494e = dialogPreference.f33387q0;
        this.f33495f = dialogPreference.f33391u0;
        Drawable drawable = dialogPreference.f33388r0;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f33496g = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f33496g = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.f33497h = -2;
        DialogInterfaceC8598d.a title = new DialogInterfaceC8598d.a(requireContext()).setTitle(this.f33491b);
        title.f29760a.f29733c = this.f33496g;
        title.m11194c(this.f33492c, this);
        title.m11193b(this.f33493d, this);
        requireContext();
        int i10 = this.f33495f;
        View viewInflate = i10 != 0 ? getLayoutInflater().inflate(i10, (ViewGroup) null) : null;
        if (viewInflate != null) {
            mo9844e1(viewInflate);
            title.setView(viewInflate);
        } else {
            title.f29760a.f29736f = this.f33494e;
        }
        mo9848g1(title);
        DialogInterfaceC8598d dialogInterfaceC8598dCreate = title.create();
        if (this instanceof C7408a) {
            a.m13262a(dialogInterfaceC8598dCreate.getWindow());
        }
        return dialogInterfaceC8598dCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        mo9845f1(this.f33497h == -1);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f33491b);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f33492c);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f33493d);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f33494e);
        bundle.putInt("PreferenceDialogFragment.layout", this.f33495f);
        BitmapDrawable bitmapDrawable = this.f33496g;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    /* JADX INFO: renamed from: g1 */
    public void mo9848g1(DialogInterfaceC8598d.a aVar) {
    }
}
