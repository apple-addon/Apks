package com.apple.android.music.common.activity;

import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15579p;
import fi.EnumC18475a;
import java.io.File;
import kotlin.Unit;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p363R6.C5033b;
import p444V6.C7047a;
import p464W6.C7418a;
import p494Xh.C7845a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19422c;
import p742l2.C20117a;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11810r implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseActivity f42522a;

    public ViewOnClickListenerC11810r(BaseActivity baseActivity) {
        this.f42522a = baseActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseActivity baseActivity = this.f42522a;
        try {
            C20117a.m26661a(baseActivity, "android.permission.WRITE_EXTERNAL_STORAGE");
            C7418a c7418a = C5033b.f17161b;
            if (c7418a != null) {
                ((C7845a) c7418a.f25121a).mo1744c(new C7047a(-1, 0, 0, "flush", "", false));
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            String absolutePath = new File(AppleMusicApplication.C10541a.m15193a().getFilesDir(), "apple_music_logcat.txt").getAbsolutePath();
            C11812t c11812t = new C11812t();
            C15564i c15564i = C15564i.f52666a;
            C7858c c7858c = C4087Y.f13770a;
            if (C4101g.m6224f(ExecutorC7857b.f26834b, new C15579p(baseActivity, absolutePath, null), c11812t) != EnumC18475a.COROUTINE_SUSPENDED) {
                Unit unit = Unit.f64582a;
            }
        } catch (Exception e10) {
            e10.toString();
        }
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62297M, Boolean.FALSE);
    }
}
