package p038be;

/* JADX INFO: renamed from: be.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3117f {
    public static String a(String str) throws IllegalArgumentException {
        if (str != null) {
            return new m0(str, null).a();
        }
        throw new IllegalArgumentException("applicationId cannot be null");
    }
}
