package p999zg;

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
import p003A3.C0051f;
import p064Ck.C0711q0;
import p118F9.C1360f;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1363i;
import p118F9.C1364j;
import p118F9.C1365k;
import p229Kg.C3317d;
import p978yg.AbstractC25403F;
import p978yg.C25398A;
import p978yg.C25405a;
import p978yg.C25406b;
import p978yg.C25407c;
import p978yg.C25409e;
import p978yg.C25410f;
import p978yg.C25412h;
import p978yg.C25413i;
import p978yg.C25415k;
import p978yg.C25416l;
import p978yg.C25417m;
import p978yg.C25418n;
import p978yg.C25420p;
import p978yg.C25421q;
import p978yg.C25423s;
import p978yg.C25424t;
import p978yg.C25425u;
import p978yg.C25426v;
import p978yg.C25429y;
import p978yg.C25430z;

/* JADX INFO: renamed from: zg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25914a {

    /* JADX INFO: renamed from: a */
    public static final C0711q0 f89469a;

    /* JADX INFO: renamed from: zg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        T mo2289a(JsonReader jsonReader) throws IOException;
    }

    static {
        C3317d c3317d = new C3317d();
        C25405a.f87183a.configure(c3317d);
        c3317d.f11142d = true;
        f89469a = new C0711q0(c3317d);
    }

    /* JADX INFO: renamed from: a */
    public static C25423s m32255a(JsonReader jsonReader) throws IOException {
        C25423s.a aVar = new C25423s.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    aVar.f87489d = jsonReader.nextLong();
                    aVar.f87491f = (byte) (aVar.f87491f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    aVar.f87487b = strNextString;
                    break;
                    break;
                case "pc":
                    aVar.f87486a = jsonReader.nextLong();
                    aVar.f87491f = (byte) (aVar.f87491f | 1);
                    break;
                case "file":
                    aVar.f87488c = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.f87490e = jsonReader.nextInt();
                    aVar.f87491f = (byte) (aVar.f87491f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.m31565a();
    }

    /* JADX INFO: renamed from: b */
    public static C25409e m32256b(JsonReader jsonReader) throws IOException {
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
            return new C25409e(strNextString, strNextString2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" key");
        }
        if (strNextString2 == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    /* JADX INFO: renamed from: c */
    public static C25407c m32257c(JsonReader jsonReader) throws IOException {
        C25407c.a aVar = new C25407c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    aVar.f87372i = m32258d(jsonReader, new C1360f());
                    break;
                case "pid":
                    aVar.f87364a = jsonReader.nextInt();
                    aVar.f87373j = (byte) (aVar.f87373j | 1);
                    break;
                case "pss":
                    aVar.f87368e = jsonReader.nextLong();
                    aVar.f87373j = (byte) (aVar.f87373j | 8);
                    break;
                case "rss":
                    aVar.f87369f = jsonReader.nextLong();
                    aVar.f87373j = (byte) (aVar.f87373j | 16);
                    break;
                case "timestamp":
                    aVar.f87370g = jsonReader.nextLong();
                    aVar.f87373j = (byte) (aVar.f87373j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar.f87365b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    aVar.f87366c = jsonReader.nextInt();
                    aVar.f87373j = (byte) (aVar.f87373j | 2);
                    break;
                case "traceFile":
                    aVar.f87371h = jsonReader.nextString();
                    break;
                case "importance":
                    aVar.f87367d = jsonReader.nextInt();
                    aVar.f87373j = (byte) (aVar.f87373j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.m31560a();
    }

    /* JADX INFO: renamed from: d */
    public static <T> List<T> m32258d(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.mo2289a(jsonReader));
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
    /* JADX INFO: renamed from: e */
    public static C25416l m32259e(JsonReader jsonReader) throws IOException {
        C25416l.a aVar = new C25416l.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            String str = null;
            List list = null;
            switch (strNextName) {
                case "device":
                    C25425u.a aVar2 = new C25425u.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                aVar2.f87507a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                aVar2.f87508b = jsonReader.nextInt();
                                aVar2.f87513g = (byte) (aVar2.f87513g | 1);
                                break;
                            case "orientation":
                                aVar2.f87510d = jsonReader.nextInt();
                                aVar2.f87513g = (byte) (aVar2.f87513g | 4);
                                break;
                            case "diskUsed":
                                aVar2.f87512f = jsonReader.nextLong();
                                aVar2.f87513g = (byte) (aVar2.f87513g | 16);
                                break;
                            case "ramUsed":
                                aVar2.f87511e = jsonReader.nextLong();
                                aVar2.f87513g = (byte) (aVar2.f87513g | 8);
                                break;
                            case "proximityOn":
                                aVar2.f87509c = jsonReader.nextBoolean();
                                aVar2.f87513g = (byte) (aVar2.f87513g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f87442d = aVar2.m31567a();
                    continue;
                    break;
                case "rollouts":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            List listM32258d = m32258d(jsonReader, new C1362h(6));
                            if (listM32258d == null) {
                                throw new NullPointerException("Null rolloutAssignments");
                            }
                            list = listM32258d;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        throw new IllegalStateException("Missing required properties: rolloutAssignments");
                    }
                    aVar.f87444f = new C25429y(list);
                    continue;
                    break;
                    break;
                case "app":
                    jsonReader.beginObject();
                    C25418n c25418n = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    C25424t c25424tM32261g = null;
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
                                    arrayList.add(m32261g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                break;
                            case "background":
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                List listM32258d2 = null;
                                C25420p c25420pM32260f = null;
                                C25407c c25407cM32257c = null;
                                C25421q c25421q = null;
                                List listM32258d3 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            c25407cM32257c = m32257c(jsonReader);
                                            break;
                                        case "threads":
                                            listM32258d2 = m32258d(jsonReader, new C1363i());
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
                                                c25421q = new C25421q(strNextString, strNextString2, jNextLong);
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
                                                throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
                                            }
                                            break;
                                        case "binaries":
                                            listM32258d3 = m32258d(jsonReader, new C1364j(6));
                                            if (listM32258d3 == null) {
                                                throw new NullPointerException("Null binaries");
                                            }
                                            break;
                                        case "exception":
                                            c25420pM32260f = m32260f(jsonReader);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (c25421q != null && listM32258d3 != null) {
                                    c25418n = new C25418n(listM32258d2, c25420pM32260f, c25407cM32257c, c25421q, listM32258d3);
                                    break;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    if (c25421q == null) {
                                        sb3.append(" signal");
                                    }
                                    if (listM32258d3 == null) {
                                        sb3.append(" binaries");
                                    }
                                    throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb3));
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(m32256b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(m32256b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                b10 = (byte) 1;
                                break;
                            case "currentProcessDetails":
                                c25424tM32261g = m32261g(jsonReader);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    if (b10 == 1 && c25418n != null) {
                        aVar.f87441c = new C25417m(c25418n, listUnmodifiableList, listUnmodifiableList2, boolValueOf, c25424tM32261g, listUnmodifiableList3, iNextInt);
                        continue;
                        break;
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        if (c25418n == null) {
                            sb4.append(" execution");
                        }
                        if (b10 == 0) {
                            sb4.append(" uiOrientation");
                        }
                        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb4));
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
                    aVar.f87443e = new C25426v(str);
                    break;
                    break;
                case "type":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null type");
                    }
                    aVar.f87440b = strNextString4;
                    break;
                    break;
                case "timestamp":
                    aVar.f87439a = jsonReader.nextLong();
                    aVar.f87445g = (byte) (aVar.f87445g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.m31564a();
    }

    /* JADX INFO: renamed from: f */
    public static C25420p m32260f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = 0;
        String str = null;
        String strNextString = null;
        List list = null;
        C25420p c25420pM32260f = null;
        byte b10 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    List listM32258d = m32258d(jsonReader, new C1365k(10));
                    if (listM32258d == null) {
                        throw new NullPointerException("Null frames");
                    }
                    list = listM32258d;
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
                    c25420pM32260f = m32260f(jsonReader);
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
            return new C25420p(str, strNextString, list, c25420pM32260f, iNextInt);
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
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    /* JADX INFO: renamed from: g */
    public static C25424t m32261g(JsonReader jsonReader) throws IOException {
        C25424t.a aVar = new C25424t.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    aVar.f87497b = jsonReader.nextInt();
                    aVar.f87500e = (byte) (aVar.f87500e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar.f87496a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    aVar.f87499d = jsonReader.nextBoolean();
                    aVar.f87500e = (byte) (aVar.f87500e | 4);
                    break;
                case "importance":
                    aVar.f87498c = jsonReader.nextInt();
                    aVar.f87500e = (byte) (aVar.f87500e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.m31566a();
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
    /* JADX INFO: renamed from: h */
    public static C25406b m32262h(JsonReader jsonReader) throws IOException {
        ?? r11;
        boolean z10 = false;
        Charset charset = AbstractC25403F.f87182a;
        C25406b.a aVar = new C25406b.a();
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
                    List listM32258d = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            listM32258d = m32258d(jsonReader, new C1361g(9));
                            if (listM32258d == null) {
                                throw new NullPointerException("Null files");
                            }
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listM32258d == null) {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                    aVar.f87352k = new C25410f(listM32258d, strNextString);
                    continue;
                    z10 = false;
                    break;
                    break;
                case 1:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    aVar.f87342a = strNextString2;
                    break;
                    break;
                case 2:
                    aVar.f87348g = jsonReader.nextString();
                    break;
                case 3:
                    aVar.f87353l = m32257c(jsonReader);
                    break;
                case 4:
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    aVar.f87349h = strNextString3;
                    break;
                    break;
                case 5:
                    aVar.f87347f = jsonReader.nextString();
                    break;
                case 6:
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    aVar.f87343b = strNextString4;
                    break;
                    break;
                case 7:
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    aVar.f87345d = strNextString5;
                    break;
                    break;
                case 8:
                    aVar.f87346e = jsonReader.nextString();
                    break;
                case 9:
                    aVar.f87344c = jsonReader.nextInt();
                    aVar.f87354m = (byte) (aVar.f87354m | 1);
                    break;
                case 10:
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    aVar.f87350i = strNextString6;
                    break;
                    break;
                case 11:
                    C25412h.a aVar2 = new C25412h.a();
                    aVar2.f87400f = z10;
                    aVar2.f87407m = (byte) (aVar2.f87407m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                aVar2.f87398d = jsonReader.nextLong();
                                aVar2.f87407m = (byte) (aVar2.f87407m | 1);
                                break;
                            case "appQualitySessionId":
                                aVar2.f87397c = jsonReader.nextString();
                                break;
                            case "identifier":
                                aVar2.f87396b = new String(Base64.decode(jsonReader.nextString(), 2), AbstractC25403F.f87182a);
                                break;
                            case "endedAt":
                                aVar2.f87399e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                C25415k.a aVar3 = new C25415k.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            aVar3.f87428f = jsonReader.nextBoolean();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            aVar3.f87430h = strNextString7;
                                            break;
                                            break;
                                        case "ram":
                                            aVar3.f87426d = jsonReader.nextLong();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 4);
                                            break;
                                        case "arch":
                                            aVar3.f87423a = jsonReader.nextInt();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 1);
                                            break;
                                        case "diskSpace":
                                            aVar3.f87427e = jsonReader.nextLong();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 8);
                                            break;
                                        case "cores":
                                            aVar3.f87425c = jsonReader.nextInt();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 2);
                                            break;
                                        case "model":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            aVar3.f87424b = strNextString8;
                                            break;
                                            break;
                                        case "state":
                                            aVar3.f87429g = jsonReader.nextInt();
                                            aVar3.f87432j = (byte) (aVar3.f87432j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            aVar3.f87431i = strNextString9;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f87404j = aVar3.m31562a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(m32259e(jsonReader));
                                }
                                jsonReader.endArray();
                                aVar2.f87405k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                C25430z.a aVar4 = new C25430z.a();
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
                                            aVar4.f87533c = strNextString10;
                                            break;
                                            break;
                                        case "jailbroken":
                                            aVar4.f87534d = jsonReader.nextBoolean();
                                            aVar4.f87535e = (byte) (aVar4.f87535e | 2);
                                            break;
                                        case "version":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            aVar4.f87532b = strNextString11;
                                            break;
                                            break;
                                        case "platform":
                                            aVar4.f87531a = jsonReader.nextInt();
                                            aVar4.f87535e = (byte) (aVar4.f87535e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f87403i = aVar4.m31569a();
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
                                    aVar2.f87401g = new C25413i(strNextString12, strNextString13, strNextString14, strNextString15, strNextString16, strNextString17);
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (strNextString12 == null) {
                                        sb2.append(" identifier");
                                    }
                                    if (strNextString13 == null) {
                                        sb2.append(" version");
                                    }
                                    throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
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
                                aVar2.f87402h = new C25398A(strNextString18);
                                break;
                                break;
                            case "generator":
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                aVar2.f87395a = strNextString19;
                                break;
                                break;
                            case "crashed":
                                aVar2.f87400f = jsonReader.nextBoolean();
                                aVar2.f87407m = (byte) (aVar2.f87407m | 2);
                                break;
                            case "generatorType":
                                aVar2.f87406l = jsonReader.nextInt();
                                aVar2.f87407m = (byte) (aVar2.f87407m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f87351j = aVar2.m31561a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            z10 = false;
        }
        jsonReader.endObject();
        return aVar.m31559a();
    }

    /* JADX INFO: renamed from: i */
    public static C25406b m32263i(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                C25406b c25406bM32262h = m32262h(jsonReader);
                jsonReader.close();
                return c25406bM32262h;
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
