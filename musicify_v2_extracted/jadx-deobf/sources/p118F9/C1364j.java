package p118F9;

import android.util.Base64;
import android.util.JsonReader;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;
import p003A3.C0051f;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p101Ed.InterfaceC1065g;
import p195J3.InterfaceC2489b;
import p978yg.AbstractC25403F;
import p978yg.C25419o;
import p999zg.C25914a;

/* JADX INFO: renamed from: F9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1364j implements InterfaceC0875g, C0549w.a, InterfaceC0873e, InterfaceC1065g, C25914a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4137a;

    public /* synthetic */ C1364j(int i10) {
        this.f4137a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m2296b(int i10, int i11, boolean z10) {
        return (Boolean.hashCode(z10) + i10) * i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m2297c(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) throws IOException {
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
                    str2 = new String(Base64.decode(jsonReader.nextString(), 2), AbstractC25403F.f87182a);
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
            return new C25419o(str, jNextLong, jNextLong2, str2);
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
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        LibraryItemPlaybackQueueItemProvider.lambda$getErrorHandler$8((Throwable) obj);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f4137a) {
            case 0:
                return new C10530b((AbstractC10525l) obj);
            default:
                return ((MessagingClientEventExtension) obj).toByteArray();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1364j(InterfaceC2489b.a aVar, String str) {
        this.f4137a = 2;
    }
}
