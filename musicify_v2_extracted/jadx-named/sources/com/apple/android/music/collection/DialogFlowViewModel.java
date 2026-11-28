package com.apple.android.music.collection;

import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/collection/DialogFlowViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", MimeTypes.BASE_TYPE_TEXT, "", "notifyPromptMessage", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "promptMessageLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "getPromptMessageLiveResult", "()Landroidx/lifecycle/H;", "promptMessageLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogFlowViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "DialogFlowViewModel";
    private final MutableLiveData<String> promptMessageLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogFlowViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.promptMessageLiveData = new MutableLiveData<>();
    }

    public final AbstractC9138H<String> getPromptMessageLiveResult() {
        return this.promptMessageLiveData;
    }

    public final void notifyPromptMessage(String text) {
        this.promptMessageLiveData.setValue(text);
    }
}
