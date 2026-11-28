package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.library2.C3652j;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class PlaylistDialogJNIConnectorKotlin extends FunctionPointer {
    private static final long RESPONSE_TIMEOUT_SECONDS = 30;
    private static final String TAG = "PlaylistDialogJNIConnectorKotlin";
    private final AtomicReference<a> onDialog = new AtomicReference<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void onEvent(OnDuplicatesDialogEvent onDuplicatesDialogEvent);
    }

    public PlaylistDialogJNIConnectorKotlin() {
        allocate();
    }

    private native void allocate();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$0(int[] iArr, Semaphore semaphore, boolean z10) {
        iArr[0] = !z10 ? 1 : 0;
        semaphore.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$1(a aVar, OnDuplicatesDialogEvent onDuplicatesDialogEvent, Semaphore semaphore) {
        try {
            aVar.onEvent(onDuplicatesDialogEvent);
        } catch (Exception unused) {
            semaphore.release();
        }
    }

    @ByVal
    public int call(@ByVal int i10, @ByVal int i11) {
        final a aVar = this.onDialog.get();
        if (aVar != null) {
            final Semaphore semaphore = new Semaphore(0);
            int[] iArr = {0};
            final OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(i10, i11, new C3652j(iArr, semaphore));
            this.mainHandler.post(new Runnable() { // from class: z6.b
                @Override // java.lang.Runnable
                public final void run() {
                    PlaylistDialogJNIConnectorKotlin.lambda$call$1(aVar, onDuplicatesDialogEvent, semaphore);
                }
            });
            try {
                if (semaphore.tryAcquire(RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                    return iArr[0];
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return 0;
            }
        }
        return 0;
    }

    public void release(a aVar) {
        AtomicReference<a> atomicReference = this.onDialog;
        while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
        }
    }

    public boolean tryAcquire(a aVar) {
        AtomicReference<a> atomicReference = this.onDialog;
        while (!atomicReference.compareAndSet(null, aVar)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }
}
