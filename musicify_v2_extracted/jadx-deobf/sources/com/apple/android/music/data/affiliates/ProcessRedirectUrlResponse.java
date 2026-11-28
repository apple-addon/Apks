package com.apple.android.music.data.affiliates;

import com.apple.android.music.model.BaseResponse;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ProcessRedirectUrlResponse extends BaseResponse implements Serializable {
    private String redirectUrl;
    private List<HashMap<String, String>> setCookies;

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public List<HashMap<String, String>> getSetCookies() {
        return this.setCookies;
    }
}
