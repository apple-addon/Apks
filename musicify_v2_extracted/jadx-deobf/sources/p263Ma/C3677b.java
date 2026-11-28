package p263Ma;

import android.content.res.Resources;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: renamed from: Ma.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3677b {

    /* JADX INFO: renamed from: a */
    public static final Resources f12524a;

    /* JADX INFO: renamed from: Ma.b$a */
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
    /* JADX INFO: renamed from: Ma.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b DOWNLOAD_LOCATION_INTERNAL_STORAGE;
        public static final b DOWNLOAD_LOCATION_SD_CARD;
        private String displayString;

        static {
            Resources resources = C3677b.f12524a;
            b bVar = new b("DOWNLOAD_LOCATION_INTERNAL_STORAGE", 0, resources.getStringArray(R.array.download_locations_values)[0]);
            DOWNLOAD_LOCATION_INTERNAL_STORAGE = bVar;
            b bVar2 = new b("DOWNLOAD_LOCATION_SD_CARD", 1, resources.getStringArray(R.array.download_locations_values)[1]);
            DOWNLOAD_LOCATION_SD_CARD = bVar2;
            $VALUES = new b[]{bVar, bVar2};
        }

        public b(String str, int i10, String str2) {
            super(str, i10);
            this.displayString = str2;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.displayString;
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f12524a = AppleMusicApplication.C10541a.m15193a().getResources();
    }
}
