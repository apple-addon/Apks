package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e extends DialogFragment {
    private static final String ARGUMENT_SELECTOR = "selector";
    private Dialog mDialog;
    private N4.l mSelector;
    private boolean mUseDynamicGroup = false;

    public e() {
        setCancelable(true);
    }

    private void ensureRouteSelector() {
        if (this.mSelector == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.mSelector = N4.l.b(arguments.getBundle(ARGUMENT_SELECTOR));
            }
            if (this.mSelector == null) {
                this.mSelector = N4.l.f12822c;
            }
        }
    }

    public N4.l getRouteSelector() {
        ensureRouteSelector();
        return this.mSelector;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.mDialog;
        if (dialog == null) {
            return;
        }
        if (!this.mUseDynamicGroup) {
            d dVar = (d) dialog;
            dVar.getWindow().setLayout(n.a(dVar.getContext()), -2);
        } else {
            o oVar = (o) dialog;
            Context context = oVar.f32288h;
            oVar.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : n.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }

    public d onCreateChooserDialog(Context context, Bundle bundle) {
        return new d(context, 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.mUseDynamicGroup) {
            o oVarOnCreateDynamicChooserDialog = onCreateDynamicChooserDialog(getContext());
            this.mDialog = oVarOnCreateDynamicChooserDialog;
            oVarOnCreateDynamicChooserDialog.f(getRouteSelector());
        } else {
            d dVarOnCreateChooserDialog = onCreateChooserDialog(getContext(), bundle);
            this.mDialog = dVarOnCreateChooserDialog;
            dVarOnCreateChooserDialog.h(getRouteSelector());
        }
        return this.mDialog;
    }

    public o onCreateDynamicChooserDialog(Context context) {
        return new o(context);
    }

    public void setRouteSelector(N4.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        ensureRouteSelector();
        if (this.mSelector.equals(lVar)) {
            return;
        }
        this.mSelector = lVar;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBundle(ARGUMENT_SELECTOR, lVar.f12823a);
        setArguments(arguments);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            if (this.mUseDynamicGroup) {
                ((o) dialog).f(lVar);
            } else {
                ((d) dialog).h(lVar);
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
