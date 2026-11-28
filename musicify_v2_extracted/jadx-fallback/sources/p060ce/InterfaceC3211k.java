package p060ce;

import p060ce.AbstractC3209i;

/* JADX INFO: renamed from: ce.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3211k<T extends p060ce.AbstractC3209i> {
    void onSessionEnded(T r1, int r2);

    void onSessionEnding(T r1);

    void onSessionResumeFailed(T r1, int r2);

    void onSessionResumed(T r1, boolean r2);

    void onSessionResuming(T r1, java.lang.String r2);

    void onSessionStartFailed(T r1, int r2);

    void onSessionStarted(T r1, java.lang.String r2);

    void onSessionStarting(T r1);

    void onSessionSuspended(T r1, int r2);
}
