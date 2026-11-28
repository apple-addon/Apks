package com.apple.android.music.metrics;

import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.SignalStrength;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f45421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f45422b;

    public /* synthetic */ e(f fVar, HashMap map) {
        this.f45421a = fVar;
        this.f45422b = map;
    }

    public final Map a(Object obj, Object obj2, Object obj3) {
        f.d dVar = (f.d) obj;
        List<CellInfo> list = (List) obj2;
        SignalStrength signalStrength = (SignalStrength) obj3;
        f fVar = this.f45421a;
        fVar.getClass();
        HashMap map = this.f45422b;
        if (list != null && !list.isEmpty()) {
            HashMap map2 = new HashMap();
            for (CellInfo cellInfo : list) {
                if (dVar == f.d.RAT_3G && (cellInfo instanceof CellInfoWcdma)) {
                    cellInfo.toString();
                    CellIdentityWcdma cellIdentity = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    map2.put("arfcn", Integer.valueOf(cellIdentity.getUarfcn()));
                    map2.put("tac", Integer.valueOf(cellIdentity.getLac()));
                } else if (dVar == f.d.LTE && (cellInfo instanceof CellInfoLte)) {
                    cellInfo.toString();
                    CellIdentityLte cellIdentity2 = ((CellInfoLte) cellInfo).getCellIdentity();
                    map2.put("arfcn", Integer.valueOf(cellIdentity2.getEarfcn()));
                    map2.put("bandwidth", Integer.valueOf(cellIdentity2.getBandwidth()));
                    map2.put("tac", Integer.valueOf(cellIdentity2.getTac()));
                } else if (dVar == f.d.NR && (cellInfo instanceof CellInfoNr)) {
                    cellInfo.toString();
                    CellIdentityNr cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                    map2.put("arfcn", Integer.valueOf(cellIdentityNr.getNrarfcn()));
                    map2.put("tac", Integer.valueOf(cellIdentityNr.getTac()));
                }
            }
            map.putAll(map2);
        }
        if (signalStrength != null && dVar != null) {
            String string = signalStrength.toString();
            String str = fVar.f45425r;
            if (str == null || !str.equalsIgnoreCase(string)) {
                fVar.f45425r = string;
            }
            HashMap map3 = new HashMap();
            try {
                signalStrength.toString();
                HashMap mapG = f.g(signalStrength);
                if (mapG.containsKey("signalStrength")) {
                    ArrayList arrayList = (ArrayList) mapG.get("signalStrength");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Map map4 = (Map) it.next();
                        HashMap map5 = new HashMap();
                        Iterator it2 = it;
                        if (map4.containsKey("mWcdma")) {
                            map5.put("mWcdma", (String) map4.get("mWcdma"));
                            map5.put("signal_strength", (String) map4.get("rscp"));
                            map5.put("signal_level", f.e.a((String) map4.get("level")).name().toLowerCase());
                        } else if (map4.containsKey("mLte")) {
                            map5.put("mLte", (String) map4.get("mLte"));
                            map5.put("signal_strength", (String) map4.get("rsrp"));
                            map5.put("signal_quality", (String) map4.get("rsrq"));
                            map5.put("snr", (String) map4.get("rssnr"));
                            map5.put("signal_level", f.e.a((String) map4.get("level")).name().toLowerCase());
                        } else {
                            if (map4.containsKey("mNr")) {
                                map5.put("mNr", (String) map4.get("mNr"));
                                map5.put("signal_strength_csi", (String) map4.get("csiRsrp"));
                                map5.put("signal_strength_ss", (String) map4.get("ssRsrp"));
                                map5.put("signal_quality_csi", (String) map4.get("csiRsrq"));
                                map5.put("signal_quality_ss", (String) map4.get("ssRsrq"));
                                map5.put("snr_csi", (String) map4.get("csiSinr"));
                                map5.put("snr_ss", (String) map4.get("ssSinr"));
                            }
                            it = it2;
                        }
                        map5.put("signal_level", f.e.a((String) map4.get("level")).name().toLowerCase());
                        arrayList2.add(map5);
                        it = it2;
                    }
                    map3.put("signalStrength", arrayList2);
                }
                if (mapG.containsKey("signalBarInfo")) {
                    map3.put("signalBarInfo", "{" + mapG.get("signalBarInfo") + "}");
                }
            } catch (Exception unused) {
            }
            map.putAll(map3);
        }
        if (dVar != null) {
            map.put("rat", dVar.value);
        }
        return map;
    }
}
