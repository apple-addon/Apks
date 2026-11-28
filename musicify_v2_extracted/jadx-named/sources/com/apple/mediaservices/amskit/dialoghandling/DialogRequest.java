package com.apple.mediaservices.amskit.dialoghandling;

import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.mediaservices.amskit.bindings.DialogActionsVector;
import com.apple.mediaservices.amskit.bindings.DialogTextFieldVector;
import com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.apple.mediaservices.amskit.finance.FinanceMetricsEvent;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B3\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\rJ\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\b\u0010\u0015\u001a\u0004\u0018\u00010\bJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\bJ\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\rJ\u0010\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequestBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)V", "title", "", "message", "metric", "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;", "dialogTextFields", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "getActions", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getDefaultAction", "getMessage", "getMetricsEvent", "getUserInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getTitle", "setActions", "", "actions", "setDefaultAction", AMSStableIdentifier.COLUMN_IDENTIFIER, "setPreventsCancelActionStyle", "preventsCancelActionStyle", "", "getTextFields", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogRequest {
    private final com.apple.mediaservices.amskit.bindings.DialogRequest internal;

    public DialogRequest(com.apple.mediaservices.amskit.bindings.DialogRequest internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final List<DialogAction> getActions() {
        DialogActionsVector actions = this.internal.getActions();
        C19981l.m26524f(actions, "getActions(...)");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(actions, 10));
        Iterator<com.apple.mediaservices.amskit.bindings.DialogAction> it = actions.iterator();
        while (it.hasNext()) {
            arrayList.add(new DialogAction(it.next()));
        }
        return C10083v.m14426M0(arrayList);
    }

    public final String getDefaultAction() {
        return this.internal.getDefaultAction();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.DialogRequest getInternal() {
        return this.internal;
    }

    public final String getMessage() {
        return BytePointerUtilsKt.stringOrNull(this.internal.getMessage());
    }

    public final FinanceMetricsEvent getMetricsEvent() {
        FinanceMetricsEventOptional metricsEvent = this.internal.getMetricsEvent();
        if (metricsEvent.isNull() || !metricsEvent.has_value()) {
            return null;
        }
        com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent financeMetricsEvent = metricsEvent.get();
        C19981l.m26524f(financeMetricsEvent, "get(...)");
        return new FinanceMetricsEvent(financeMetricsEvent);
    }

    public final List<DialogTextField> getTextFields() {
        DialogTextFieldVector textFields = this.internal.getTextFields();
        C19981l.m26524f(textFields, "getTextFields(...)");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(textFields, 10));
        Iterator<com.apple.mediaservices.amskit.bindings.DialogTextField> it = textFields.iterator();
        while (it.hasNext()) {
            arrayList.add(new DialogTextField(it.next()));
        }
        return arrayList;
    }

    public final String getTitle() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getTitle());
    }

    public final AMSAnyMap getUserInfo() {
        return this.internal.getUserInfo().wrap();
    }

    public final void setActions(List<DialogAction> actions) {
        C19981l.m26525g(actions, "actions");
        DialogActionsVector dialogActionsVector = new DialogActionsVector();
        dialogActionsVector.reserve(actions.size());
        Iterator<DialogAction> it = actions.iterator();
        while (it.hasNext()) {
            dialogActionsVector.pushBack(it.next().getInternal());
        }
        this.internal.setActions(dialogActionsVector);
    }

    public final void setDefaultAction(String identifier) {
        this.internal.setDefaultAction(identifier);
    }

    public final void setPreventsCancelActionStyle(boolean preventsCancelActionStyle) {
        this.internal.setPreventsCancelActionStyle(preventsCancelActionStyle);
    }

    public /* synthetic */ DialogRequest(String str, String str2, FinanceMetricsEvent financeMetricsEvent, List list, int i10, C19976g c19976g) {
        this(str, str2, financeMetricsEvent, (i10 & 8) != 0 ? C10085x.f36819a : list);
    }

    public DialogRequest(String title, String message, FinanceMetricsEvent financeMetricsEvent, List<DialogTextField> dialogTextFields) {
        FinanceMetricsEventOptional financeMetricsEventOptional;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(message, "message");
        C19981l.m26525g(dialogTextFields, "dialogTextFields");
        if (financeMetricsEvent == null) {
            financeMetricsEventOptional = new FinanceMetricsEventOptional();
        } else {
            financeMetricsEventOptional = new FinanceMetricsEventOptional(financeMetricsEvent.getInternal());
        }
        ArrayList arrayList = new ArrayList(C10077p.m14397A(dialogTextFields, 10));
        Iterator<T> it = dialogTextFields.iterator();
        while (it.hasNext()) {
            arrayList.add(((DialogTextField) it.next()).getInternal());
        }
        this(new com.apple.mediaservices.amskit.bindings.DialogRequest(title, message, financeMetricsEventOptional, new DialogTextFieldVector(arrayList)));
    }
}
