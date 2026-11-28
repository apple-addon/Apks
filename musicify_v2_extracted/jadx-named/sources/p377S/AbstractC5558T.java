package p377S;

import ai.InterfaceC8527d;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: S.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public abstract class AbstractC5558T {

    /* JADX INFO: renamed from: a */
    public final a f18909a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: S.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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

    /* JADX INFO: renamed from: S.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18910a;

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
            f18910a = iArr;
        }
    }

    public AbstractC5558T(a aVar) {
        this.f18909a = aVar;
    }
}
