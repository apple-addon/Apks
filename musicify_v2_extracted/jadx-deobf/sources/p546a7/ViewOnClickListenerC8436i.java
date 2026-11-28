package p546a7;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;
import java.util.Objects;
import p149Gj.C1708A;
import p658gc.C18715d;

/* JADX INFO: renamed from: a7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8436i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f29248b;

    public /* synthetic */ ViewOnClickListenerC8436i(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f29247a = i10;
        this.f29248b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        switch (this.f29247a) {
            case 0:
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) this.f29248b;
                CustomEditText customEditText = amplifyRedeemCodeFragment.f39479d;
                Objects.toString(customEditText != null ? customEditText.getText() : null);
                amplifyRedeemCodeFragment.dismissKeyboard();
                CustomEditText customEditText2 = amplifyRedeemCodeFragment.f39479d;
                String string = (customEditText2 == null || (text = customEditText2.getText()) == null) ? null : text.toString();
                if (string != null && !C1708A.m2860Q(string)) {
                    C18715d c18715dM24829d = C18715d.m24829d();
                    Context context = amplifyRedeemCodeFragment.getContext();
                    c18715dM24829d.getClass();
                    if (!C18715d.m24831f(context)) {
                        C18715d c18715dM24829d2 = C18715d.m24829d();
                        Context context2 = amplifyRedeemCodeFragment.getContext();
                        c18715dM24829d2.getClass();
                        C18715d.m24834i(context2);
                    } else {
                        CustomEditText customEditText3 = amplifyRedeemCodeFragment.f39479d;
                        amplifyRedeemCodeFragment.m15222s1(String.valueOf(customEditText3 != null ? customEditText3.getText() : null));
                    }
                    break;
                }
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$4((CastControllerDialogFragment) this.f29248b, view);
                break;
        }
    }
}
