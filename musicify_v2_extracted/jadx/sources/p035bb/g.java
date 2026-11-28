package p035bb;

import Sb.C2279s1;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.social.lightidentity.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35610b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f35609a = i10;
        this.f35610b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PackageManager packageManager;
        switch (this.f35609a) {
            case 0:
                a aVar = (a) this.f35610b;
                C2279s1 c2279s1 = aVar.f50291d;
                if (c2279s1 != null) {
                    String string = aVar.getString(R.string.shareplay_dialog_title);
                    Context context = aVar.getContext();
                    c2279s1.b(string, Integer.valueOf((context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("android.hardware.camera.any")) ? R.array.select_image_dialog_items_with_remove_no_camera : R.array.select_image_dialog_items_with_remove));
                }
                break;
            default:
                SearchLandingEpoxyController.onModelBound$lambda$18((SearchLandingEpoxyController) this.f35610b, view);
                break;
        }
    }
}
