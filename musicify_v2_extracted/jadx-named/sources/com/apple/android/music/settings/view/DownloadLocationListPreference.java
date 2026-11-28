package com.apple.android.music.settings.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.ArrayList;
import p325Pa.ViewOnClickListenerC4598a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DownloadLocationListPreference extends ListPreference {
    public DownloadLocationListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo13224w() {
        if (MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
            return;
        }
        if (!C12357a.m16316l()) {
            super.mo13224w();
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        Context context = this.f33421a;
        arrayList.add(new C11378b.d(context.getString(R.string.ok), new ViewOnClickListenerC4598a()));
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).m15648n0(context.getString(R.string.transfer_error_download_in_progress_dialog_title), arrayList, context.getString(R.string.transfer_error_download_in_progress_dialog_text));
        }
    }

    public DownloadLocationListPreference(Context context) {
        super(context);
    }
}
