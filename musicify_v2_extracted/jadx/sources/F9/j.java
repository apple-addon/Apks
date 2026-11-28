package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import android.util.Base64;
import android.util.JsonReader;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Dh.g, C1004w.a, Dh.e, Ed.g, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4122a;

    public /* synthetic */ j(int i10) {
        this.f4122a = i10;
    }

    public static int b(int i10, int i11, boolean z10) {
        return (Boolean.hashCode(z10) + i10) * i11;
    }

    public static String c(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        long jNextLong = 0;
        long jNextLong2 = 0;
        String str = null;
        String str2 = null;
        byte b10 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null name");
                    }
                    str = strNextString;
                    break;
                    break;
                case "size":
                    b10 = (byte) (b10 | 2);
                    jNextLong2 = jsonReader.nextLong();
                    break;
                case "uuid":
                    str2 = new String(Base64.decode(jsonReader.nextString(), 2), F.f85287a);
                    break;
                case "baseAddress":
                    b10 = (byte) (b10 | 1);
                    jNextLong = jsonReader.nextLong();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (b10 == 3 && str != null) {
            return new p501yg.o(str, jNextLong, jNextLong2, str2);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" size");
        }
        if (str == null) {
            sb2.append(" name");
        }
        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        LibraryItemPlaybackQueueItemProvider.lambda$getErrorHandler$8((Throwable) obj);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f4122a) {
            case 0:
                return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
            default:
                return ((MessagingClientEventExtension) obj).toByteArray();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ j(InterfaceC1328b.a aVar, String str) {
        this.f4122a = 2;
    }
}
