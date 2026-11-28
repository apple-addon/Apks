package com.apple.android.music.storeapi.modelprivate;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.Bag;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagFactory;", "", "<init>", "()V", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "BagFactory";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;", "", "<init>", "()V", "TAG", "", "fromResponse", "Lcom/apple/android/music/storeapi/model/Bag;", "response", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "requestHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "extractHeadersToWatchFromVaryHeaders", "responseHeaders", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final Headers extractHeadersToWatchFromVaryHeaders(Headers requestHeaders, Headers responseHeaders) {
            String string;
            Headers headers = new Headers();
            Iterator<T> it = responseHeaders.headersWithKey(AppleHeaderName.Vary).iterator();
            while (it.hasNext()) {
                Object second = ((Pair) it.next()).getSecond();
                String unused = BagFactory.TAG;
                Objects.toString(second);
                List<String> listM2870a0 = null;
                String str = second instanceof String ? (String) second : null;
                if (str != null && (string = C1708A.m2880k0(str).toString()) != null) {
                    listM2870a0 = C1708A.m2870a0(string, new String[]{","}, 6);
                }
                if (listM2870a0 != null) {
                    for (String str2 : listM2870a0) {
                        String unused2 = BagFactory.TAG;
                        List<Pair<String, Object>> listHeadersWithKey = requestHeaders.headersWithKey(C1708A.m2880k0(str2).toString());
                        String unused3 = BagFactory.TAG;
                        listHeadersWithKey.size();
                        headers.putAll(listHeadersWithKey);
                    }
                }
            }
            String unused4 = BagFactory.TAG;
            headers.count();
            headers.toString();
            return headers;
        }

        public final Bag fromResponse(Response response, Headers requestHeaders) {
            C19981l.m26525g(response, "response");
            C19981l.m26525g(requestHeaders, "requestHeaders");
            Bag bag = new Bag(response.bodyAsString());
            bag.setSource(Bag.Source.Network);
            requestHeaders.get(AppleHeaderName.XDsid);
            String str = requestHeaders.get(AppleHeaderName.XSetAppleStoreFront);
            String str2 = requestHeaders.get(AppleHeaderName.XAppleStoreFront);
            String str3 = response.getHeaders().get(AppleHeaderName.XAppleMaxAge);
            int i10 = str3 != null ? Integer.parseInt(C1732w.m2970B(C1732w.m2970B(str3, "[", ""), "]", "")) : 0;
            Headers headersExtractHeadersToWatchFromVaryHeaders = extractHeadersToWatchFromVaryHeaders(requestHeaders, response.getHeaders());
            System.currentTimeMillis();
            String unused = BagFactory.TAG;
            bag.setAccountIdentifier(0L);
            if (str == null) {
                str = str2 == null ? "" : str2;
            }
            bag.setStoreFrontIdentifier(str);
            bag.getVaryHeaders().putAll(headersExtractHeadersToWatchFromVaryHeaders);
            bag.setMaxAge(System.currentTimeMillis() + ((long) (i10 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)));
            return bag;
        }

        private Companion() {
        }
    }
}
