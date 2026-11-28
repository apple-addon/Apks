package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import p278N4.C3831l;

/* JADX INFO: renamed from: androidx.mediarouter.app.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9250e extends DialogFragment {
    private static final String ARGUMENT_SELECTOR = "selector";
    private Dialog mDialog;
    private C3831l mSelector;
    private boolean mUseDynamicGroup = false;

    public C9250e() {
        setCancelable(true);
    }

    private void ensureRouteSelector() {
        if (this.mSelector == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.mSelector = C3831l.m5873b(arguments.getBundle(ARGUMENT_SELECTOR));
            }
            if (this.mSelector == null) {
                this.mSelector = C3831l.f12980c;
            }
        }
    }

    public C3831l getRouteSelector() {
        ensureRouteSelector();
        return this.mSelector;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.mDialog;
        if (dialog == null) {
            return;
        }
        if (!this.mUseDynamicGroup) {
            DialogC9249d dialogC9249d = (DialogC9249d) dialog;
            dialogC9249d.getWindow().setLayout(C9259n.m13073a(dialogC9249d.getContext()), -2);
        } else {
            DialogC9260o dialogC9260o = (DialogC9260o) dialog;
            Context context = dialogC9260o.f32775h;
            dialogC9260o.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : C9259n.m13073a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }

    public DialogC9249d onCreateChooserDialog(Context context, Bundle bundle) {
        return new DialogC9249d(context, 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.mUseDynamicGroup) {
            DialogC9260o dialogC9260oOnCreateDynamicChooserDialog = onCreateDynamicChooserDialog(getContext());
            this.mDialog = dialogC9260oOnCreateDynamicChooserDialog;
            dialogC9260oOnCreateDynamicChooserDialog.m13075f(getRouteSelector());
        } else {
            DialogC9249d dialogC9249dOnCreateChooserDialog = onCreateChooserDialog(getContext(), bundle);
            this.mDialog = dialogC9249dOnCreateChooserDialog;
            dialogC9249dOnCreateChooserDialog.m13056h(getRouteSelector());
        }
        return this.mDialog;
    }

    public DialogC9260o onCreateDynamicChooserDialog(Context context) {
        return new DialogC9260o(context);
    }

    public void setRouteSelector(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        ensureRouteSelector();
        if (this.mSelector.equals(c3831l)) {
            return;
        }
        this.mSelector = c3831l;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBundle(ARGUMENT_SELECTOR, c3831l.f12981a);
        setArguments(arguments);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            if (this.mUseDynamicGroup) {
                ((DialogC9260o) dialog).m13075f(c3831l);
            } else {
                ((DialogC9249d) dialog).m13056h(c3831l);
            }
        }
    }

    public void setUseDynamicGroup(boolean z10) {
        if (this.mDialog != null) {
            throw new IllegalStateException("This must be called before creating dialog");
        }
        this.mUseDynamicGroup = z10;
    }
}
