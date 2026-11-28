package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Gj.C1150b;
import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"loadResourcesAsString", "", "context", "Landroid/content/Context;", "id", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerScriptsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadResourcesAsString(Context context, int i10) throws IOException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
        kotlin.jvm.internal.l.f(inputStreamOpenRawResource, "openRawResource(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, C1150b.f5517b), com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        try {
            String strN = com.apple.android.music.library3.librarypin.p.n(bufferedReader);
            bufferedReader.close();
            return strN;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
