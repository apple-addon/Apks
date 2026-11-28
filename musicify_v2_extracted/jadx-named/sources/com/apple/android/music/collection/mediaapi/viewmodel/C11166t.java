package com.apple.android.music.collection.mediaapi.viewmodel;

import kotlin.jvm.internal.C19981l;
import p222K9.EnumC3244a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11166t {

    /* JADX INFO: renamed from: a */
    public final String f40821a;

    /* JADX INFO: renamed from: b */
    public final EnumC3244a f40822b;

    /* JADX INFO: renamed from: c */
    public final Integer f40823c;

    public C11166t(String str, EnumC3244a enumC3244a, Integer num) {
        this.f40821a = str;
        this.f40822b = enumC3244a;
        this.f40823c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11166t)) {
            return false;
        }
        C11166t c11166t = (C11166t) obj;
        return C19981l.m26521c(this.f40821a, c11166t.f40821a) && this.f40822b == c11166t.f40822b && C19981l.m26521c(this.f40823c, c11166t.f40823c);
    }

    public final int hashCode() {
        String str = this.f40821a;
        int iHashCode = (this.f40822b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Integer num = this.f40823c;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "QueryMetricsEvent(query=" + this.f40821a + ", action=" + this.f40822b + ", index=" + this.f40823c + ")";
    }
}
