package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C17167h0;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: com.apple.android.music.utils.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15600z0<B extends Comparable<? super B>, V> {

    /* JADX INFO: renamed from: a */
    public final TreeMap<B, b<B, V>> f52877a = new TreeMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a HOLE;
        public static final a IN_RANGE;
        public static final a OUT_OF_RANGE_MAX;
        public static final a OUT_OF_RANGE_MIN;

        static {
            a aVar = new a("IN_RANGE", 0);
            IN_RANGE = aVar;
            a aVar2 = new a("OUT_OF_RANGE_MAX", 1);
            OUT_OF_RANGE_MAX = aVar2;
            a aVar3 = new a("OUT_OF_RANGE_MIN", 2);
            OUT_OF_RANGE_MIN = aVar3;
            a aVar4 = new a("HOLE", 3);
            HOLE = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.z0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<B, V> {

        /* JADX INFO: renamed from: a */
        public final Comparable f52878a;

        /* JADX INFO: renamed from: b */
        public final Serializable f52879b;

        public b(Comparable comparable, Serializable serializable) {
            this.f52878a = comparable;
            this.f52879b = serializable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f52878a.equals(bVar.f52878a) && C19981l.m26521c(this.f52879b, bVar.f52879b);
        }

        public final int hashCode() {
            int iHashCode = this.f52878a.hashCode() * 31;
            Serializable serializable = this.f52879b;
            return iHashCode + (serializable == null ? 0 : serializable.hashCode());
        }

        public final String toString() {
            return "Range(upperBound=" + this.f52878a + ", value=" + this.f52879b + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final V m19499a(B b10) {
        Map.Entry<B, b<B, V>> entryFloorEntry = this.f52877a.floorEntry(b10);
        if (entryFloorEntry == null || b10.compareTo(entryFloorEntry.getValue().f52878a) > 0) {
            return null;
        }
        return (V) entryFloorEntry.getValue().f52879b;
    }
}
