package com.apple.mediaservices.amskit.dialoghandling;

import bi.C10085x;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import com.apple.mediaservices.amskit.bindings.ToStringAdaptor;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p056Cc.C0620a;
import p128Fj.C1471t;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogResult;", "getSelectedAction", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getTextFields", "", "", "toString", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.DialogResult internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "originalRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "selectedActionIdentifier", "", "textFields", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Expected make$default(Companion companion, DialogRequest dialogRequest, String str, List list, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                list = C10085x.f36819a;
            }
            return companion.make(dialogRequest, str, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DialogResult make$lambda$1(com.apple.mediaservices.amskit.bindings.DialogResult dialogResult) {
            C19981l.m26522d(dialogResult);
            return new DialogResult(dialogResult);
        }

        public final Expected<DialogResult> make(DialogRequest originalRequest, String selectedActionIdentifier, List<String> textFields) {
            C19981l.m26525g(originalRequest, "originalRequest");
            C19981l.m26525g(selectedActionIdentifier, "selectedActionIdentifier");
            C19981l.m26525g(textFields, "textFields");
            com.apple.mediaservices.amskit.bindings.DialogRequest internal$AMSKit_fullRelease = originalRequest.getInternal();
            StringVector stringVector = new StringVector();
            Iterator<String> it = textFields.iterator();
            while (it.hasNext()) {
                stringVector.push_back(it.next());
            }
            Unit unit = Unit.f64582a;
            return ExpectedKt.map(com.apple.mediaservices.amskit.bindings.DialogResult.make(internal$AMSKit_fullRelease, selectedActionIdentifier, stringVector).toExpected(), new C0620a(0));
        }

        private Companion() {
        }
    }

    public DialogResult(com.apple.mediaservices.amskit.bindings.DialogResult internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.DialogResult getInternal() {
        return this.internal;
    }

    public final DialogAction getSelectedAction() {
        com.apple.mediaservices.amskit.bindings.DialogAction selectedAction = this.internal.getSelectedAction();
        C19981l.m26524f(selectedAction, "getSelectedAction(...)");
        return new DialogAction(selectedAction);
    }

    public final List<String> getTextFields() throws Exception {
        StringVector textFieldValues = this.internal.getTextFieldValues();
        try {
            C19981l.m26522d(textFieldValues);
            List<String> listM2521M = C1471t.m2521M(StringVectorUtilsKt.asSequence(textFieldValues));
            textFieldValues.close();
            Reference.reachabilityFence(this.internal);
            return listM2521M;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(textFieldValues, th2);
                throw th3;
            }
        }
    }

    public String toString() {
        return ToStringAdaptor.toString(this.internal);
    }
}
