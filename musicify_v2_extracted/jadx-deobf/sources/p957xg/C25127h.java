package p957xg;

import android.util.Log;
import com.google.android.exoplayer2.C16311C;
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
import p038Bg.C0402g;
import vg.C23789h;

/* JADX INFO: renamed from: xg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25127h {

    /* JADX INFO: renamed from: b */
    public static final Charset f85724b = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public final C0402g f85725a;

    public C25127h(C0402g c0402g) {
        this.f85725a = c0402g;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m31258a(String str) throws JSONException {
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

    /* JADX INFO: renamed from: b */
    public static ArrayList m31259b(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(AbstractC25131l.m31280a(jSONArray.getString(i10)));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static String m31260e(List<AbstractC25131l> list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                jSONArray.put(new JSONObject(AbstractC25131l.f85748a.m1293b(list.get(i10))));
            } catch (JSONException unused) {
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m31261f(File file) {
        if (file.exists() && file.delete()) {
            file.getAbsolutePath();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, String> m31262c(String str, boolean z10) throws Throwable {
        C0402g c0402g = this.f85725a;
        File fileM717c = z10 ? c0402g.m717c(str, "internal-keys") : c0402g.m717c(str, "keys");
        if (!fileM717c.exists() || fileM717c.length() == 0) {
            if (fileM717c.exists() && fileM717c.delete()) {
                fileM717c.getAbsolutePath();
            }
            return Collections.EMPTY_MAP;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileM717c);
                try {
                    HashMap mapM31258a = m31258a(C23789h.m30156j(fileInputStream2));
                    C23789h.m30148b(fileInputStream2);
                    return mapM31258a;
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    m31261f(fileM717c);
                    C23789h.m30148b(fileInputStream);
                    return Collections.EMPTY_MAP;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C23789h.m30148b(fileInputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m31263d(String str) {
        FileInputStream fileInputStream;
        File fileM717c = this.f85725a.m717c(str, "user-data");
        FileInputStream fileInputStream2 = null;
        if (!fileM717c.exists() || fileM717c.length() == 0) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            m31261f(fileM717c);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM717c);
            try {
                try {
                    JSONObject jSONObject = new JSONObject(C23789h.m30156j(fileInputStream));
                    String strOptString = !jSONObject.isNull("userId") ? jSONObject.optString("userId", null) : null;
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    C23789h.m30148b(fileInputStream);
                    return strOptString;
                } catch (Exception unused) {
                    m31261f(fileM717c);
                    C23789h.m30148b(fileInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                C23789h.m30148b(fileInputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            C23789h.m30148b(fileInputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m31264g(String str, Map<String, String> map, boolean z10) throws Throwable {
        C0402g c0402g = this.f85725a;
        File fileM717c = z10 ? c0402g.m717c(str, "internal-keys") : c0402g.m717c(str, "keys");
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String string = new JSONObject(map).toString();
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM717c), f85724b));
                try {
                    bufferedWriter2.write(string);
                    bufferedWriter2.flush();
                    C23789h.m30148b(bufferedWriter2);
                } catch (Exception unused) {
                    bufferedWriter = bufferedWriter2;
                    m31261f(fileM717c);
                    C23789h.m30148b(bufferedWriter);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    C23789h.m30148b(bufferedWriter);
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m31265h(String str, String str2) {
        File fileM717c = this.f85725a.m717c(str, "user-data");
        BufferedWriter bufferedWriter = null;
        try {
            C25126g c25126g = new C25126g();
            c25126g.put("userId", str2);
            String string = c25126g.toString();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM717c), f85724b));
            try {
                bufferedWriter2.write(string);
                bufferedWriter2.flush();
                C23789h.m30148b(bufferedWriter2);
            } catch (Exception unused) {
                bufferedWriter = bufferedWriter2;
                C23789h.m30148b(bufferedWriter);
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                C23789h.m30148b(bufferedWriter);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
