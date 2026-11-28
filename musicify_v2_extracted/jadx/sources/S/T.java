package S;

import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18668a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Clip;
        public static final a ExpandIndicator;
        public static final a ExpandOrCollapseIndicator;
        public static final a Visible;

        static {
            a aVar = new a("Visible", 0);
            Visible = aVar;
            a aVar2 = new a("Clip", 1);
            Clip = aVar2;
            a aVar3 = new a("ExpandIndicator", 2);
            ExpandIndicator = aVar3;
            a aVar4 = new a("ExpandOrCollapseIndicator", 3);
            ExpandOrCollapseIndicator = aVar4;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18669a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ExpandIndicator.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ExpandOrCollapseIndicator.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18669a = iArr;
        }
    }

    public T(a aVar) {
        this.f18668a = aVar;
    }
}
