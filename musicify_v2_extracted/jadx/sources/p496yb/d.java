package p496yb;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f85200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMap f85201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f85202c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a None;

        static {
            a aVar = new a("None", 0);
            None = aVar;
            a[] aVarArr = {aVar};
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

    public d() {
        a aVar = a.None;
        this.f85201b = new LinkedHashMap();
    }
}
