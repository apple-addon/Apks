package p293O;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;
import p683i1.C19081x;

/* JADX INFO: renamed from: O.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4151E {

    /* JADX INFO: renamed from: O.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4151E {

        /* JADX INFO: renamed from: a */
        public EnumC25992a f13905a;

        /* JADX INFO: renamed from: b */
        public boolean f13906b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: O.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC25992a {
            private static final /* synthetic */ InterfaceC18961a $ENTRIES;
            private static final /* synthetic */ EnumC25992a[] $VALUES;

            /* JADX INFO: renamed from: No */
            public static final EnumC25992a f13907No;
            public static final EnumC25992a NotInitialized;
            public static final EnumC25992a Yes;

            static {
                EnumC25992a enumC25992a = new EnumC25992a("Yes", 0);
                Yes = enumC25992a;
                EnumC25992a enumC25992a2 = new EnumC25992a("No", 1);
                f13907No = enumC25992a2;
                EnumC25992a enumC25992a3 = new EnumC25992a("NotInitialized", 2);
                NotInitialized = enumC25992a3;
                EnumC25992a[] enumC25992aArr = {enumC25992a, enumC25992a2, enumC25992a3};
                $VALUES = enumC25992aArr;
                $ENTRIES = C17167h0.m21477e(enumC25992aArr);
            }

            public EnumC25992a() {
                throw null;
            }

            public static EnumC25992a valueOf(String str) {
                return (EnumC25992a) Enum.valueOf(EnumC25992a.class, str);
            }

            public static EnumC25992a[] values() {
                return (EnumC25992a[]) $VALUES.clone();
            }
        }

        public a() {
            this(0);
        }

        public a(int i10) {
            this.f13905a = EnumC25992a.NotInitialized;
            this.f13906b = false;
        }
    }

    /* JADX INFO: renamed from: O.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4151E {

        /* JADX INFO: renamed from: a */
        public C19081x f13908a;

        /* JADX INFO: renamed from: b */
        public long f13909b;
    }

    /* JADX INFO: renamed from: O.E$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4151E {

        /* JADX INFO: renamed from: a */
        public C19081x f13910a;

        /* JADX INFO: renamed from: b */
        public long f13911b;

        /* JADX INFO: renamed from: c */
        public boolean f13912c;
    }

    /* JADX INFO: renamed from: O.E$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC4151E {

        /* JADX INFO: renamed from: a */
        public long f13913a;
    }
}
