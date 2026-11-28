package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import android.content.Context;
import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.exoplayer2.C16311C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1711b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, m26487d2 = {"loadResourcesAsString", "", "context", "Landroid/content/Context;", "id", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebContainerScriptsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadResourcesAsString(Context context, int i10) throws IOException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
        C19981l.m26524f(inputStreamOpenRawResource, "openRawResource(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, C1711b.f5563b), C16311C.ROLE_FLAG_EASY_TO_READ);
        try {
            String strM16751n = C13018p.m16751n(bufferedReader);
            bufferedReader.close();
            return strM16751n;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
