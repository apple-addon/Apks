package com.apple.android.music.mli;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;

/* JADX INFO: renamed from: com.apple.android.music.mli.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13353b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46720b;

    public /* synthetic */ ViewOnClickListenerC13353b(Object obj, int i10) {
        this.f46719a = i10;
        this.f46720b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f46720b;
        switch (this.f46719a) {
            case 0:
                ((MLIFragment) obj).m16948d1().close();
                break;
            case 1:
                ((PlaybackQueueItemProvider) obj).release(true);
                break;
            default:
                NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) obj;
                ActivityC9033t activity = notificationsSettingsFragment.getActivity();
                String packageName = activity != null ? activity.getPackageName() : null;
                Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
                notificationsSettingsFragment.startActivity(intent);
                break;
        }
    }
}
