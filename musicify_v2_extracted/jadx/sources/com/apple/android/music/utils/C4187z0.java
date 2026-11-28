package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.apple.android.music.utils.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4187z0<B extends Comparable<? super B>, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap<B, b<B, V>> f51493a = new TreeMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparable f51494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Serializable f51495b;

        public b(Comparable comparable, Serializable serializable) {
            this.f51494a = comparable;
            this.f51495b = serializable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f51494a.equals(bVar.f51494a) && kotlin.jvm.internal.l.c(this.f51495b, bVar.f51495b);
        }

        public final int hashCode() {
            int iHashCode = this.f51494a.hashCode() * 31;
            Serializable serializable = this.f51495b;
            return iHashCode + (serializable == null ? 0 : serializable.hashCode());
        }

        public final String toString() {
            return "Range(upperBound=" + this.f51494a + ", value=" + this.f51495b + ")";
        }
    }

    public final V a(B b10) {
        Map.Entry<B, b<B, V>> entryFloorEntry = this.f51493a.floorEntry(b10);
        if (entryFloorEntry == null || b10.compareTo(entryFloorEntry.getValue().f51494a) > 0) {
            return null;
        }
        return (V) entryFloorEntry.getValue().f51495b;
    }
}
