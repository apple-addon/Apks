package Re;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4697t5;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2011z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f18241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f18242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2001x0 f18243d;

    public C2011z0(C2001x0 c2001x0, String str) {
        this.f18243d = c2001x0;
        C5538m.e(str);
        this.f18240a = str;
        this.f18241b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    public final Bundle a() {
        byte b10;
        if (this.f18242c == null) {
            C2001x0 c2001x0 = this.f18243d;
            String string = c2001x0.q().getString(this.f18240a, null);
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
                                R0 r10 = c2001x0.f18141a;
                                if (b10 == 3) {
                                    C4697t5.a();
                                    if (r10.f17595g.r(null, I.f17339V0)) {
                                        JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                        int length = jSONArray2.length();
                                        int[] iArr = new int[length];
                                        for (int i11 = 0; i11 < length; i11++) {
                                            iArr[i11] = jSONArray2.optInt(i11);
                                        }
                                        bundle.putIntArray(string2, iArr);
                                    }
                                } else if (b10 != 4) {
                                    c2001x0.j().f17991f.a(string3, "Unrecognized persisted bundle type. Type");
                                } else {
                                    C4697t5.a();
                                    if (r10.f17595g.r(null, I.f17339V0)) {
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
                            c2001x0.j().f17991f.b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f18242c = bundle;
                } catch (JSONException unused2) {
                    c2001x0.j().f17991f.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f18242c == null) {
                this.f18242c = this.f18241b;
            }
        }
        Bundle bundle2 = this.f18242c;
        C5538m.h(bundle2);
        return new Bundle(bundle2);
    }

    public final void b(Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C2001x0 c2001x0 = this.f18243d;
        SharedPreferences.Editor editorEdit = c2001x0.q().edit();
        int size = bundle2.size();
        String str = this.f18240a;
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
                        C4697t5.a();
                        if (c2001x0.f18141a.f17595g.r(null, I.f17339V0)) {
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
                                c2001x0.j().f17991f.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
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
                                c2001x0.j().f17991f.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e10) {
                        c2001x0.j().f17991f.a(e10, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f18242c = bundle2;
    }
}
