package com.apple.android.music.collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/collection/DialogFlowViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "text", "", "notifyPromptMessage", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "promptMessageLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "getPromptMessageLiveResult", "()Landroidx/lifecycle/H;", "promptMessageLiveResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogFlowViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.DialogFlowViewModel.a Companion = null;
    private static final java.lang.String TAG = "DialogFlowViewModel";
    private final androidx.lifecycle.MutableLiveData<java.lang.String> promptMessageLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.collection.DialogFlowViewModel$a r0 = new com.apple.android.music.collection.DialogFlowViewModel$a
            r0.<init>()
            com.apple.android.music.collection.DialogFlowViewModel.Companion = r0
            return
    }

    public DialogFlowViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.promptMessageLiveData = r2
            return
    }

    public final androidx.lifecycle.H<java.lang.String> getPromptMessageLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.promptMessageLiveData
            return r0
    }

    public final void notifyPromptMessage(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.promptMessageLiveData
            r0.setValue(r1)
            return
    }
}
