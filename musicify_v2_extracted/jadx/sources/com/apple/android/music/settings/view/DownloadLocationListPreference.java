package com.apple.android.music.settings.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.controller.a;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DownloadLocationListPreference extends ListPreference {
    public DownloadLocationListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public final void w() {
        if (MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
            return;
        }
        if (!a.l()) {
            super.w();
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        Context context = this.f32921a;
        arrayList.add(new C3368b.d(context.getString(R.string.ok), new Pa.a()));
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).n0(context.getString(R.string.transfer_error_download_in_progress_dialog_title), arrayList, context.getString(R.string.transfer_error_download_in_progress_dialog_text));
        }
    }

    public DownloadLocationListPreference(Context context) {
        super(context);
    }
}
