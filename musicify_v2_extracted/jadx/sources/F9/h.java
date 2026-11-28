package F9;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.C1483x;
import android.util.JsonReader;
import com.google.android.exoplayer2.C;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import p326pg.v;
import p501yg.w;
import p501yg.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Dh.g, p326pg.d, C1004w.a, InterfaceC0997o, Tf.e, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4121a;

    public /* synthetic */ h(int i10) {
        this.f4121a = i10;
    }

    public static int b(int i10, int i11, long j10) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) throws IOException {
        w.a aVar = new w.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null parameterKey");
                    }
                    aVar.f85619b = strNextString;
                    break;
                    break;
                case "templateVersion":
                    aVar.f85621d = jsonReader.nextLong();
                    aVar.f85622e = (byte) (aVar.f85622e | 1);
                    break;
                case "rolloutVariant":
                    jsonReader.beginObject();
                    String strNextString2 = null;
                    String strNextString3 = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("variantId")) {
                            strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null variantId");
                            }
                        } else if (strNextName2.equals("rolloutId")) {
                            strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                throw new NullPointerException("Null rolloutId");
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (strNextString2 != null && strNextString3 != null) {
                        aVar.f85618a = new x(strNextString2, strNextString3);
                        break;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        if (strNextString2 == null) {
                            sb2.append(" rolloutId");
                        }
                        if (strNextString3 == null) {
                            sb2.append(" variantId");
                        }
                        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
                    }
                    break;
                case "parameterValue":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null parameterValue");
                    }
                    aVar.f85620c = strNextString4;
                    break;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((C1483x.a) obj).getClass();
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f4121a) {
            case 0:
                return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
            default:
                long j10 = ((p450w4.c) obj).f80211b;
                if (j10 == C.TIME_UNSET) {
                    j10 = 0;
                }
                return Long.valueOf(j10);
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return TransportRegistrar.lambda$getComponents$1(vVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ h(InterfaceC1328b.a aVar, String str, long j10, long j11) {
        this.f4121a = 3;
    }
}
