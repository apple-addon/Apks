package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ImageDownload implements java.io.Closeable {
    private static final int MAX_IMAGE_SIZE_BYTES = 1048576;
    private volatile java.util.concurrent.Future<?> future;
    private Ve.k<android.graphics.Bitmap> task;
    private final java.net.URL url;

    private ImageDownload(java.net.URL r1) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            return
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.ImageDownload r0, Ve.l r1) {
            r0.lambda$start$0(r1)
            return
    }

    private byte[] blockingDownloadBytes() throws java.io.IOException {
            r5 = this;
            java.net.URL r0 = r5.url
            java.net.URLConnection r0 = r0.openConnection()
            int r1 = r0.getContentLength()
            r2 = 1048576(0x100000, float:1.469368E-39)
            if (r1 > r2) goto L49
            java.io.InputStream r0 = r0.getInputStream()
            r3 = 1048577(0x100001, double:5.18066E-318)
            java.io.InputStream r1 = com.google.firebase.messaging.ByteStreams.limit(r0, r3)     // Catch: java.lang.Throwable -> L3d
            byte[] r1 = com.google.firebase.messaging.ByteStreams.toByteArray(r1)     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L22
            r0.close()
        L22:
            java.lang.String r0 = "FirebaseMessaging"
            r3 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r3)
            if (r0 == 0) goto L31
            int r0 = r1.length
            java.net.URL r5 = r5.url
            java.util.Objects.toString(r5)
        L31:
            int r5 = r1.length
            if (r5 > r2) goto L35
            return r1
        L35:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "Image exceeds max size of 1048576"
            r5.<init>(r0)
            throw r5
        L3d:
            r5 = move-exception
            if (r0 == 0) goto L48
            r0.close()     // Catch: java.lang.Throwable -> L44
            goto L48
        L44:
            r0 = move-exception
            r5.addSuppressed(r0)
        L48:
            throw r5
        L49:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "Content-Length exceeds max size of 1048576"
            r5.<init>(r0)
            throw r5
    }

    public static com.google.firebase.messaging.ImageDownload create(java.lang.String r3) {
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            com.google.firebase.messaging.ImageDownload r0 = new com.google.firebase.messaging.ImageDownload     // Catch: java.net.MalformedURLException -> L13
            java.net.URL r2 = new java.net.URL     // Catch: java.net.MalformedURLException -> L13
            r2.<init>(r3)     // Catch: java.net.MalformedURLException -> L13
            r0.<init>(r2)     // Catch: java.net.MalformedURLException -> L13
            return r0
        L13:
            return r1
    }

    private /* synthetic */ void lambda$start$0(Ve.l r1) {
            r0 = this;
            android.graphics.Bitmap r0 = r0.blockingDownload()     // Catch: java.lang.Exception -> L8
            r1.b(r0)     // Catch: java.lang.Exception -> L8
            return
        L8:
            r0 = move-exception
            r1.a(r0)
            return
    }

    public android.graphics.Bitmap blockingDownload() throws java.io.IOException {
            r4 = this;
            r0 = 4
            java.lang.String r1 = "FirebaseMessaging"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto Le
            java.net.URL r0 = r4.url
            java.util.Objects.toString(r0)
        Le:
            byte[] r0 = r4.blockingDownloadBytes()
            int r2 = r0.length
            r3 = 0
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r0, r3, r2)
            if (r0 == 0) goto L27
            r2 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r2)
            if (r1 == 0) goto L26
            java.net.URL r4 = r4.url
            java.util.Objects.toString(r4)
        L26:
            return r0
        L27:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to decode image: "
            r1.<init>(r2)
            java.net.URL r4 = r4.url
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
            r1 = this;
            java.util.concurrent.Future<?> r1 = r1.future
            r0 = 1
            r1.cancel(r0)
            return
    }

    public Ve.k<android.graphics.Bitmap> getTask() {
            r0 = this;
            Ve.k<android.graphics.Bitmap> r0 = r0.task
            p283ne.C5538m.h(r0)
            return r0
    }

    public void start(java.util.concurrent.ExecutorService r4) {
            r3 = this;
            Ve.l r0 = new Ve.l
            r0.<init>()
            C3.d r1 = new C3.d
            r2 = 3
            r1.<init>(r3, r2, r0)
            java.util.concurrent.Future r4 = r4.submit(r1)
            r3.future = r4
            Ve.F r4 = r0.f24187a
            r3.task = r4
            return
    }
}
