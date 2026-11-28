package p605df;

import android.R;
import android.content.res.TypedArray;
import android.view.View;
import com.google.android.material.bottomsheet.DialogC17562b;

/* JADX INFO: renamed from: df.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC18150e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17562b f58386a;

    public ViewOnClickListenerC18150e(DialogC17562b dialogC17562b) {
        this.f58386a = dialogC17562b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogC17562b dialogC17562b = this.f58386a;
        if (dialogC17562b.f55894k && dialogC17562b.isShowing()) {
            if (!dialogC17562b.f55896x) {
                TypedArray typedArrayObtainStyledAttributes = dialogC17562b.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                dialogC17562b.f55895l = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
                dialogC17562b.f55896x = true;
            }
            if (dialogC17562b.f55895l) {
                dialogC17562b.cancel();
            }
        }
    }
}
