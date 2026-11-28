package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import p278N4.C3831l;

/* JADX INFO: renamed from: androidx.mediarouter.app.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9257l extends DialogFragment {
    private static final String ARGUMENT_SELECTOR = "selector";
    private Dialog mDialog;
    private C3831l mSelector;
    private boolean mUseDynamicGroup = false;

    public C9257l() {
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
        if (dialog != null) {
            if (this.mUseDynamicGroup) {
                ((DialogC9262q) dialog).m13081j();
            } else {
                ((DialogC9254i) dialog).m13069s();
            }
        }
    }

    public DialogC9254i onCreateControllerDialog(Context context, Bundle bundle) {
        return new DialogC9254i(context, 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.mUseDynamicGroup) {
            DialogC9262q dialogC9262qOnCreateDynamicControllerDialog = onCreateDynamicControllerDialog(getContext());
            this.mDialog = dialogC9262qOnCreateDynamicControllerDialog;
            dialogC9262qOnCreateDynamicControllerDialog.m13080i(this.mSelector);
        } else {
            this.mDialog = onCreateControllerDialog(getContext(), bundle);
        }
        return this.mDialog;
    }

    public DialogC9262q onCreateDynamicControllerDialog(Context context) {
        return new DialogC9262q(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog == null || this.mUseDynamicGroup) {
            return;
        }
        ((DialogC9254i) dialog).m13061i(false);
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
        if (dialog == null || !this.mUseDynamicGroup) {
            return;
        }
        ((DialogC9262q) dialog).m13080i(c3831l);
    }

    public void setUseDynamicGroup(boolean z10) {
        if (this.mDialog != null) {
            throw new IllegalStateException("This must be called before creating dialog");
        }
        this.mUseDynamicGroup = z10;
    }
}
