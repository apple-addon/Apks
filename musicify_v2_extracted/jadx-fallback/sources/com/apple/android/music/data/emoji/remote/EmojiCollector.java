package com.apple.android.music.data.emoji.remote;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/io/InputStream;", "openHttpStream", "()Ljava/io/InputStream;", "", "fromLocalAsset", "LQj/g;", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "fetchData", "(Z)LQj/g;", "Landroid/content/Context;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiCollector {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final android.content.Context context;

    public EmojiCollector(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            java.lang.String r2 = "EmojiCollector"
            r1.TAG = r2
            return
    }

    private final java.io.InputStream openHttpStream() {
            r2 = this;
            java.net.URL r2 = new java.net.URL
            java.lang.String r0 = "https://unicode.org/Public/emoji/latest/emoji-test.txt"
            r2.<init>(r0)
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection"
            kotlin.jvm.internal.l.e(r2, r0)     // Catch: java.lang.Exception -> L47
            javax.net.ssl.HttpsURLConnection r2 = (javax.net.ssl.HttpsURLConnection) r2     // Catch: java.lang.Exception -> L47
            r0 = 1
            r2.setDoInput(r0)     // Catch: java.lang.Exception -> L47
            r0 = 0
            r2.setUseCaches(r0)     // Catch: java.lang.Exception -> L47
            r0 = 5000(0x1388, float:7.006E-42)
            r2.setConnectTimeout(r0)     // Catch: java.lang.Exception -> L47
            r2.setReadTimeout(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "GET"
            r2.setRequestMethod(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "User-Agent"
            Oc.c.h()     // Catch: java.lang.Exception -> L47
            java.lang.String r1 = p243lb.a.j()     // Catch: java.lang.Exception -> L47
            r2.addRequestProperty(r0, r1)     // Catch: java.lang.Exception -> L47
            r2.connect()     // Catch: java.lang.Exception -> L47
            int r0 = r2.getResponseCode()     // Catch: java.lang.Exception -> L47
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L43
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Exception -> L47
            return r2
        L43:
            r2.getResponseCode()     // Catch: java.lang.Exception -> L47
            goto L4e
        L47:
            r2 = move-exception
            r2.printStackTrace()
            r2.getMessage()
        L4e:
            r2 = 0
            return r2
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.data.emoji.remote.model.EmojiWebResult> fetchData(boolean r2) throws java.io.IOException {
            r1 = this;
            if (r2 == 0) goto Lf
            android.content.Context r1 = r1.context
            android.content.res.AssetManager r1 = r1.getAssets()
            java.lang.String r2 = "localemoji/emoji.txt"
            java.io.InputStream r1 = r1.open(r2)
            goto L13
        Lf:
            java.io.InputStream r1 = r1.openHttpStream()
        L13:
            if (r1 == 0) goto L2a
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            java.nio.charset.Charset r0 = java.nio.charset.Charset.defaultCharset()
            r2.<init>(r1, r0)
            java.io.BufferedReader r1 = new java.io.BufferedReader
            r1.<init>(r2)
            com.apple.android.music.data.emoji.util.EmojiFileParser r0 = com.apple.android.music.data.emoji.util.EmojiFileParser.INSTANCE
            Qj.g r1 = r0.parseFile(r1, r2)
            return r1
        L2a:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "EmojiCollection::fetchData inputStream is null"
            r1.<init>(r2)
            throw r1
    }
}
