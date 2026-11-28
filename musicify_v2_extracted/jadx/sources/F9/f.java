package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import p291o1.InterfaceC5563g;
import p326pg.v;
import p501yg.C6924d;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Dh.g, TextInputLayout.e, C1004w.a, p326pg.d, ExtractorsFactory, p521zg.a.InterfaceC0924a {
    public static Bundle b(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i10);
        return bundle;
    }

    public static void d(int i10, InterfaceC6988n interfaceC6988n, int i11, InterfaceC5563g.a.b bVar) {
        interfaceC6988n.t(Integer.valueOf(i10));
        interfaceC6988n.a(Integer.valueOf(i11), bVar);
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null libraryName");
                    }
                    break;
                    break;
                case "arch":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null arch");
                    }
                    break;
                    break;
                case "buildId":
                    strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildId");
                    }
                    break;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null && strNextString3 != null) {
            return new C6924d(strNextString, strNextString2, strNextString3);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" arch");
        }
        if (strNextString2 == null) {
            sb2.append(" libraryName");
        }
        if (strNextString3 == null) {
            sb2.append(" buildId");
        }
        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseSessionsRegistrar.getComponents$lambda$4(vVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return WavExtractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
