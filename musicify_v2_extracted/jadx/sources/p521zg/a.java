package p521zg;

import A3.f;
import Ck.q0;
import F9.g;
import F9.h;
import F9.i;
import F9.j;
import F9.k;
import Kg.d;
import android.util.Base64;
import android.util.JsonReader;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p501yg.A;
import p501yg.C6921a;
import p501yg.C6922b;
import p501yg.C6923c;
import p501yg.C6925e;
import p501yg.C6926f;
import p501yg.F;
import p501yg.l;
import p501yg.m;
import p501yg.n;
import p501yg.p;
import p501yg.q;
import p501yg.s;
import p501yg.t;
import p501yg.u;
import p501yg.v;
import p501yg.y;
import p501yg.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f87518a;

    /* JADX INFO: renamed from: zg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0924a<T> {
        T a(JsonReader jsonReader) throws IOException;
    }

    static {
        d dVar = new d();
        C6921a.f85288a.configure(dVar);
        dVar.f11017d = true;
        f87518a = new q0(dVar);
    }

    public static s a(JsonReader jsonReader) throws IOException {
        s.a aVar = new s.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    aVar.f85588d = jsonReader.nextLong();
                    aVar.f85590f = (byte) (aVar.f85590f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    aVar.f85586b = strNextString;
                    break;
                    break;
                case "pc":
                    aVar.f85585a = jsonReader.nextLong();
                    aVar.f85590f = (byte) (aVar.f85590f | 1);
                    break;
                case "file":
                    aVar.f85587c = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.f85589e = jsonReader.nextInt();
                    aVar.f85590f = (byte) (aVar.f85590f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static C6925e b(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null key");
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    throw new NullPointerException("Null value");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new C6925e(strNextString, strNextString2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" key");
        }
        if (strNextString2 == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(f.d("Missing required properties:", sb2));
    }

    public static C6923c c(JsonReader jsonReader) throws IOException {
        C6923c.a aVar = new C6923c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    aVar.f85473i = d(jsonReader, new F9.f());
                    break;
                case "pid":
                    aVar.f85465a = jsonReader.nextInt();
                    aVar.f85474j = (byte) (aVar.f85474j | 1);
                    break;
                case "pss":
                    aVar.f85469e = jsonReader.nextLong();
                    aVar.f85474j = (byte) (aVar.f85474j | 8);
                    break;
                case "rss":
                    aVar.f85470f = jsonReader.nextLong();
                    aVar.f85474j = (byte) (aVar.f85474j | 16);
                    break;
                case "timestamp":
                    aVar.f85471g = jsonReader.nextLong();
                    aVar.f85474j = (byte) (aVar.f85474j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar.f85466b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    aVar.f85467c = jsonReader.nextInt();
                    aVar.f85474j = (byte) (aVar.f85474j | 2);
                    break;
                case "traceFile":
                    aVar.f85472h = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.f85468d = jsonReader.nextInt();
                    aVar.f85474j = (byte) (aVar.f85474j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static <T> List<T> d(JsonReader jsonReader, InterfaceC0924a<T> interfaceC0924a) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(interfaceC0924a.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:146:0x022d  */
    /* JADX WARN: Code duplicated, block: B:241:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    public static l e(JsonReader jsonReader) throws IOException {
        l.a aVar = new l.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            String str = null;
            List list = null;
            switch (strNextName) {
                case "device":
                    u.a aVar2 = new u.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                aVar2.f85606a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                aVar2.f85607b = jsonReader.nextInt();
                                aVar2.f85612g = (byte) (aVar2.f85612g | 1);
                                break;
                            case "orientation":
                                aVar2.f85609d = jsonReader.nextInt();
                                aVar2.f85612g = (byte) (aVar2.f85612g | 4);
                                break;
                            case "diskUsed":
                                aVar2.f85611f = jsonReader.nextLong();
                                aVar2.f85612g = (byte) (aVar2.f85612g | 16);
                                break;
                            case "ramUsed":
                                aVar2.f85610e = jsonReader.nextLong();
                                aVar2.f85612g = (byte) (aVar2.f85612g | 8);
                                break;
                            case "proximityOn":
                                aVar2.f85608c = jsonReader.nextBoolean();
                                aVar2.f85612g = (byte) (aVar2.f85612g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f85541d = aVar2.a();
                    continue;
                    break;
                case "rollouts":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            List listD = d(jsonReader, new h(6));
                            if (listD == null) {
                                throw new NullPointerException("Null rolloutAssignments");
                            }
                            list = listD;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        throw new IllegalStateException("Missing required properties: rolloutAssignments");
                    }
                    aVar.f85543f = new y(list);
                    continue;
                    break;
                    break;
                case "app":
                    jsonReader.beginObject();
                    n nVar = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    t tVarG = null;
                    List listUnmodifiableList3 = null;
                    byte b10 = 0;
                    int iNextInt = 0;
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                break;
                            case "background":
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                List listD2 = null;
                                p pVarF = null;
                                C6923c c6923cC = null;
                                q qVar = null;
                                List listD3 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            c6923cC = c(jsonReader);
                                            break;
                                        case "threads":
                                            listD2 = d(jsonReader, new i());
                                            break;
                                        case "signal":
                                            jsonReader.beginObject();
                                            long jNextLong = 0;
                                            String strNextString = null;
                                            String strNextString2 = null;
                                            byte b11 = 0;
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                switch (strNextName6) {
                                                    case "address":
                                                        b11 = (byte) (b11 | 1);
                                                        jNextLong = jsonReader.nextLong();
                                                        break;
                                                    case "code":
                                                        strNextString2 = jsonReader.nextString();
                                                        if (strNextString2 == null) {
                                                            throw new NullPointerException("Null code");
                                                        }
                                                        break;
                                                        break;
                                                    case "name":
                                                        strNextString = jsonReader.nextString();
                                                        if (strNextString == null) {
                                                            throw new NullPointerException("Null name");
                                                        }
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            if (b11 == 1 && strNextString != null && strNextString2 != null) {
                                                qVar = new q(strNextString, strNextString2, jNextLong);
                                                break;
                                            } else {
                                                StringBuilder sb2 = new StringBuilder();
                                                if (strNextString == null) {
                                                    sb2.append(" name");
                                                }
                                                if (strNextString2 == null) {
                                                    sb2.append(" code");
                                                }
                                                if ((b11 & 1) == 0) {
                                                    sb2.append(" address");
                                                }
                                                throw new IllegalStateException(f.d("Missing required properties:", sb2));
                                            }
                                            break;
                                        case "binaries":
                                            listD3 = d(jsonReader, new j(6));
                                            if (listD3 == null) {
                                                throw new NullPointerException("Null binaries");
                                            }
                                            break;
                                        case "exception":
                                            pVarF = f(jsonReader);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (qVar != null && listD3 != null) {
                                    nVar = new n(listD2, pVarF, c6923cC, qVar, listD3);
                                    break;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    if (qVar == null) {
                                        sb3.append(" signal");
                                    }
                                    if (listD3 == null) {
                                        sb3.append(" binaries");
                                    }
                                    throw new IllegalStateException(f.d("Missing required properties:", sb3));
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                b10 = (byte) 1;
                                break;
                            case "currentProcessDetails":
                                tVarG = g(jsonReader);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    if (b10 == 1 && nVar != null) {
                        aVar.f85540c = new m(nVar, listUnmodifiableList, listUnmodifiableList2, boolValueOf, tVarG, listUnmodifiableList3, iNextInt);
                        continue;
                        break;
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        if (nVar == null) {
                            sb4.append(" execution");
                        }
                        if (b10 == 0) {
                            sb4.append(" uiOrientation");
                        }
                        throw new IllegalStateException(f.d("Missing required properties:", sb4));
                    }
                    break;
                case "log":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            String strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null content");
                            }
                            str = strNextString3;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str == null) {
                        throw new IllegalStateException("Missing required properties: content");
                    }
                    aVar.f85542e = new v(str);
                    break;
                    break;
                case "type":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null type");
                    }
                    aVar.f85539b = strNextString4;
                    break;
                    break;
                case "timestamp":
                    aVar.f85538a = jsonReader.nextLong();
                    aVar.f85544g = (byte) (aVar.f85544g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static p f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = 0;
        String str = null;
        String strNextString = null;
        List list = null;
        p pVarF = null;
        byte b10 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    List listD = d(jsonReader, new k(10));
                    if (listD == null) {
                        throw new NullPointerException("Null frames");
                    }
                    list = listD;
                    break;
                    break;
                case "reason":
                    strNextString = jsonReader.nextString();
                    break;
                case "type":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null type");
                    }
                    str = strNextString2;
                    break;
                    break;
                case "causedBy":
                    pVarF = f(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b10 = (byte) (b10 | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (b10 == 1 && str != null && list != null) {
            return new p(str, strNextString, list, pVarF, iNextInt);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            sb2.append(" type");
        }
        if (list == null) {
            sb2.append(" frames");
        }
        if ((b10 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(f.d("Missing required properties:", sb2));
    }

    public static t g(JsonReader jsonReader) throws IOException {
        t.a aVar = new t.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    aVar.f85596b = jsonReader.nextInt();
                    aVar.f85599e = (byte) (aVar.f85599e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar.f85595a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    aVar.f85598d = jsonReader.nextBoolean();
                    aVar.f85599e = (byte) (aVar.f85599e | 4);
                    break;
                case "importance":
                    aVar.f85597c = jsonReader.nextInt();
                    aVar.f85599e = (byte) (aVar.f85599e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public static C6922b h(JsonReader jsonReader) throws IOException {
        ?? r11;
        boolean z10 = false;
        Charset charset = F.f85287a;
        C6922b.a aVar = new C6922b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case -2118372775:
                    r11 = !strNextName.equals("ndkPayload") ? -1 : z10;
                    break;
                case -1962630338:
                    r11 = !strNextName.equals("sdkVersion") ? -1 : 1;
                    break;
                case -1907185581:
                    r11 = !strNextName.equals("appQualitySessionId") ? -1 : 2;
                    break;
                case -1375141843:
                    r11 = !strNextName.equals("appExitInfo") ? -1 : 3;
                    break;
                case -911706486:
                    r11 = !strNextName.equals("buildVersion") ? -1 : 4;
                    break;
                case -401988390:
                    r11 = !strNextName.equals("firebaseAuthenticationToken") ? -1 : 5;
                    break;
                case 344431858:
                    r11 = !strNextName.equals("gmpAppId") ? -1 : 6;
                    break;
                case 719853845:
                    r11 = !strNextName.equals("installationUuid") ? -1 : 7;
                    break;
                case 1047652060:
                    r11 = !strNextName.equals("firebaseInstallationId") ? -1 : 8;
                    break;
                case 1874684019:
                    r11 = !strNextName.equals("platform") ? -1 : 9;
                    break;
                case 1975623094:
                    r11 = !strNextName.equals("displayVersion") ? -1 : 10;
                    break;
                case 1984987798:
                    r11 = !strNextName.equals("session") ? -1 : 11;
                    break;
                default:
                    r11 = -1;
                    break;
            }
            switch (r11) {
                case 0:
                    jsonReader.beginObject();
                    List listD = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            listD = d(jsonReader, new g(9));
                            if (listD == null) {
                                throw new NullPointerException("Null files");
                            }
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listD == null) {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                    aVar.f85454k = new C6926f(listD, strNextString);
                    continue;
                    z10 = false;
                    break;
                    break;
                case 1:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    aVar.f85444a = strNextString2;
                    break;
                    break;
                case 2:
                    aVar.f85450g = jsonReader.nextString();
                    break;
                case 3:
                    aVar.l = c(jsonReader);
                    break;
                case 4:
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    aVar.f85451h = strNextString3;
                    break;
                    break;
                case 5:
                    aVar.f85449f = jsonReader.nextString();
                    break;
                case 6:
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    aVar.f85445b = strNextString4;
                    break;
                    break;
                case 7:
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    aVar.f85447d = strNextString5;
                    break;
                    break;
                case 8:
                    aVar.f85448e = jsonReader.nextString();
                    break;
                case 9:
                    aVar.f85446c = jsonReader.nextInt();
                    aVar.f85455m = (byte) (aVar.f85455m | 1);
                    break;
                case 10:
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    aVar.f85452i = strNextString6;
                    break;
                    break;
                case 11:
                    yg.h.a aVar2 = new yg.h.a();
                    aVar2.f85500f = z10;
                    aVar2.f85506m = (byte) (aVar2.f85506m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                aVar2.f85498d = jsonReader.nextLong();
                                aVar2.f85506m = (byte) (aVar2.f85506m | 1);
                                break;
                            case "appQualitySessionId":
                                aVar2.f85497c = jsonReader.nextString();
                                break;
                            case "identifier":
                                aVar2.f85496b = new String(Base64.decode(jsonReader.nextString(), 2), F.f85287a);
                                break;
                            case "endedAt":
                                aVar2.f85499e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                yg.k.a aVar3 = new yg.k.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            aVar3.f85527f = jsonReader.nextBoolean();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            aVar3.f85529h = strNextString7;
                                            break;
                                            break;
                                        case "ram":
                                            aVar3.f85525d = jsonReader.nextLong();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 4);
                                            break;
                                        case "arch":
                                            aVar3.f85522a = jsonReader.nextInt();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 1);
                                            break;
                                        case "diskSpace":
                                            aVar3.f85526e = jsonReader.nextLong();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 8);
                                            break;
                                        case "cores":
                                            aVar3.f85524c = jsonReader.nextInt();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 2);
                                            break;
                                        case "model":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            aVar3.f85523b = strNextString8;
                                            break;
                                            break;
                                        case "state":
                                            aVar3.f85528g = jsonReader.nextInt();
                                            aVar3.f85531j = (byte) (aVar3.f85531j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            aVar3.f85530i = strNextString9;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f85504j = aVar3.a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                aVar2.f85505k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                z.a aVar4 = new z.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                throw new NullPointerException("Null buildVersion");
                                            }
                                            aVar4.f85632c = strNextString10;
                                            break;
                                            break;
                                        case "jailbroken":
                                            aVar4.f85633d = jsonReader.nextBoolean();
                                            aVar4.f85634e = (byte) (aVar4.f85634e | 2);
                                            break;
                                        case "version":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            aVar4.f85631b = strNextString11;
                                            break;
                                            break;
                                        case "platform":
                                            aVar4.f85630a = jsonReader.nextInt();
                                            aVar4.f85634e = (byte) (aVar4.f85634e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f85503i = aVar4.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6) {
                                        case "identifier":
                                            strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                throw new NullPointerException("Null identifier");
                                            }
                                            break;
                                            break;
                                        case "developmentPlatform":
                                            strNextString16 = jsonReader.nextString();
                                            break;
                                        case "developmentPlatformVersion":
                                            strNextString17 = jsonReader.nextString();
                                            break;
                                        case "version":
                                            strNextString13 = jsonReader.nextString();
                                            if (strNextString13 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            break;
                                            break;
                                        case "installationUuid":
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case "displayVersion":
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString12 != null && strNextString13 != null) {
                                    aVar2.f85501g = new p501yg.i(strNextString12, strNextString13, strNextString14, strNextString15, strNextString16, strNextString17);
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (strNextString12 == null) {
                                        sb2.append(" identifier");
                                    }
                                    if (strNextString13 == null) {
                                        sb2.append(" version");
                                    }
                                    throw new IllegalStateException(f.d("Missing required properties:", sb2));
                                }
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString18 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals(AMSStableIdentifier.COLUMN_IDENTIFIER)) {
                                        strNextString18 = jsonReader.nextString();
                                        if (strNextString18 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString18 == null) {
                                    throw new IllegalStateException("Missing required properties: identifier");
                                }
                                aVar2.f85502h = new A(strNextString18);
                                break;
                                break;
                            case "generator":
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                aVar2.f85495a = strNextString19;
                                break;
                                break;
                            case "crashed":
                                aVar2.f85500f = jsonReader.nextBoolean();
                                aVar2.f85506m = (byte) (aVar2.f85506m | 2);
                                break;
                            case "generatorType":
                                aVar2.l = jsonReader.nextInt();
                                aVar2.f85506m = (byte) (aVar2.f85506m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f85453j = aVar2.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            z10 = false;
        }
        jsonReader.endObject();
        return aVar.a();
    }

    public static C6922b i(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                C6922b c6922bH = h(jsonReader);
                jsonReader.close();
                return c6922bH;
            } catch (Throwable th2) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }
}
