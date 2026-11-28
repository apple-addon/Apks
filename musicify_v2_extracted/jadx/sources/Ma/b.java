package Ma;

import android.content.res.Resources;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Resources f12372a;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        ALLOW(true),
        DISALLOW(false);

        private final boolean allow;

        a(boolean z10) {
            this.allow = z10;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOWNLOAD_LOCATION_INTERNAL_STORAGE' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: Ma.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0117b {
        private static final /* synthetic */ EnumC0117b[] $VALUES;
        public static final EnumC0117b DOWNLOAD_LOCATION_INTERNAL_STORAGE;
        public static final EnumC0117b DOWNLOAD_LOCATION_SD_CARD;
        private String displayString;

        static {
            Resources resources = b.f12372a;
            EnumC0117b enumC0117b = new EnumC0117b("DOWNLOAD_LOCATION_INTERNAL_STORAGE", 0, resources.getStringArray(R.array.download_locations_values)[0]);
            DOWNLOAD_LOCATION_INTERNAL_STORAGE = enumC0117b;
            EnumC0117b enumC0117b2 = new EnumC0117b("DOWNLOAD_LOCATION_SD_CARD", 1, resources.getStringArray(R.array.download_locations_values)[1]);
            DOWNLOAD_LOCATION_SD_CARD = enumC0117b2;
            $VALUES = new EnumC0117b[]{enumC0117b, enumC0117b2};
        }

        public EnumC0117b(String str, int i10, String str2) {
            super(str, i10);
            this.displayString = str2;
        }

        public static EnumC0117b valueOf(String str) {
            return (EnumC0117b) Enum.valueOf(EnumC0117b.class, str);
        }

        public static EnumC0117b[] values() {
            return (EnumC0117b[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.displayString;
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f12372a = AppleMusicApplication.a.a().getResources();
    }
}
