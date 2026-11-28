package com.apple.android.music.storeapi.model.content;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2505j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/Description;", "", "standard", "", "short", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStandard", "()Ljava/lang/String;", "getShort", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Description {
    private final String short;
    private final String standard;

    /* JADX WARN: Multi-variable type inference failed */
    public Description() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Description copy$default(Description description, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = description.standard;
        }
        if ((i10 & 2) != 0) {
            str2 = description.short;
        }
        return description.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStandard() {
        return this.standard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShort() {
        return this.short;
    }

    public final Description copy(String standard, String str) {
        return new Description(standard, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Description)) {
            return false;
        }
        Description description = (Description) other;
        return C19981l.m26521c(this.standard, description.standard) && C19981l.m26521c(this.short, description.short);
    }

    public final String getShort() {
        return this.short;
    }

    public final String getStandard() {
        return this.standard;
    }

    public int hashCode() {
        String str = this.standard;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.short;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return C2505j.m3999e("Description(standard=", this.standard, ", short=", this.short, ")");
    }

    public Description(String str, String str2) {
        this.standard = str;
        this.short = str2;
    }

    public /* synthetic */ Description(String str, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
