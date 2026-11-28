package com.apple.android.music.storeapi.modelprivate;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0004H\u0016J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\\\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Actions;", "", "headers", "", "", TtmlNode.TAG_BODY, "", "path", "params", AccountProperties.Cookies, "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "getBody", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPath", "()Ljava/lang/String;", "getParams", "getCookies", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/apple/android/music/storeapi/modelprivate/Actions;", "equals", "other", "hashCode", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Actions {
    private final Boolean body;
    private final List<String> cookies;
    private final List<String> headers;
    private final List<String> params;
    private final String path;

    public Actions(List<String> list, Boolean bool, String str, List<String> list2, List<String> list3) {
        this.headers = list;
        this.body = bool;
        this.path = str;
        this.params = list2;
        this.cookies = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Actions copy$default(Actions actions, List list, Boolean bool, String str, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = actions.headers;
        }
        if ((i10 & 2) != 0) {
            bool = actions.body;
        }
        if ((i10 & 4) != 0) {
            str = actions.path;
        }
        if ((i10 & 8) != 0) {
            list2 = actions.params;
        }
        if ((i10 & 16) != 0) {
            list3 = actions.cookies;
        }
        List list4 = list3;
        String str2 = str;
        return actions.copy(list, bool, str2, list2, list4);
    }

    public final List<String> component1() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final List<String> component4() {
        return this.params;
    }

    public final List<String> component5() {
        return this.cookies;
    }

    public final Actions copy(List<String> headers, Boolean body, String path, List<String> params, List<String> cookies) {
        return new Actions(headers, body, path, params, cookies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Actions)) {
            return false;
        }
        Actions actions = (Actions) other;
        return C19981l.m26521c(this.headers, actions.headers) && C19981l.m26521c(this.body, actions.body) && C19981l.m26521c(this.path, actions.path) && C19981l.m26521c(this.params, actions.params) && C19981l.m26521c(this.cookies, actions.cookies);
    }

    public final Boolean getBody() {
        return this.body;
    }

    public final List<String> getCookies() {
        return this.cookies;
    }

    public final List<String> getHeaders() {
        return this.headers;
    }

    public final List<String> getParams() {
        return this.params;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        List<String> list = this.headers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.body;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.path;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.params;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.cookies;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return this.headers + " " + this.body + " " + this.params + " " + this.cookies;
    }
}
