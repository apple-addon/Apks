package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class PlaylistDialogJNIConnectorKotlin extends org.bytedeco.javacpp.FunctionPointer {
    private static final long RESPONSE_TIMEOUT_SECONDS = 30;
    private static final java.lang.String TAG = "PlaylistDialogJNIConnectorKotlin";
    private final android.os.Handler mainHandler;
    private final java.util.concurrent.atomic.AtomicReference<com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a> onDialog;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void onEvent(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1);
    }

    public PlaylistDialogJNIConnectorKotlin() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.onDialog = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.mainHandler = r0
            r2.allocate()
            return
    }

    public static /* synthetic */ void L(int[] r0, java.util.concurrent.Semaphore r1, boolean r2) {
            lambda$call$0(r0, r1, r2)
            return
    }

    private native void allocate();

    private static /* synthetic */ void lambda$call$0(int[] r1, java.util.concurrent.Semaphore r2, boolean r3) {
            r3 = r3 ^ 1
            r0 = 0
            r1[r0] = r3
            r2.release()
            return
    }

    private static /* synthetic */ void lambda$call$1(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a r0, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1, java.util.concurrent.Semaphore r2) {
            r0.onEvent(r1)     // Catch: java.lang.Exception -> L4
            return
        L4:
            r2.release()
            return
    }

    public static /* synthetic */ void u(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a r0, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1, java.util.concurrent.Semaphore r2) {
            lambda$call$1(r0, r1, r2)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public int call(@org.bytedeco.javacpp.annotation.ByVal int r7, @org.bytedeco.javacpp.annotation.ByVal int r8) {
            r6 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin$a> r0 = r6.onDialog
            java.lang.Object r0 = r0.get()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin$a r0 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a) r0
            r1 = 0
            if (r0 != 0) goto Lc
            goto L33
        Lc:
            java.util.concurrent.Semaphore r2 = new java.util.concurrent.Semaphore
            r2.<init>(r1)
            int[] r3 = new int[]{r1}
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r4 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
            com.apple.android.music.library2.j r5 = new com.apple.android.music.library2.j
            r5.<init>(r3, r2)
            r4.<init>(r7, r8, r5)
            android.os.Handler r6 = r6.mainHandler
            z6.b r7 = new z6.b
            r7.<init>(r0, r4, r2)
            r6.post(r7)
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L37
            r7 = 30
            boolean r6 = r2.tryAcquire(r7, r6)     // Catch: java.lang.InterruptedException -> L37
            if (r6 != 0) goto L34
        L33:
            return r1
        L34:
            r6 = r3[r1]
            return r6
        L37:
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            r6.interrupt()
            return r1
    }

    public void release(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin$a> r1 = r1.onDialog
        L2:
            r0 = 0
            boolean r0 = r1.compareAndSet(r2, r0)
            if (r0 == 0) goto La
            return
        La:
            java.lang.Object r0 = r1.get()
            if (r0 == r2) goto L2
            return
    }

    public boolean tryAcquire(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin$a> r1 = r1.onDialog
        L2:
            r0 = 0
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto Lb
            r1 = 1
            return r1
        Lb:
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L2
            r1 = 0
            return r1
    }
}
