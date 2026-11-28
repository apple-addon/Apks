package com.apple.android.music.storeapi.model.responses.search;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "", "name", "", "isLive", "", "url", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "()Z", "getUrl", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class VoiceSearchAttributes {

    @SerializedName("isLive")
    private final boolean isLive;

    @SerializedName("name")
    private final String name;

    @SerializedName("url")
    private final String url;

    public VoiceSearchAttributes() {
        this(null, false, null, 7, null);
    }

    public static /* synthetic */ VoiceSearchAttributes copy$default(VoiceSearchAttributes voiceSearchAttributes, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = voiceSearchAttributes.name;
        }
        if ((i10 & 2) != 0) {
            z10 = voiceSearchAttributes.isLive;
        }
        if ((i10 & 4) != 0) {
            str2 = voiceSearchAttributes.url;
        }
        return voiceSearchAttributes.copy(str, z10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLive() {
        return this.isLive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final VoiceSearchAttributes copy(String name, boolean isLive, String url) {
        return new VoiceSearchAttributes(name, isLive, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceSearchAttributes)) {
            return false;
        }
        VoiceSearchAttributes voiceSearchAttributes = (VoiceSearchAttributes) other;
        return C19981l.m26521c(this.name, voiceSearchAttributes.name) && this.isLive == voiceSearchAttributes.isLive && C19981l.m26521c(this.url, voiceSearchAttributes.url);
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.name;
        int iM2296b = C1364j.m2296b((str == null ? 0 : str.hashCode()) * 31, 31, this.isLive);
        String str2 = this.url;
        return iM2296b + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public String toString() {
        String str = this.name;
        boolean z10 = this.isLive;
        String str2 = this.url;
        StringBuilder sb2 = new StringBuilder("VoiceSearchAttributes(name=");
        sb2.append(str);
        sb2.append(", isLive=");
        sb2.append(z10);
        sb2.append(", url=");
        return C2446B.m3847a(sb2, str2, ")");
    }

    public VoiceSearchAttributes(String str, boolean z10, String str2) {
        this.name = str;
        this.isLive = z10;
        this.url = str2;
    }

    public /* synthetic */ VoiceSearchAttributes(String str, boolean z10, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2);
    }
}
