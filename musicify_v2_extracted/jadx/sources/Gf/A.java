package Gf;

import J4.AbstractServiceC1423k3;
import J4.B;
import J4.C1441o1;
import android.animation.AnimatorSet;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import com.apple.android.music.R;
import com.apple.android.music.player.MediaPlaybackService;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5403b;

    public /* synthetic */ A(C1441o1 c1441o1, C1441o1.c cVar) {
        this.f5402a = 1;
        this.f5403b = c1441o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlaybackService.a aVar;
        switch (this.f5402a) {
            case 0:
                ((TextInputLayout) this.f5403b).f55236d.requestLayout();
                return;
            case 1:
                B bH = ((C1441o1) this.f5403b).h();
                bH.getClass();
                F3.m.y(Looper.myLooper() == bH.f7998e.getLooper());
                B.a aVar2 = bH.f7997d;
                aVar2.getClass();
                B.a.m();
                aVar2.j();
                return;
            case 2:
                AbstractServiceC1423k3 abstractServiceC1423k3 = (AbstractServiceC1423k3) this.f5403b;
                synchronized (abstractServiceC1423k3.f8674b) {
                    aVar = abstractServiceC1423k3.f8680h;
                    break;
                }
                if (aVar != null) {
                    int i10 = MediaPlaybackService.f46069U;
                    int i11 = Build.VERSION.SDK_INT;
                    MediaPlaybackService mediaPlaybackService = MediaPlaybackService.this;
                    if (i11 < 36 || mediaPlaybackService.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                        NotificationManager notificationManager = new p215k2.q(mediaPlaybackService).f61816a;
                        if (notificationManager.getNotificationChannel("playback") == null) {
                            notificationManager.createNotificationChannel(new NotificationChannel("playback", mediaPlaybackService.getString(R.string.playback_notification_channel_name), 3));
                        }
                        p215k2.m mVar = new p215k2.m(mediaPlaybackService, "playback");
                        mVar.w.icon = R.drawable.media3_notification_small_icon;
                        mVar.f61789e = p215k2.m.b("medialibraryservice notification");
                        mVar.f61794j = 0;
                        mVar.d(16, true);
                        Notification notificationA = mVar.a();
                        Bundle bundle = notificationA.extras;
                        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                            notificationManager.notify(null, 41251, notificationA);
                            return;
                        }
                        k2.q.a aVar3 = new k2.q.a(mediaPlaybackService.getPackageName(), notificationA);
                        synchronized (p215k2.q.f61814e) {
                            try {
                                if (p215k2.q.f61815f == null) {
                                    p215k2.q.f61815f = new k2.q.c(mediaPlaybackService.getApplicationContext());
                                }
                                p215k2.q.f61815f.f61822b.obtainMessage(0, aVar3).sendToTarget();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        notificationManager.cancel(null, 41251);
                        return;
                    }
                    return;
                }
                return;
            default:
                com.google.android.material.search.e eVar = (com.google.android.material.search.e) this.f5403b;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = eVar.f54983c;
                clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
                AnimatorSet animatorSetH = eVar.h(true);
                animatorSetH.addListener(new com.google.android.material.search.c(eVar));
                animatorSetH.start();
                return;
        }
    }

    public /* synthetic */ A(Object obj, int i10) {
        this.f5402a = i10;
        this.f5403b = obj;
    }
}
