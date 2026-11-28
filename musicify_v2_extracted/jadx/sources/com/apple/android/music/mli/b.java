package com.apple.android.music.mli;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45477b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f45476a = i10;
        this.f45477b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f45477b;
        switch (this.f45476a) {
            case 0:
                ((MLIFragment) obj).d1().close();
                break;
            case 1:
                ((PlaybackQueueItemProvider) obj).release(true);
                break;
            default:
                NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) obj;
                ActivityC2871t activity = notificationsSettingsFragment.getActivity();
                String packageName = activity != null ? activity.getPackageName() : null;
                Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
                notificationsSettingsFragment.startActivity(intent);
                break;
        }
    }
}
