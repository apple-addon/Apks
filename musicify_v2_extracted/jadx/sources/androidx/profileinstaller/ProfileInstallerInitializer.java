package androidx.profileinstaller;

import R1.c;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements p376s5.b<a> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    @Override // p376s5.b
    public final List<Class<? extends p376s5.b<?>>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p376s5.b
    public final a b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: b5.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.f35086a.getClass();
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new c(applicationContext, 1), new Random().nextInt(Math.max(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 1)) + 5000);
            }
        });
        return new a();
    }
}
