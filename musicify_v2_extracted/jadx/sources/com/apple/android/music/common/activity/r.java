package com.apple.android.music.common.activity;

import Nj.C1699g;
import Nj.Y;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4167p;
import java.io.File;
import kotlin.Unit;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f41330a;

    public r(BaseActivity baseActivity) {
        this.f41330a = baseActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseActivity baseActivity = this.f41330a;
        try {
            p235l2.a.a(baseActivity, "android.permission.WRITE_EXTERNAL_STORAGE");
            W6.a aVar = R6.b.f16945b;
            if (aVar != null) {
                ((Xh.a) aVar.f24791a).c(new V6.a(-1, 0, 0, "flush", "", false));
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            String absolutePath = new File(AppleMusicApplication.a.a().getFilesDir(), "apple_music_logcat.txt").getAbsolutePath();
            t tVar = new t();
            C4153i c4153i = C4153i.f51285a;
            Xj.c cVar = Y.f13596a;
            if (C1699g.f(Xj.b.f26480b, new C4167p(baseActivity, absolutePath, null), tVar) != p129fi.a.COROUTINE_SUSPENDED) {
                Unit unit = Unit.f62964a;
            }
        } catch (Exception e10) {
            e10.toString();
        }
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60717M, Boolean.FALSE);
    }
}
