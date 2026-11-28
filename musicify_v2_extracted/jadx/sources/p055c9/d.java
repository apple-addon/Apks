package p055c9;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36635a;

    static {
        int[] iArr = new int[ICloudMemberStatus.values().length];
        try {
            iArr[ICloudMemberStatus.INVITE_SENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ICloudMemberStatus.CHILD_TRANSFER_SENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ICloudMemberStatus.INVITE_REJECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ICloudMemberStatus.CHILD_TRANSFER_REJECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ICloudMemberStatus.INVITE_EXPIRED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ICloudMemberStatus.CHILD_TRANSFER_EXPIRED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f36635a = iArr;
    }
}
