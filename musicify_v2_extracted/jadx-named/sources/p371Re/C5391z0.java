package p371Re;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C17256t5;
import java.util.Arrays;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Re.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5391z0 {

    /* JADX INFO: renamed from: a */
    public final String f18476a;

    /* JADX INFO: renamed from: b */
    public final Bundle f18477b;

    /* JADX INFO: renamed from: c */
    public Bundle f18478c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5381x0 f18479d;

    public C5391z0(C5381x0 c5381x0, String str) {
        this.f18479d = c5381x0;
        C20856m.m27424e(str);
        this.f18476a = str;
        this.f18477b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX INFO: renamed from: a */
    public final Bundle m8018a() {
        byte b10;
        if (this.f18478c == null) {
            C5381x0 c5381x0 = this.f18479d;
            String string = c5381x0.m7989q().getString(this.f18476a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                b10 = 4;
                                            } else {
                                                b10 = -1;
                                            }
                                        } else if (string3.equals("ia")) {
                                            b10 = 3;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (string3.equals("s")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b10 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b10 != 2) {
                                C5198R0 c5198r0 = c5381x0.f18376a;
                                if (b10 == 3) {
                                    C17256t5.m21730a();
                                    if (c5198r0.f17823g.m7745r(null, C5153I.f17560V0)) {
                                        JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                        int length = jSONArray2.length();
                                        int[] iArr = new int[length];
                                        for (int i11 = 0; i11 < length; i11++) {
                                            iArr[i11] = jSONArray2.optInt(i11);
                                        }
                                        bundle.putIntArray(string2, iArr);
                                    }
                                } else if (b10 != 4) {
                                    c5381x0.mo7589j().f18224f.m7867a(string3, "Unrecognized persisted bundle type. Type");
                                } else {
                                    C17256t5.m21730a();
                                    if (c5198r0.f17823g.m7745r(null, C5153I.f17560V0)) {
                                        JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                        int length2 = jSONArray3.length();
                                        long[] jArr = new long[length2];
                                        for (int i12 = 0; i12 < length2; i12++) {
                                            jArr[i12] = jSONArray3.optLong(i12);
                                        }
                                        bundle.putLongArray(string2, jArr);
                                    }
                                }
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            c5381x0.mo7589j().f18224f.m7868b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f18478c = bundle;
                } catch (JSONException unused2) {
                    c5381x0.mo7589j().f18224f.m7868b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f18478c == null) {
                this.f18478c = this.f18477b;
            }
        }
        Bundle bundle2 = this.f18478c;
        C20856m.m27427h(bundle2);
        return new Bundle(bundle2);
    }

    /* JADX INFO: renamed from: b */
    public final void m8019b(Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C5381x0 c5381x0 = this.f18479d;
        SharedPreferences.Editor editorEdit = c5381x0.m7989q().edit();
        int size = bundle2.size();
        String str = this.f18476a;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        C17256t5.m21730a();
                        if (c5381x0.f18376a.f17823g.m7745r(null, C5153I.f17560V0)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", String.valueOf(obj));
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", String.valueOf(obj));
                                jSONObject.put("t", "l");
                            } else if (obj instanceof int[]) {
                                jSONObject.put("v", Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put("v", Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put("v", String.valueOf(obj));
                                jSONObject.put("t", "d");
                            } else {
                                c5381x0.mo7589j().f18224f.m7867a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", String.valueOf(obj));
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                c5381x0.mo7589j().f18224f.m7867a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e10) {
                        c5381x0.mo7589j().f18224f.m7867a(e10, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f18478c = bundle2;
    }
}
