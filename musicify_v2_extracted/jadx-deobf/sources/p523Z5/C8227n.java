package p523Z5;

import bi.C10075n;
import java.util.Set;

/* JADX INFO: renamed from: Z5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8227n {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f28574a = C10075n.m14383q0(new String[]{"image/jpeg", "image/webp", "image/heic", "image/heif"});

    /* JADX INFO: renamed from: Z5.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28575a;

        static {
            int[] iArr = new int[EnumC8225l.values().length];
            try {
                iArr[EnumC8225l.RESPECT_PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8225l.IGNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8225l.RESPECT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28575a = iArr;
        }
    }
}
