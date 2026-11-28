package p075d7;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import kotlin.jvm.internal.G;
import p042bi.o;
import p139g7.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0660a f56663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<p075d7.b<? extends Object>> f56664b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: d7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0660a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0660a[] $VALUES;
        public static final EnumC0660a Initialized;
        public static final EnumC0660a Initializing;
        public static final EnumC0660a ShuttingDown;
        public static final EnumC0660a Uninitialized;

        static {
            EnumC0660a enumC0660a = new EnumC0660a("Uninitialized", 0);
            Uninitialized = enumC0660a;
            EnumC0660a enumC0660a2 = new EnumC0660a("ShuttingDown", 1);
            ShuttingDown = enumC0660a2;
            EnumC0660a enumC0660a3 = new EnumC0660a("Initializing", 2);
            Initializing = enumC0660a3;
            EnumC0660a enumC0660a4 = new EnumC0660a("Initialized", 3);
            Initialized = enumC0660a4;
            EnumC0660a[] enumC0660aArr = {enumC0660a, enumC0660a2, enumC0660a3, enumC0660a4};
            $VALUES = enumC0660aArr;
            $ENTRIES = C4609h0.e(enumC0660aArr);
        }

        public EnumC0660a() {
            throw null;
        }

        public static EnumC0660a valueOf(String str) {
            return (EnumC0660a) Enum.valueOf(EnumC0660a.class, str);
        }

        public static EnumC0660a[] values() {
            return (EnumC0660a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56665a;

        static {
            int[] iArr = new int[EnumC0660a.values().length];
            try {
                iArr[EnumC0660a.Initializing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0660a.Initialized.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0660a.Uninitialized.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0660a.ShuttingDown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f56665a = iArr;
        }
    }

    public a() {
        G.f62970a.b(a.class).i();
        this.f56663a = EnumC0660a.Uninitialized;
        this.f56664b = o.p(new e(), new p097e7.a());
    }
}
