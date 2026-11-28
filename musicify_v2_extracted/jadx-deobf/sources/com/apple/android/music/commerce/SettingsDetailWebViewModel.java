package com.apple.android.music.commerce;

import android.app.Application;
import android.os.Bundle;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.HashMap;
import java.util.Map;
import la.C20236f0;
import p883tb.AbstractC23310c;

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
    public AbstractC23310c.a getRequest(String str) {
        String[] strArr;
        String strUrlFromPath;
        String strM16345a = C20236f0.m26744z().m6894a().m16345a();
        Bag bag = getBag();
        if (bag == null || (strArr = this.bagKeyArray) == null || (strUrlFromPath = bag.urlFromPath("", strArr)) == null || strUrlFromPath.isEmpty()) {
            return null;
        }
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        aVar.m29623f(strUrlFromPath);
        aVar.m29622e(Request.Method.GET);
        aVar.m29624g("guid", strM16345a);
        aVar.f77943j.followRedirects(false);
        HashMap<String, String> map = this.params;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.m29624g(entry.getKey(), entry.getValue());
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
