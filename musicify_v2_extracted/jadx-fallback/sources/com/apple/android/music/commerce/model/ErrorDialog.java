package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/commerce/model/ErrorDialog;", "", "<init>", "()V", "", "seen0", "", "errorKey", "message", "explanation", "okButtonString", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/commerce/model/ErrorDialog;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getErrorKey", "()Ljava/lang/String;", "getMessage", "getExplanation", "getOkButtonString", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ErrorDialog {
    public static final com.apple.android.music.commerce.model.ErrorDialog.Companion Companion = null;
    private final java.lang.String errorKey;
    private final java.lang.String explanation;
    private final java.lang.String message;
    private final java.lang.String okButtonString;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/model/ErrorDialog$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.commerce.model.ErrorDialog> serializer() {
                r0 = this;
                com.apple.android.music.commerce.model.ErrorDialog$$serializer r0 = com.apple.android.music.commerce.model.ErrorDialog$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.commerce.model.ErrorDialog$Companion r0 = new com.apple.android.music.commerce.model.ErrorDialog$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.ErrorDialog.Companion = r0
            return
    }

    public ErrorDialog() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ErrorDialog(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.errorKey = r0
            goto Ld
        Lb:
            r1.errorKey = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.message = r0
            goto L16
        L14:
            r1.message = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.explanation = r0
            goto L1f
        L1d:
            r1.explanation = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.okButtonString = r0
            return
        L26:
            r1.okButtonString = r6
            return
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.commerce.model.ErrorDialog r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.errorKey
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.errorKey
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.message
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.message
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.explanation
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.explanation
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.okButtonString
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.okButtonString
            r1 = 3
            r4.Z(r5, r1, r0, r3)
        L4c:
            return
    }

    public final java.lang.String getErrorKey() {
            r0 = this;
            java.lang.String r0 = r0.errorKey
            return r0
    }

    public final java.lang.String getExplanation() {
            r0 = this;
            java.lang.String r0 = r0.explanation
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String getOkButtonString() {
            r0 = this;
            java.lang.String r0 = r0.okButtonString
            return r0
    }
}
