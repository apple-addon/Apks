package p598d7;

import bi.C10076o;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import kotlin.jvm.internal.C19965G;
import p617e7.C18245a;
import p655g7.C18687e;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: d7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18063a {

    /* JADX INFO: renamed from: a */
    public a f58167a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<InterfaceC18064b<? extends Object>> f58168b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: d7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Initialized;
        public static final a Initializing;
        public static final a ShuttingDown;
        public static final a Uninitialized;

        static {
            a aVar = new a("Uninitialized", 0);
            Uninitialized = aVar;
            a aVar2 = new a("ShuttingDown", 1);
            ShuttingDown = aVar2;
            a aVar3 = new a("Initializing", 2);
            Initializing = aVar3;
            a aVar4 = new a("Initialized", 3);
            Initialized = aVar4;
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

    /* JADX INFO: renamed from: d7.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58169a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Initializing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Initialized.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Uninitialized.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.ShuttingDown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f58169a = iArr;
        }
    }

    public C18063a() {
        C19965G.f64588a.mo26494b(C18063a.class).mo26515i();
        this.f58167a = a.Uninitialized;
        this.f58168b = C10076o.m14386p(new C18687e(), new C18245a());
    }
}
