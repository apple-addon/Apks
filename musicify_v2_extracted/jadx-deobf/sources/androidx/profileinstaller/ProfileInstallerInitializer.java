package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import p358R1.RunnableC4924c;
import p867s5.InterfaceC23029b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC23029b<C9374a> {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9374a {
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: a */
    public final List<Class<? extends InterfaceC23029b<?>>> mo12115a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: b */
    public final C9374a mo12116b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: b5.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.f35632a.getClass();
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new RunnableC4924c(applicationContext, 1), new Random().nextInt(Math.max(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 1)) + 5000);
            }
        });
        return new C9374a();
    }
}
