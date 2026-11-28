package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "", "handleDialog", "", "dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "completeDialog", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IUIDialogHandler {
    void completeDialog(PageViewState.Dialog dialog, Expected<DialogResult> result);

    void handleDialog(PageViewState.Dialog dialog);
}
