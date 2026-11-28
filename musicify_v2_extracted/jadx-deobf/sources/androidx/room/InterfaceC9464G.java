package androidx.room;

import com.google.android.gms.internal.measurement.C17167h0;
import gi.AbstractC18781i;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9464G extends InterfaceC9500s {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.room.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEFERRED;
        public static final a EXCLUSIVE;
        public static final a IMMEDIATE;

        static {
            a aVar = new a("DEFERRED", 0);
            DEFERRED = aVar;
            a aVar2 = new a("IMMEDIATE", 1);
            IMMEDIATE = aVar2;
            a aVar3 = new a("EXCLUSIVE", 2);
            EXCLUSIVE = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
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

    /* JADX INFO: renamed from: a */
    Object mo13813a(a aVar, InterfaceC21237p interfaceC21237p, AbstractC18781i abstractC18781i);

    /* JADX INFO: renamed from: b */
    Object mo13814b(AbstractC18781i abstractC18781i);
}
