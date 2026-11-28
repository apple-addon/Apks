package p118F9;

import android.util.JsonReader;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.google.android.exoplayer2.C16311C;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import p003A3.C0051f;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p196J4.C2806x;
import p413Tf.InterfaceC6463e;
import p924w4.C24297c;
import p978yg.C25427w;
import p978yg.C25428x;
import p999zg.C25914a;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1362h implements InterfaceC0875g, InterfaceC21642d, C0549w.a, InterfaceC0540o, InterfaceC6463e, C25914a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4136a;

    public /* synthetic */ C1362h(int i10) {
        this.f4136a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m2292b(int i10, int i11, long j10) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) throws IOException {
        C25427w.a aVar = new C25427w.a();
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
                    aVar.f87520b = strNextString;
                    break;
                    break;
                case "templateVersion":
                    aVar.f87522d = jsonReader.nextLong();
                    aVar.f87523e = (byte) (aVar.f87523e | 1);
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
                        aVar.f87519a = new C25428x(strNextString2, strNextString3);
                        break;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        if (strNextString2 == null) {
                            sb2.append(" rolloutId");
                        }
                        if (strNextString3 == null) {
                            sb2.append(" variantId");
                        }
                        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
                    }
                    break;
                case "parameterValue":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null parameterValue");
                    }
                    aVar.f87521c = strNextString4;
                    break;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.m31568a();
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2806x.a) obj).getClass();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f4136a) {
            case 0:
                return new C10530b((AbstractC10525l) obj);
            default:
                long j10 = ((C24297c) obj).f82038b;
                if (j10 == C16311C.TIME_UNSET) {
                    j10 = 0;
                }
                return Long.valueOf(j10);
        }
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return TransportRegistrar.lambda$getComponents$1(c21660v);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1362h(InterfaceC2489b.a aVar, String str, long j10, long j11) {
        this.f4136a = 3;
    }
}
