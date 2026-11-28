package com.apple.android.music.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SettingsDetailWebViewModel extends com.apple.android.music.commerce.WebViewModel {
    private java.lang.String[] bagKeyArray;
    private java.util.HashMap<java.lang.String, java.lang.String> params;

    public SettingsDetailWebViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.params = r1
            return
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public tb.c.a getRequest(java.lang.String r4) {
            r3 = this;
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            com.apple.android.music.storeapi.model.Bag r0 = r3.getBag()
            if (r0 == 0) goto L67
            java.lang.String[] r1 = r3.bagKeyArray
            if (r1 != 0) goto L17
            goto L67
        L17:
            java.lang.String r2 = ""
            java.lang.String r0 = r0.urlFromPath(r2, r1)
            if (r0 == 0) goto L67
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L26
            goto L67
        L26:
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r1.f(r0)
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r1.e(r0)
            java.lang.String r0 = "guid"
            r1.g(r0, r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r1.f76198j
            r0 = 0
            r4.followRedirects(r0)
            java.util.HashMap<java.lang.String, java.lang.String> r3 = r3.params
            if (r3 == 0) goto L66
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L4a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L66
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r1.g(r0, r4)
            goto L4a
        L66:
            return r1
        L67:
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public java.lang.String getUrlFromParams(com.apple.android.music.storeapi.model.Bag r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public void populateParamsFromBundle(android.os.Bundle r3) {
            r2 = this;
            super.populateParamsFromBundle(r3)
            java.lang.String r0 = "bag_key_array"
            java.io.Serializable r0 = r3.getSerializable(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r2.bagKeyArray = r0
            java.lang.String r0 = "request_params"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L1d
            java.io.Serializable r3 = r3.getSerializable(r0)
            java.util.HashMap r3 = (java.util.HashMap) r3
            r2.params = r3
        L1d:
            return
    }
}
