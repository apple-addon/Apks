package com.apple.android.music;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import kotlin.jvm.internal.C19981l;
import p722k.AbstractC19611f;

/* JADX INFO: renamed from: com.apple.android.music.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10595U {
    /* JADX INFO: renamed from: a */
    public static Context m15213a() {
        int i10;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        int i11 = resources.getConfiguration().uiMode & (-49);
        int i12 = AbstractC19611f.f63150b;
        if (i12 != 1) {
            i10 = i12 != 2 ? resources.getConfiguration().uiMode : i11 | 32;
        } else {
            i10 = i11 | 16;
        }
        configuration.uiMode = i10;
        Context contextCreateConfigurationContext = AppleMusicApplication.C10541a.m15195c().createConfigurationContext(configuration);
        C19981l.m26524f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }
}
