package p895u8;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: u8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C23430a {

    /* JADX INFO: renamed from: a */
    public final a f78248a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: u8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a FREE_STORAGE;
        public static final a NETWORK;

        static {
            a aVar = new a("NETWORK", 0);
            NETWORK = aVar;
            a aVar2 = new a("FREE_STORAGE", 1);
            FREE_STORAGE = aVar2;
            a[] aVarArr = {aVar, aVar2};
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

    public C23430a(a type) {
        C19981l.m26525g(type, "type");
        this.f78248a = type;
    }
}
