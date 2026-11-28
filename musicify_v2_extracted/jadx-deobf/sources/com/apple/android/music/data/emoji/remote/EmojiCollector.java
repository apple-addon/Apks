package com.apple.android.music.data.emoji.remote;

import android.content.Context;
import com.apple.android.music.data.emoji.remote.model.EmojiWebResult;
import com.apple.android.music.data.emoji.util.EmojiFileParser;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p306Oc.C4446c;
import p355Qj.InterfaceC4864g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/io/InputStream;", "openHttpStream", "()Ljava/io/InputStream;", "", "fromLocalAsset", "LQj/g;", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "fetchData", "(Z)LQj/g;", "Landroid/content/Context;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiCollector {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;

    public EmojiCollector(Context context) {
        C19981l.m26525g(context, "context");
        this.context = context;
        this.TAG = "EmojiCollector";
    }

    private final InputStream openHttpStream() {
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://unicode.org/Public/emoji/latest/emoji-test.txt").openConnection();
            C19981l.m26523e(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(5000);
            httpsURLConnection.setReadTimeout(5000);
            httpsURLConnection.setRequestMethod("GET");
            C4446c.m6770h();
            httpsURLConnection.addRequestProperty(AppleHeaderName.UserAgent, C20306a.m26775j());
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                return httpsURLConnection.getInputStream();
            }
            httpsURLConnection.getResponseCode();
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
            return null;
        }
    }

    public final InterfaceC4864g<EmojiWebResult> fetchData(boolean fromLocalAsset) throws IOException {
        InputStream inputStreamOpen = fromLocalAsset ? this.context.getAssets().open("localemoji/emoji.txt") : openHttpStream();
        if (inputStreamOpen == null) {
            throw new IOException("EmojiCollection::fetchData inputStream is null");
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, Charset.defaultCharset());
        return EmojiFileParser.INSTANCE.parseFile(new BufferedReader(inputStreamReader), inputStreamReader);
    }
}
