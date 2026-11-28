package p481xg;

import Bg.g;
import android.util.Log;
import com.google.android.exoplayer2.C;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f83867b = Charset.forName(C.UTF8_NAME);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f83868a;

    public h(g gVar) {
        this.f83868a = gVar;
    }

    public static HashMap a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = null;
            if (!jSONObject.isNull(next)) {
                strOptString = jSONObject.optString(next, null);
            }
            map.put(next, strOptString);
        }
        return map;
    }

    public static ArrayList b(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(l.a(jSONArray.getString(i10)));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static String e(List<l> list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                jSONArray.put(new JSONObject(l.f83891a.b(list.get(i10))));
            } catch (JSONException unused) {
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    public static void f(File file) {
        if (file.exists() && file.delete()) {
            file.getAbsolutePath();
        }
    }

    public final Map<String, String> c(String str, boolean z10) throws Throwable {
        g gVar = this.f83868a;
        File fileC = z10 ? gVar.c(str, "internal-keys") : gVar.c(str, "keys");
        if (!fileC.exists() || fileC.length() == 0) {
            if (fileC.exists() && fileC.delete()) {
                fileC.getAbsolutePath();
            }
            return Collections.EMPTY_MAP;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileC);
                try {
                    HashMap mapA = a(C6353h.j(fileInputStream2));
                    C6353h.b(fileInputStream2);
                    return mapA;
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    f(fileC);
                    C6353h.b(fileInputStream);
                    return Collections.EMPTY_MAP;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C6353h.b(fileInputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final String d(String str) {
        FileInputStream fileInputStream;
        File fileC = this.f83868a.c(str, "user-data");
        FileInputStream fileInputStream2 = null;
        if (!fileC.exists() || fileC.length() == 0) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            f(fileC);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileC);
            try {
                try {
                    JSONObject jSONObject = new JSONObject(C6353h.j(fileInputStream));
                    String strOptString = !jSONObject.isNull("userId") ? jSONObject.optString("userId", null) : null;
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    C6353h.b(fileInputStream);
                    return strOptString;
                } catch (Exception unused) {
                    f(fileC);
                    C6353h.b(fileInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                C6353h.b(fileInputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            C6353h.b(fileInputStream2);
            throw th;
        }
    }

    public final void g(String str, Map<String, String> map, boolean z10) throws Throwable {
        g gVar = this.f83868a;
        File fileC = z10 ? gVar.c(str, "internal-keys") : gVar.c(str, "keys");
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String string = new JSONObject(map).toString();
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), f83867b));
                try {
                    bufferedWriter2.write(string);
                    bufferedWriter2.flush();
                    C6353h.b(bufferedWriter2);
                } catch (Exception unused) {
                    bufferedWriter = bufferedWriter2;
                    f(fileC);
                    C6353h.b(bufferedWriter);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    C6353h.b(bufferedWriter);
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void h(String str, String str2) {
        File fileC = this.f83868a.c(str, "user-data");
        BufferedWriter bufferedWriter = null;
        try {
            g gVar = new g();
            gVar.put("userId", str2);
            String string = gVar.toString();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), f83867b));
            try {
                bufferedWriter2.write(string);
                bufferedWriter2.flush();
                C6353h.b(bufferedWriter2);
            } catch (Exception unused) {
                bufferedWriter = bufferedWriter2;
                C6353h.b(bufferedWriter);
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                C6353h.b(bufferedWriter);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
