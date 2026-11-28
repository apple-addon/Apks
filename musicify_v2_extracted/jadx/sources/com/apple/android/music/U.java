package com.apple.android.music;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {
    public static Context a() {
        int i10;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Resources resources = AppleMusicApplication.a.a().getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        int i11 = resources.getConfiguration().uiMode & (-49);
        int i12 = p212k.f.f61552b;
        if (i12 != 1) {
            i10 = i12 != 2 ? resources.getConfiguration().uiMode : i11 | 32;
        } else {
            i10 = i11 | 16;
        }
        configuration.uiMode = i10;
        Context contextCreateConfigurationContext = AppleMusicApplication.a.c().createConfigurationContext(configuration);
        kotlin.jvm.internal.l.f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }
}
