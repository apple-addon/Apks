package bb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.social.lightidentity.C15221a;
import p389Sb.C6138s1;

/* JADX INFO: renamed from: bb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC9913g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36157b;

    public /* synthetic */ ViewOnClickListenerC9913g(Object obj, int i10) {
        this.f36156a = i10;
        this.f36157b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PackageManager packageManager;
        switch (this.f36156a) {
            case 0:
                C15221a c15221a = (C15221a) this.f36157b;
                C6138s1 c6138s1 = c15221a.f51662d;
                if (c6138s1 != null) {
                    String string = c15221a.getString(R.string.shareplay_dialog_title);
                    Context context = c15221a.getContext();
                    c6138s1.mo8432b(string, Integer.valueOf((context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("android.hardware.camera.any")) ? R.array.select_image_dialog_items_with_remove_no_camera : R.array.select_image_dialog_items_with_remove));
                }
                break;
            default:
                SearchLandingEpoxyController.onModelBound$lambda$18((SearchLandingEpoxyController) this.f36157b, view);
                break;
        }
    }
}
