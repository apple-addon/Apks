package Gf;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.apple.android.music.commerce.fragments.AbstractC3382p;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5493b;

    public /* synthetic */ x(Object obj, int i10) {
        this.f5492a = i10;
        this.f5493b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f5493b;
        switch (this.f5492a) {
            case 0:
                y yVar = (y) obj;
                EditText editText = yVar.f5495f;
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    EditText editText2 = yVar.f5495f;
                    if (editText2 == null || !(editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        yVar.f5495f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        yVar.f5495f.setTransformationMethod(null);
                    }
                    if (selectionEnd >= 0) {
                        yVar.f5495f.setSelection(selectionEnd);
                    }
                    yVar.q();
                    break;
                }
                break;
            case 1:
                ((androidx.mediarouter.app.d) obj).dismiss();
                break;
            case 2:
                AbstractC3382p.d1((AbstractC3382p) obj, 2);
                break;
            default:
                SwipingPageHeaderActionButton swipingPageHeaderActionButton = view instanceof SwipingPageHeaderActionButton ? (SwipingPageHeaderActionButton) view : null;
                MediaEntity mediaEntity = swipingPageHeaderActionButton != null ? swipingPageHeaderActionButton.getMediaEntity() : null;
                Objects.toString(mediaEntity != null ? mediaEntity.getLibraryAttributes() : null);
                ((C3492t0) obj).t(view, mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
                break;
        }
    }
}
