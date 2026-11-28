package com.apple.mediaservices.amskit.dialoghandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B3\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\rJ\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\b\u0010\u0015\u001a\u0004\u0018\u00010\bJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\bJ\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\rJ\u0010\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequestBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)V", "title", "", "message", "metric", "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;", "dialogTextFields", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "getActions", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getDefaultAction", "getMessage", "getMetricsEvent", "getUserInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getTitle", "setActions", "", "actions", "setDefaultAction", "identifier", "setPreventsCancelActionStyle", "preventsCancelActionStyle", "", "getTextFields", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogRequest {
    private final com.apple.mediaservices.amskit.bindings.DialogRequest internal;

    public DialogRequest(com.apple.mediaservices.amskit.bindings.DialogRequest r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public DialogRequest(java.lang.String r3, java.lang.String r4, com.apple.mediaservices.amskit.finance.FinanceMetricsEvent r5, java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogTextField> r6) {
            r2 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "dialogTextFields"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r5 != 0) goto L17
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r5 = new com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional
            r5.<init>()
            goto L21
        L17:
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r0 = new com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r5 = r5.getInternal$AMSKit_fullRelease()
            r0.<init>(r5)
            r5 = r0
        L21:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L30:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r6.next()
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField) r1
            com.apple.mediaservices.amskit.bindings.DialogTextField r1 = r1.getInternal$AMSKit_fullRelease()
            r0.add(r1)
            goto L30
        L44:
            com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r6 = new com.apple.mediaservices.amskit.bindings.DialogTextFieldVector
            r6.<init>(r0)
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = new com.apple.mediaservices.amskit.bindings.DialogRequest
            r0.<init>(r3, r4, r5, r6)
            r2.<init>(r0)
            return
    }

    public /* synthetic */ DialogRequest(java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.finance.FinanceMetricsEvent r3, java.util.List r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L6
            bi.x r4 = p042bi.x.f36258a
        L6:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> getActions() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r3 = r3.internal
            com.apple.mediaservices.amskit.bindings.DialogActionsVector r3 = r3.getActions()
            java.lang.String r0 = "getActions(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L1a:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            com.apple.mediaservices.amskit.bindings.DialogAction r1 = (com.apple.mediaservices.amskit.bindings.DialogAction) r1
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            r2.<init>(r1)
            r0.add(r2)
            goto L1a
        L2f:
            java.util.List r3 = p042bi.v.M0(r0)
            return r3
    }

    public final java.lang.String getDefaultAction() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            java.lang.String r0 = r0.getDefaultAction()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.DialogRequest getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getMessage()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrNull(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.finance.FinanceMetricsEvent getMetricsEvent() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r2 = r2.getMetricsEvent()
            boolean r0 = r2.isNull()
            if (r0 != 0) goto L22
            boolean r0 = r2.has_value()
            if (r0 != 0) goto L13
            goto L22
        L13:
            com.apple.mediaservices.amskit.finance.FinanceMetricsEvent r0 = new com.apple.mediaservices.amskit.finance.FinanceMetricsEvent
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r2 = r2.get()
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
        L22:
            r2 = 0
            return r2
    }

    public final java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogTextField> getTextFields() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r3 = r3.internal
            com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r3 = r3.getTextFields()
            java.lang.String r0 = "getTextFields(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L1a:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            com.apple.mediaservices.amskit.bindings.DialogTextField r1 = (com.apple.mediaservices.amskit.bindings.DialogTextField) r1
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            r2.<init>(r1)
            r0.add(r2)
            goto L1a
        L2f:
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTitle()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getUserInfo() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getUserInfo()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final void setActions(java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r4) {
            r3 = this;
            java.lang.String r0 = "actions"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.DialogActionsVector r0 = new com.apple.mediaservices.amskit.bindings.DialogActionsVector
            r0.<init>()
            int r1 = r4.size()
            long r1 = (long) r1
            r0.reserve(r1)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r4.next()
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r1
            com.apple.mediaservices.amskit.bindings.DialogAction r1 = r1.getInternal$AMSKit_fullRelease()
            r0.pushBack2(r1)
            goto L16
        L2a:
            com.apple.mediaservices.amskit.bindings.DialogRequest r3 = r3.internal
            r3.setActions(r0)
            return
    }

    public final void setDefaultAction(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            r0.setDefaultAction(r1)
            return
    }

    public final void setPreventsCancelActionStyle(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogRequest r0 = r0.internal
            r0.setPreventsCancelActionStyle(r1)
            return
    }
}
