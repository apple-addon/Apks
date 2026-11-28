package p030B8;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: B8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0265a {

    /* JADX INFO: renamed from: a */
    public final a f947a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: B8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ERROR_EXPLICIT_ITEM_DETECTED;
        public static final a ERROR_LOW_BANDWIDTH;
        public static final a ERROR_LOW_SPACE;
        public static final a SERVER_CONSTRAINT_ERROR;
        public static final a SERVER_ERROR_ITEMS;
        public static final a SERVER_SLOT_UNAVAILABLE;

        static {
            a aVar = new a("SERVER_ERROR_ITEMS", 0);
            SERVER_ERROR_ITEMS = aVar;
            a aVar2 = new a("SERVER_SLOT_UNAVAILABLE", 1);
            SERVER_SLOT_UNAVAILABLE = aVar2;
            a aVar3 = new a("SERVER_CONSTRAINT_ERROR", 2);
            SERVER_CONSTRAINT_ERROR = aVar3;
            a aVar4 = new a("ERROR_LOW_SPACE", 3);
            ERROR_LOW_SPACE = aVar4;
            a aVar5 = new a("ERROR_LOW_BANDWIDTH", 4);
            ERROR_LOW_BANDWIDTH = aVar5;
            a aVar6 = new a("ERROR_EXPLICIT_ITEM_DETECTED", 5);
            ERROR_EXPLICIT_ITEM_DETECTED = aVar6;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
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

    public C0265a(a type, int i10) {
        C19981l.m26525g(type, "type");
        this.f947a = type;
    }
}
