package com.apple.android.music.commerce;

import android.app.Application;
import android.os.Bundle;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.HashMap;
import java.util.Map;
import p242la.C5335f0;
import p400tb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SettingsDetailWebViewModel extends WebViewModel {
    private String[] bagKeyArray;
    private HashMap<String, String> params;

    public SettingsDetailWebViewModel(Application application) {
        super(application);
        this.params = null;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public c.a getRequest(String str) {
        String[] strArr;
        String strUrlFromPath;
        String strA = C5335f0.z().a().a();
        Bag bag = getBag();
        if (bag == null || (strArr = this.bagKeyArray) == null || (strUrlFromPath = bag.urlFromPath("", strArr)) == null || strUrlFromPath.isEmpty()) {
            return null;
        }
        c.a aVar = new c.a();
        aVar.f(strUrlFromPath);
        aVar.e(Request.Method.GET);
        aVar.g("guid", strA);
        aVar.f76198j.followRedirects(false);
        HashMap<String, String> map = this.params;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.g(entry.getKey(), entry.getValue());
            }
        }
        return aVar;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public String getUrlFromParams(Bag bag) {
        return null;
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public void populateParamsFromBundle(Bundle bundle) {
        super.populateParamsFromBundle(bundle);
        this.bagKeyArray = (String[]) bundle.getSerializable("bag_key_array");
        if (bundle.containsKey("request_params")) {
            this.params = (HashMap) bundle.getSerializable("request_params");
        }
    }
}
