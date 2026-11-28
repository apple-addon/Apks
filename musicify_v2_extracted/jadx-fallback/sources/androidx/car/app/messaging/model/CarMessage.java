package androidx.car.app.messaging.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarMessage {
    private final androidx.car.app.model.CarText mBody;
    private final boolean mIsRead;
    private final java.lang.String mMultimediaMimeType;
    private final android.net.Uri mMultimediaUri;
    private final long mReceivedTimeEpochMillis;
    private final android.os.Bundle mSender;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private CarMessage() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mSender = r0
            r2.mBody = r0
            r2.mMultimediaMimeType = r0
            r2.mMultimediaUri = r0
            r0 = 0
            r2.mReceivedTimeEpochMillis = r0
            r0 = 0
            r2.mIsRead = r0
            return
    }

    public CarMessage(androidx.car.app.messaging.model.CarMessage.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.car.app.messaging.model.CarMessage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.messaging.model.CarMessage r8 = (androidx.car.app.messaging.model.CarMessage) r8
            k2.t r1 = r7.getSender()
            k2.t r3 = r8.getSender()
            boolean r1 = com.apple.android.music.library3.librarypin.p.d(r1, r3)
            if (r1 == 0) goto L33
            androidx.car.app.model.CarText r1 = r7.mBody
            androidx.car.app.model.CarText r3 = r8.mBody
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L33
            long r3 = r7.mReceivedTimeEpochMillis
            long r5 = r8.mReceivedTimeEpochMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L33
            boolean r7 = r7.mIsRead
            boolean r8 = r8.mIsRead
            if (r7 != r8) goto L33
            return r0
        L33:
            return r2
    }

    public androidx.car.app.model.CarText getBody() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mBody
            return r0
    }

    public java.lang.String getMultimediaMimeType() {
            r0 = this;
            java.lang.String r0 = r0.mMultimediaMimeType
            return r0
    }

    public android.net.Uri getMultimediaUri() {
            r0 = this;
            android.net.Uri r0 = r0.mMultimediaUri
            return r0
    }

    public long getReceivedTimeEpochMillis() {
            r2 = this;
            long r0 = r2.mReceivedTimeEpochMillis
            return r0
    }

    public p215k2.t getSender() {
            r0 = this;
            android.os.Bundle r0 = r0.mSender
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            k2.t r0 = p215k2.t.a(r0)
            return r0
    }

    public int hashCode() {
            r4 = this;
            k2.t r0 = r4.getSender()
            int r0 = com.apple.android.music.library3.librarypin.p.h(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.car.app.model.CarText r1 = r4.mBody
            long r2 = r4.mReceivedTimeEpochMillis
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            boolean r4 = r4.mIsRead
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }

    public boolean isRead() {
            r0 = this;
            boolean r0 = r0.mIsRead
            return r0
    }
}
