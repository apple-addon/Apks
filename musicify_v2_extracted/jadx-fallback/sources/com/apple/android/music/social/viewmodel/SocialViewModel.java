package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0004¨\u0006\t"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "isNetworkError", "", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SocialViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 0;

    public SocialViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    public final boolean isNetworkError(java.lang.Throwable r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof android.accounts.NetworkErrorException
            if (r0 != 0) goto L38
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof android.accounts.NetworkErrorException
            if (r0 != 0) goto L38
            boolean r0 = r1 instanceof java.net.ConnectException
            if (r0 != 0) goto L38
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof java.net.ConnectException
            if (r0 != 0) goto L38
            boolean r0 = r1 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L38
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L38
            boolean r0 = r1 instanceof java.net.UnknownHostException
            if (r0 != 0) goto L38
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof java.net.UnknownHostException
            if (r0 == 0) goto L36
            goto L38
        L36:
            r0 = 0
            return r0
        L38:
            r0 = 1
            return r0
    }
}
