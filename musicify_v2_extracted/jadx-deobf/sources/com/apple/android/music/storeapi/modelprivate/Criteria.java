package com.apple.android.music.storeapi.modelprivate;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u001b\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003JI\u0010\u0016\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "", "action", "", "", "", "urlRegex", "host", "path", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/util/Map;", "getUrlRegex", "()Ljava/lang/String;", "getHost", "getPath", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Criteria {
    private final Map<String, String[]> action;
    private final String host;
    private final String path;
    private final String urlRegex;

    public Criteria(Map<String, String[]> action, String str, String str2, String str3) {
        C19981l.m26525g(action, "action");
        this.action = action;
        this.urlRegex = str;
        this.host = str2;
        this.path = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Criteria copy$default(Criteria criteria, Map map, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = criteria.action;
        }
        if ((i10 & 2) != 0) {
            str = criteria.urlRegex;
        }
        if ((i10 & 4) != 0) {
            str2 = criteria.host;
        }
        if ((i10 & 8) != 0) {
            str3 = criteria.path;
        }
        return criteria.copy(map, str, str2, str3);
    }

    public final Map<String, String[]> component1() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlRegex() {
        return this.urlRegex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final Criteria copy(Map<String, String[]> action, String urlRegex, String host, String path) {
        C19981l.m26525g(action, "action");
        return new Criteria(action, urlRegex, host, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Criteria)) {
            return false;
        }
        Criteria criteria = (Criteria) other;
        return C19981l.m26521c(this.action, criteria.action) && C19981l.m26521c(this.urlRegex, criteria.urlRegex) && C19981l.m26521c(this.host, criteria.host) && C19981l.m26521c(this.path, criteria.path);
    }

    public final Map<String, String[]> getAction() {
        return this.action;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getUrlRegex() {
        return this.urlRegex;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.urlRegex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.host;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Map<String, String[]> map = this.action;
        String str = this.urlRegex;
        String str2 = this.host;
        String str3 = this.path;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(map);
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(str2);
        return C2446B.m3847a(sb2, " ", str3);
    }
}
