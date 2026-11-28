package p009a7;

import Gj.A;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;
import java.util.Objects;
import p144gc.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f28838b;

    public /* synthetic */ i(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f28837a = i10;
        this.f28838b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        switch (this.f28837a) {
            case 0:
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) this.f28838b;
                CustomEditText customEditText = amplifyRedeemCodeFragment.f38315d;
                Objects.toString(customEditText != null ? customEditText.getText() : null);
                amplifyRedeemCodeFragment.dismissKeyboard();
                CustomEditText customEditText2 = amplifyRedeemCodeFragment.f38315d;
                String string = (customEditText2 == null || (text = customEditText2.getText()) == null) ? null : text.toString();
                if (string != null && !A.Q(string)) {
                    d dVarD = d.d();
                    Context context = amplifyRedeemCodeFragment.getContext();
                    dVarD.getClass();
                    if (!d.f(context)) {
                        d dVarD2 = d.d();
                        Context context2 = amplifyRedeemCodeFragment.getContext();
                        dVarD2.getClass();
                        d.i(context2);
                    } else {
                        CustomEditText customEditText3 = amplifyRedeemCodeFragment.f38315d;
                        amplifyRedeemCodeFragment.s1(String.valueOf(customEditText3 != null ? customEditText3.getText() : null));
                    }
                    break;
                }
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$4((CastControllerDialogFragment) this.f28838b, view);
                break;
        }
    }
}
