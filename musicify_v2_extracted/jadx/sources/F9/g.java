package F9;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.C1483x;
import J4.n4;
import android.os.Bundle;
import android.util.Base64;
import android.util.JsonReader;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import p326pg.v;
import p501yg.C6927g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Dh.g, p326pg.d, C1004w.a, InterfaceC0997o, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4120a;

    public /* synthetic */ g(int i10) {
        this.f4120a = i10;
    }

    public static int b(float f10, int i10, int i11) {
        return (Float.hashCode(f10) + i10) * i11;
    }

    public static Bundle d(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        byte[] bArrDecode = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null filename");
                }
            } else if (strNextName.equals("contents")) {
                bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                if (bArrDecode == null) {
                    throw new NullPointerException("Null contents");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && bArrDecode != null) {
            return new C6927g(strNextString, bArrDecode);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" filename");
        }
        if (bArrDecode == null) {
            sb2.append(" contents");
        }
        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f4120a) {
            case 4:
                ((C1483x.a) obj).getClass();
                break;
            default:
                ((n4) obj).l();
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        switch (this.f4120a) {
            case 1:
                return TransportRegistrar.lambda$getComponents$0(vVar);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$5(vVar);
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ g(InterfaceC1328b.a aVar, androidx.media3.exoplayer.drm.v vVar) {
        this.f4120a = 3;
    }
}
