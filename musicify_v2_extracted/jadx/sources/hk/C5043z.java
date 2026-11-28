package hk;

import gk.EnumC5004b;

/* JADX INFO: renamed from: hk.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5043z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59381a;

    static {
        int[] iArr = new int[EnumC5004b.values().length];
        try {
            iArr[EnumC5004b.WHITESPACE_SEPARATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC5004b.ARRAY_WRAPPED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC5004b.AUTO_DETECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f59381a = iArr;
    }
}
