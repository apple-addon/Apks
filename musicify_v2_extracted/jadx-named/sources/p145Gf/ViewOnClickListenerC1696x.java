package p145Gf;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.mediarouter.app.DialogC9249d;
import com.apple.android.music.commerce.fragments.AbstractC11394p;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;

/* JADX INFO: renamed from: Gf.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1696x implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5538a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5539b;

    public /* synthetic */ ViewOnClickListenerC1696x(Object obj, int i10) {
        this.f5538a = i10;
        this.f5539b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f5539b;
        switch (this.f5538a) {
            case 0:
                C1697y c1697y = (C1697y) obj;
                EditText editText = c1697y.f5541f;
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    EditText editText2 = c1697y.f5541f;
                    if (editText2 == null || !(editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        c1697y.f5541f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        c1697y.f5541f.setTransformationMethod(null);
                    }
                    if (selectionEnd >= 0) {
                        c1697y.f5541f.setSelection(selectionEnd);
                    }
                    c1697y.m2823q();
                    break;
                }
                break;
            case 1:
                ((DialogC9249d) obj).dismiss();
                break;
            case 2:
                AbstractC11394p.m15728d1((AbstractC11394p) obj, 2);
                break;
            default:
                SwipingPageHeaderActionButton swipingPageHeaderActionButton = view instanceof SwipingPageHeaderActionButton ? (SwipingPageHeaderActionButton) view : null;
                MediaEntity mediaEntity = swipingPageHeaderActionButton != null ? swipingPageHeaderActionButton.getMediaEntity() : null;
                Objects.toString(mediaEntity != null ? mediaEntity.getLibraryAttributes() : null);
                ((C11950t0) obj).mo15847t(view, mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
                break;
        }
    }
}
