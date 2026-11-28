package com.apple.android.music.storeapi.model.responses.radio;

import Bd.c;
import Gj.C1150b;
import J3.C1344j;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "", TtmlNode.TAG_BODY, "", "contentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getContentType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StreamPeekResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "StreamPeekResult";
    private final String body;
    private final String contentType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "", "peekLength", "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "toStreamPeekResult", "(Ltb/f;I)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "", "TAG", "Ljava/lang/String;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final StreamPeekResult toStreamPeekResult(f<? extends Response> fVar, int i10) {
            l.g(fVar, "<this>");
            String unused = StreamPeekResult.TAG;
            B b10 = fVar.f76211b;
            String str = b10.getHeaders().get(AppleHeaderName.ContentType);
            if (str == null && (str = b10.getHeaders().get("Content-Type")) == null) {
                str = "";
            }
            InputStream inputStreamBodyAsInputStream = b10.bodyAsInputStream();
            try {
                byte[] bArr = new byte[i10];
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = inputStreamBodyAsInputStream.read(bArr, i11, i10 - i11);
                    if (i12 == -1) {
                        break;
                    }
                    i11 += i12;
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
                l.f(bArrCopyOf, "copyOf(...)");
                c.g(inputStreamBodyAsInputStream, null);
                return new StreamPeekResult(new String(bArrCopyOf, C1150b.f5517b), str);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    c.g(inputStreamBodyAsInputStream, th2);
                    throw th3;
                }
            }
        }

        private Companion() {
        }
    }

    public StreamPeekResult(String body, String contentType) {
        l.g(body, "body");
        l.g(contentType, "contentType");
        this.body = body;
        this.contentType = contentType;
    }

    public static /* synthetic */ StreamPeekResult copy$default(StreamPeekResult streamPeekResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = streamPeekResult.body;
        }
        if ((i10 & 2) != 0) {
            str2 = streamPeekResult.contentType;
        }
        return streamPeekResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    public final StreamPeekResult copy(String body, String contentType) {
        l.g(body, "body");
        l.g(contentType, "contentType");
        return new StreamPeekResult(body, contentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreamPeekResult)) {
            return false;
        }
        StreamPeekResult streamPeekResult = (StreamPeekResult) other;
        return l.c(this.body, streamPeekResult.body) && l.c(this.contentType, streamPeekResult.contentType);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public int hashCode() {
        return this.contentType.hashCode() + (this.body.hashCode() * 31);
    }

    public String toString() {
        return C1344j.e("StreamPeekResult(body=", this.body, ", contentType=", this.contentType, ")");
    }
}
