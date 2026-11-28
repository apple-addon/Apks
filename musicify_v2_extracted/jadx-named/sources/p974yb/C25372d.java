package p974yb;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.LinkedHashMap;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: yb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25372d {

    /* JADX INFO: renamed from: a */
    public C25370b f87093a;

    /* JADX INFO: renamed from: b */
    public LinkedHashMap f87094b;

    /* JADX INFO: renamed from: c */
    public boolean f87095c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a None;

        static {
            a aVar = new a("None", 0);
            None = aVar;
            a[] aVarArr = {aVar};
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

    public C25372d() {
        a aVar = a.None;
        this.f87094b = new LinkedHashMap();
    }
}
