package com.apple.mediaservices.amskit.dialoghandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "getSelectedAction", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getTextFields", "", "", "toString", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogResult {
    public static final com.apple.mediaservices.amskit.dialoghandling.DialogResult.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.DialogResult internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "originalRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "selectedActionIdentifier", "", "textFields", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogResult a(com.apple.mediaservices.amskit.bindings.DialogResult r0) {
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r0 = make$lambda$1(r0)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected make$default(com.apple.mediaservices.amskit.dialoghandling.DialogResult.Companion r0, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, java.lang.String r2, java.util.List r3, int r4, java.lang.Object r5) {
                r4 = r4 & 4
                if (r4 == 0) goto L6
                bi.x r3 = p042bi.x.f36258a
            L6:
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.make(r1, r2, r3)
                return r0
        }

        private static final com.apple.mediaservices.amskit.dialoghandling.DialogResult make$lambda$1(com.apple.mediaservices.amskit.bindings.DialogResult r1) {
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogResult
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult> make(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, java.lang.String r3, java.util.List<java.lang.String> r4) {
                r1 = this;
                java.lang.String r1 = "originalRequest"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "selectedActionIdentifier"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.String r1 = "textFields"
                kotlin.jvm.internal.l.g(r4, r1)
                com.apple.mediaservices.amskit.bindings.DialogRequest r1 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.StringVector r2 = new com.apple.mediaservices.amskit.bindings.StringVector
                r2.<init>()
                java.util.Iterator r4 = r4.iterator()
            L1c:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L2c
                java.lang.Object r0 = r4.next()
                java.lang.String r0 = (java.lang.String) r0
                r2.push_back(r0)
                goto L1c
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                com.apple.mediaservices.amskit.bindings.ExpectedDialogResult r1 = com.apple.mediaservices.amskit.bindings.DialogResult.make(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Cc.a r2 = new Cc.a
                r3 = 0
                r2.<init>(r3)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.dialoghandling.DialogResult$Companion r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogResult$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.dialoghandling.DialogResult.Companion = r0
            return
    }

    public DialogResult(com.apple.mediaservices.amskit.bindings.DialogResult r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.DialogResult getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogResult r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.dialoghandling.DialogAction getSelectedAction() {
            r2 = this;
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            com.apple.mediaservices.amskit.bindings.DialogResult r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.DialogAction r2 = r2.getSelectedAction()
            java.lang.String r1 = "getSelectedAction(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final java.util.List<java.lang.String> getTextFields() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.DialogResult r0 = r2.internal
            com.apple.mediaservices.amskit.bindings.StringVector r0 = r0.getTextFieldValues()
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L1a
            Fj.i r1 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r0)     // Catch: java.lang.Throwable -> L1a
            java.util.List r1 = Fj.t.M(r1)     // Catch: java.lang.Throwable -> L1a
            r0.close()
            com.apple.mediaservices.amskit.bindings.DialogResult r2 = r2.internal
            java.lang.ref.Reference.reachabilityFence(r2)
            return r1
        L1a:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L1c
        L1c:
            r1 = move-exception
            N5.b0.b(r0, r2)
            throw r1
    }

    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogResult r0 = r0.internal
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.ToStringAdaptor.toString(r0)
            return r0
    }
}
