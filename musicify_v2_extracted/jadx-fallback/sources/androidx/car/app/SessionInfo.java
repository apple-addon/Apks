package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SessionInfo {
    private static final Uf.L<java.lang.Class<? extends androidx.car.app.model.A>> CLUSTER_SUPPORTED_TEMPLATES_API_6 = null;
    private static final Uf.L<java.lang.Class<? extends androidx.car.app.model.A>> CLUSTER_SUPPORTED_TEMPLATES_LESS_THAN_API_6 = null;
    public static final androidx.car.app.SessionInfo DEFAULT_SESSION_INFO = null;
    public static final int DISPLAY_TYPE_CLUSTER = 1;
    public static final int DISPLAY_TYPE_MAIN = 0;
    private static final char DIVIDER = '/';
    private final int mDisplayType;
    private final java.lang.String mSessionId;

    static {
            int r0 = Uf.L.f22705c
            Uf.w0 r0 = new Uf.w0
            java.lang.Class<androidx.car.app.navigation.model.NavigationTemplate> r1 = androidx.car.app.navigation.model.NavigationTemplate.class
            r0.<init>(r1)
            androidx.car.app.SessionInfo.CLUSTER_SUPPORTED_TEMPLATES_API_6 = r0
            Uf.o0<java.lang.Object> r0 = Uf.o0.f22849k
            androidx.car.app.SessionInfo.CLUSTER_SUPPORTED_TEMPLATES_LESS_THAN_API_6 = r0
            androidx.car.app.SessionInfo r0 = new androidx.car.app.SessionInfo
            r1 = 0
            java.lang.String r2 = "main"
            r0.<init>(r1, r2)
            androidx.car.app.SessionInfo.DEFAULT_SESSION_INFO = r0
            return
    }

    private SessionInfo() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "main"
            r1.mSessionId = r0
            r0 = 0
            r1.mDisplayType = r0
            return
    }

    public SessionInfo(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.mDisplayType = r1
            r0.mSessionId = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.SessionInfo
            if (r1 != 0) goto L9
            return r0
        L9:
            r1 = 1
            if (r5 != r4) goto Ld
            return r1
        Ld:
            androidx.car.app.SessionInfo r5 = (androidx.car.app.SessionInfo) r5
            java.lang.String r2 = r4.getSessionId()
            java.lang.String r3 = r5.getSessionId()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L28
            int r4 = r4.getDisplayType()
            int r5 = r5.getDisplayType()
            if (r4 != r5) goto L28
            return r1
        L28:
            return r0
    }

    public int getDisplayType() {
            r0 = this;
            int r0 = r0.mDisplayType
            return r0
    }

    public java.lang.String getSessionId() {
            r0 = this;
            java.lang.String r0 = r0.mSessionId
            return r0
    }

    public java.util.Set<java.lang.Class<? extends androidx.car.app.model.A>> getSupportedTemplates(int r2) {
            r1 = this;
            int r1 = r1.mDisplayType
            r0 = 1
            if (r1 != r0) goto Le
            r1 = 6
            if (r2 < r1) goto Lb
            Uf.L<java.lang.Class<? extends androidx.car.app.model.A>> r1 = androidx.car.app.SessionInfo.CLUSTER_SUPPORTED_TEMPLATES_API_6
            return r1
        Lb:
            Uf.L<java.lang.Class<? extends androidx.car.app.model.A>> r1 = androidx.car.app.SessionInfo.CLUSTER_SUPPORTED_TEMPLATES_LESS_THAN_API_6
            return r1
        Le:
            r1 = 0
            return r1
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.mSessionId
            int r1 = r1.mDisplayType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.mDisplayType
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.append(r1)
            r1 = 47
            r0.append(r1)
            java.lang.String r2 = r2.mSessionId
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
