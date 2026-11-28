package p145Gf;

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
import com.google.android.material.search.C17646c;
import com.google.android.material.search.C17648e;
import com.google.android.material.textfield.TextInputLayout;
import p112F3.C1255m;
import p196J4.AbstractServiceC2732k3;
import p196J4.C2544B;
import p196J4.C2754o1;
import p725k2.C19653m;
import p725k2.C19657q;

/* JADX INFO: renamed from: Gf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1672A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5444b;

    public /* synthetic */ RunnableC1672A(C2754o1 c2754o1, C2754o1.c cVar) {
        this.f5443a = 1;
        this.f5444b = c2754o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlaybackService.C13610a c13610a;
        switch (this.f5443a) {
            case 0:
                ((TextInputLayout) this.f5444b).f56706d.requestLayout();
                return;
            case 1:
                C2544B c2544bMo4053h = ((C2754o1) this.f5444b).mo4053h();
                c2544bMo4053h.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4053h.f8089e.getLooper());
                C2544B.a aVar = c2544bMo4053h.f8088d;
                aVar.getClass();
                C2544B.a.m4139m();
                aVar.mo4141j();
                return;
            case 2:
                AbstractServiceC2732k3 abstractServiceC2732k3 = (AbstractServiceC2732k3) this.f5444b;
                synchronized (abstractServiceC2732k3.f8773b) {
                    c13610a = abstractServiceC2732k3.f8779h;
                    break;
                }
                if (c13610a != null) {
                    int i10 = MediaPlaybackService.f47336U;
                    int i11 = Build.VERSION.SDK_INT;
                    MediaPlaybackService mediaPlaybackService = MediaPlaybackService.this;
                    if (i11 < 36 || mediaPlaybackService.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                        NotificationManager notificationManager = new C19657q(mediaPlaybackService).f63420a;
                        if (notificationManager.getNotificationChannel("playback") == null) {
                            notificationManager.createNotificationChannel(new NotificationChannel("playback", mediaPlaybackService.getString(R.string.playback_notification_channel_name), 3));
                        }
                        C19653m c19653m = new C19653m(mediaPlaybackService, "playback");
                        c19653m.f63409w.icon = R.drawable.media3_notification_small_icon;
                        c19653m.f63391e = C19653m.m26225b("medialibraryservice notification");
                        c19653m.f63396j = 0;
                        c19653m.m26228d(16, true);
                        Notification notificationM26226a = c19653m.m26226a();
                        Bundle bundle = notificationM26226a.extras;
                        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                            notificationManager.notify(null, 41251, notificationM26226a);
                            return;
                        }
                        C19657q.a aVar2 = new C19657q.a(mediaPlaybackService.getPackageName(), notificationM26226a);
                        synchronized (C19657q.f63418e) {
                            try {
                                if (C19657q.f63419f == null) {
                                    C19657q.f63419f = new C19657q.c(mediaPlaybackService.getApplicationContext());
                                }
                                C19657q.f63419f.f63426b.obtainMessage(0, aVar2).sendToTarget();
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
                C17648e c17648e = (C17648e) this.f5444b;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = c17648e.f56446c;
                clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
                AnimatorSet animatorSetM22471h = c17648e.m22471h(true);
                animatorSetM22471h.addListener(new C17646c(c17648e));
                animatorSetM22471h.start();
                return;
        }
    }

    public /* synthetic */ RunnableC1672A(Object obj, int i10) {
        this.f5443a = i10;
        this.f5444b = obj;
    }
}
