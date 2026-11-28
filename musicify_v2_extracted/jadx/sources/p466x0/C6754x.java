package p466x0;

import S1.U;

/* JADX INFO: renamed from: x0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6754x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82727a;

    static {
        int[] iArr = new int[U.values().length];
        try {
            iArr[U.SecureOff.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[U.SecureOn.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[U.Inherit.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f82727a = iArr;
    }
}
