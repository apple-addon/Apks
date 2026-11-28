package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MessageInfo implements androidx.car.app.navigation.model.NavigationTemplate.b {
    private final androidx.car.app.model.CarIcon mImage;
    private final androidx.car.app.model.CarText mText;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private MessageInfo() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mTitle = r0
            r1.mText = r0
            r1.mImage = r0
            return
    }

    public MessageInfo(androidx.car.app.navigation.model.MessageInfo.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.MessageInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.MessageInfo r5 = (androidx.car.app.navigation.model.MessageInfo) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.model.CarText r1 = r4.mText
            androidx.car.app.model.CarText r3 = r5.mText
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.model.CarIcon r4 = r4.mImage
            androidx.car.app.model.CarIcon r5 = r5.mImage
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public androidx.car.app.model.CarIcon getImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mImage
            return r0
    }

    public androidx.car.app.model.CarText getText() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mText
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.car.app.model.CarText r0 = r2.mTitle
            androidx.car.app.model.CarText r1 = r2.mText
            androidx.car.app.model.CarIcon r2 = r2.mImage
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "MessageInfo"
            return r0
    }
}
